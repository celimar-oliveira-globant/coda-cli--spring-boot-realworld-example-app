package io.spring.infrastructure.repository;

import io.spring.core.article.Article;
import io.spring.core.article.ArticleRepository;
import io.spring.core.article.Tag;
import io.spring.infrastructure.jpa.entity.JpaArticleEntity;
import io.spring.infrastructure.jpa.entity.JpaTagEntity;
import io.spring.infrastructure.jpa.repository.JpaArticleEntityRepository;
import io.spring.infrastructure.jpa.repository.JpaTagEntityRepository;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
public class JpaArticleRepositoryAdapter implements ArticleRepository {

  private final JpaArticleEntityRepository articleEntityRepository;
  private final JpaTagEntityRepository tagEntityRepository;

  public JpaArticleRepositoryAdapter(
      JpaArticleEntityRepository articleEntityRepository,
      JpaTagEntityRepository tagEntityRepository) {
    this.articleEntityRepository = articleEntityRepository;
    this.tagEntityRepository = tagEntityRepository;
  }

  @Override
  @Transactional
  @CacheEvict(
      value = {"articles", "articles-by-tag", "articles-by-author", "favorited-articles"},
      allEntries = true)
  public void save(Article article) {
    Optional<JpaArticleEntity> existing = articleEntityRepository.findById(article.getId());
    if (existing.isPresent()) {
      JpaArticleEntity entity = existing.get();
      entity.update(
          article.getSlug(),
          article.getTitle(),
          article.getDescription(),
          article.getBody(),
          article.getUpdatedAt());
      articleEntityRepository.save(entity);
    } else {
      List<JpaTagEntity> tagEntities = resolveTagEntities(article.getTags());
      JpaArticleEntity entity =
          new JpaArticleEntity(
              article.getId(),
              article.getUserId(),
              article.getSlug(),
              article.getTitle(),
              article.getDescription(),
              article.getBody(),
              article.getCreatedAt(),
              article.getUpdatedAt(),
              tagEntities);
      articleEntityRepository.save(entity);
    }
  }

  @Override
  @Cacheable(value = "articles", key = "#id")
  public Optional<Article> findById(String id) {
    return articleEntityRepository.findById(id).map(this::toDomain);
  }

  @Override
  @Cacheable(value = "articles", key = "#slug")
  public Optional<Article> findBySlug(String slug) {
    return articleEntityRepository.findBySlug(slug).map(this::toDomain);
  }

  @Override
  @Transactional
  @CacheEvict(
      value = {"articles", "articles-by-tag", "articles-by-author", "favorited-articles"},
      allEntries = true)
  public void remove(Article article) {
    articleEntityRepository.deleteById(article.getId());
  }

  @Override
  @Cacheable(value = "articles", key = "'recent-' + #limit + '-' + #offset")
  public List<Article> findRecentArticles(int limit, int offset) {
    return articleEntityRepository
        .findRecentArticles(limit, offset, PageRequest.of(offset / Math.max(limit, 1), limit))
        .stream()
        .map(this::toDomain)
        .collect(Collectors.toList());
  }

  @Override
  @Cacheable(value = "articles-by-tag", key = "#tag + '-' + #limit + '-' + #offset")
  public List<Article> findArticlesByTag(String tag, int limit, int offset) {
    return articleEntityRepository
        .findByTagName(tag, PageRequest.of(offset / Math.max(limit, 1), limit))
        .stream()
        .map(this::toDomain)
        .collect(Collectors.toList());
  }

  @Override
  @Cacheable(value = "articles-by-author", key = "#authorId + '-' + #limit + '-' + #offset")
  public List<Article> findArticlesByAuthor(String authorId, int limit, int offset) {
    return articleEntityRepository
        .findByUserId(authorId, PageRequest.of(offset / Math.max(limit, 1), limit))
        .stream()
        .map(this::toDomain)
        .collect(Collectors.toList());
  }

  @Override
  @Cacheable(value = "favorited-articles", key = "#userId + '-' + #limit + '-' + #offset")
  public List<Article> findFavoritedArticles(String userId, int limit, int offset) {
    return articleEntityRepository
        .findFavoritedByUserId(userId, PageRequest.of(offset / Math.max(limit, 1), limit))
        .stream()
        .map(this::toDomain)
        .collect(Collectors.toList());
  }

  private List<JpaTagEntity> resolveTagEntities(List<Tag> tags) {
    return tags.stream()
        .map(
            tag ->
                tagEntityRepository
                    .findByName(tag.getName())
                    .orElseGet(
                        () ->
                            tagEntityRepository.save(new JpaTagEntity(tag.getId(), tag.getName()))))
        .collect(Collectors.toList());
  }

  private Article toDomain(JpaArticleEntity entity) {
    List<Tag> tags =
        entity.getTags().stream()
            .map(
                tagEntity -> {
                  Tag tag = new Tag(tagEntity.getName());
                  return tag;
                })
            .collect(Collectors.toList());
    return Article.fromPersistence(
        entity.getId(),
        entity.getUserId(),
        entity.getSlug(),
        entity.getTitle(),
        entity.getDescription(),
        entity.getBody(),
        tags,
        entity.getCreatedAt(),
        entity.getUpdatedAt());
  }
}
