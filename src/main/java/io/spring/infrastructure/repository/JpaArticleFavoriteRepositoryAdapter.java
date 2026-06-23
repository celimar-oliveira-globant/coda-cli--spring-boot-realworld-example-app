package io.spring.infrastructure.repository;

import io.spring.core.favorite.ArticleFavorite;
import io.spring.core.favorite.ArticleFavoriteRepository;
import io.spring.infrastructure.jpa.entity.JpaArticleFavoriteEntity;
import io.spring.infrastructure.jpa.entity.JpaArticleFavoriteId;
import io.spring.infrastructure.jpa.repository.JpaArticleFavoriteEntityRepository;
import java.util.Optional;
import org.springframework.stereotype.Repository;

@Repository
public class JpaArticleFavoriteRepositoryAdapter implements ArticleFavoriteRepository {

  private final JpaArticleFavoriteEntityRepository favoriteEntityRepository;

  public JpaArticleFavoriteRepositoryAdapter(
      JpaArticleFavoriteEntityRepository favoriteEntityRepository) {
    this.favoriteEntityRepository = favoriteEntityRepository;
  }

  @Override
  public void save(ArticleFavorite articleFavorite) {
    JpaArticleFavoriteId favoriteId =
        new JpaArticleFavoriteId(articleFavorite.getArticleId(), articleFavorite.getUserId());
    if (!favoriteEntityRepository.existsById(favoriteId)) {
      favoriteEntityRepository.save(new JpaArticleFavoriteEntity(favoriteId));
    }
  }

  @Override
  public Optional<ArticleFavorite> find(String articleId, String userId) {
    JpaArticleFavoriteId favoriteId = new JpaArticleFavoriteId(articleId, userId);
    return favoriteEntityRepository
        .findById(favoriteId)
        .map(
            entity ->
                new ArticleFavorite(entity.getId().getArticleId(), entity.getId().getUserId()));
  }

  @Override
  public void remove(ArticleFavorite favorite) {
    JpaArticleFavoriteId favoriteId =
        new JpaArticleFavoriteId(favorite.getArticleId(), favorite.getUserId());
    favoriteEntityRepository.deleteById(favoriteId);
  }
}
