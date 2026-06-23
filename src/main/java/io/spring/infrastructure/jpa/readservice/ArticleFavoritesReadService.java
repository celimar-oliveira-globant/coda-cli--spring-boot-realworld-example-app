package io.spring.infrastructure.jpa.readservice;

import io.spring.application.data.ArticleFavoriteCount;
import io.spring.core.user.User;
import io.spring.infrastructure.jpa.repository.JpaArticleFavoriteEntityRepository;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

/**
 * JPA-based implementation of ArticleFavoritesReadService. Provides read operations for article
 * favorites.
 */
@Service
public class ArticleFavoritesReadService {
  private final JpaArticleFavoriteEntityRepository favoriteRepository;

  public ArticleFavoritesReadService(JpaArticleFavoriteEntityRepository favoriteRepository) {
    this.favoriteRepository = favoriteRepository;
  }

  public ArticleFavoriteCount countFavorites(Set<String> articleIds) {
    int count =
        (int)
            favoriteRepository.findAll().stream()
                .filter(f -> articleIds.contains(f.getId().getArticleId()))
                .count();
    return new ArticleFavoriteCount(null, count);
  }

  public List<ArticleFavoriteCount> articlesFavoriteCount(List<String> articleIds) {
    return articleIds.stream()
        .map(
            id -> {
              int count =
                  (int)
                      favoriteRepository.findAll().stream()
                          .filter(f -> f.getId().getArticleId().equals(id))
                          .count();
              return new ArticleFavoriteCount(id, count);
            })
        .collect(Collectors.toList());
  }

  public int articleFavoriteCount(String articleId) {
    return (int)
        favoriteRepository.findAll().stream()
            .filter(f -> f.getId().getArticleId().equals(articleId))
            .count();
  }

  public boolean isUserFavorite(String userId, String articleId) {
    return favoriteRepository.findAll().stream()
        .anyMatch(
            f ->
                f.getId().getUserId().equals(userId) && f.getId().getArticleId().equals(articleId));
  }

  public Set<String> userFavorites(List<String> articleIds, User user) {
    Set<String> favorites = new HashSet<>();
    for (String articleId : articleIds) {
      if (isUserFavorite(user.getId(), articleId)) {
        favorites.add(articleId);
      }
    }
    return favorites;
  }
}
