package io.spring.infrastructure.jpa.readservice;

import io.spring.application.CursorPageParameter;
import io.spring.application.Page;
import io.spring.application.data.ArticleData;
import io.spring.infrastructure.jpa.entity.JpaArticleEntity;
import io.spring.infrastructure.jpa.repository.JpaArticleEntityRepository;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import org.joda.time.DateTime;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

/**
 * JPA-based implementation of ArticleReadService. Provides optimized read operations for articles.
 */
@Service
public class ArticleReadService {
  private final JpaArticleEntityRepository articleRepository;

  public ArticleReadService(JpaArticleEntityRepository articleRepository) {
    this.articleRepository = articleRepository;
  }

  public ArticleData findById(String id) {
    return articleRepository.findById(id).map(this::toArticleData).orElse(null);
  }

  public ArticleData findBySlug(String slug) {
    return articleRepository.findBySlug(slug).map(this::toArticleData).orElse(null);
  }

  public List<String> findArticlesWithCursor(
      String tag, String author, String favoritedBy, CursorPageParameter<DateTime> page) {
    Pageable pageable = PageRequest.of(0, page.getLimit());

    List<JpaArticleEntity> articles = new ArrayList<>();

    if (tag != null) {
      articles = articleRepository.findByTagName(tag, pageable);
    } else if (author != null) {
      articles = articleRepository.findByUserId(author, pageable);
    } else if (favoritedBy != null) {
      articles = articleRepository.findFavoritedByUserId(favoritedBy, pageable);
    } else {
      articles = articleRepository.findAll(pageable).getContent();
    }

    return articles.stream().map(JpaArticleEntity::getId).collect(Collectors.toList());
  }

  public List<ArticleData> findArticles(List<String> articleIds) {
    return articleRepository.findAllById(articleIds).stream()
        .map(this::toArticleData)
        .collect(Collectors.toList());
  }

  public List<ArticleData> findArticlesOfAuthorsWithCursor(
      List<String> authorIds, CursorPageParameter<DateTime> page) {
    Pageable pageable = PageRequest.of(0, page.getLimit());
    List<ArticleData> result = new ArrayList<>();

    for (String authorId : authorIds) {
      result.addAll(
          articleRepository.findByUserId(authorId, pageable).stream()
              .map(this::toArticleData)
              .collect(Collectors.toList()));
    }

    return result;
  }

  public List<String> queryArticles(String tag, String author, String favoritedBy, Page page) {
    Pageable pageable = PageRequest.of(page.getOffset(), page.getLimit());

    List<JpaArticleEntity> articles = new ArrayList<>();

    if (tag != null) {
      articles = articleRepository.findByTagName(tag, pageable);
    } else if (author != null) {
      articles = articleRepository.findByUserId(author, pageable);
    } else if (favoritedBy != null) {
      articles = articleRepository.findFavoritedByUserId(favoritedBy, pageable);
    } else {
      articles = articleRepository.findAll(pageable).getContent();
    }

    return articles.stream().map(JpaArticleEntity::getId).collect(Collectors.toList());
  }

  public int countArticle(String tag, String author, String favoritedBy) {
    if (tag != null) {
      return (int) articleRepository.countByTagName(tag);
    } else if (author != null) {
      return (int) articleRepository.countByUserId(author);
    } else if (favoritedBy != null) {
      return (int) articleRepository.countFavoritedByUserId(favoritedBy);
    }
    return (int) articleRepository.count();
  }

  public List<ArticleData> findArticlesOfAuthors(List<String> authorIds, Page page) {
    Pageable pageable = PageRequest.of(page.getOffset(), page.getLimit());
    List<ArticleData> result = new ArrayList<>();

    for (String authorId : authorIds) {
      result.addAll(
          articleRepository.findByUserId(authorId, pageable).stream()
              .map(this::toArticleData)
              .collect(Collectors.toList()));
    }

    return result;
  }

  public int countFeedSize(List<String> authorIds) {
    return (int) articleRepository.countByUserIdIn(authorIds);
  }

  private ArticleData toArticleData(JpaArticleEntity entity) {
    ArticleData data = new ArticleData();
    data.setId(entity.getId());
    data.setSlug(entity.getSlug());
    data.setTitle(entity.getTitle());
    data.setDescription(entity.getDescription());
    data.setBody(entity.getBody());
    data.setCreatedAt(entity.getCreatedAt());
    data.setUpdatedAt(entity.getUpdatedAt());
    if (entity.getTags() != null) {
      data.setTagList(entity.getTags().stream().map(t -> t.getName()).collect(Collectors.toList()));
    }
    return data;
  }
}
