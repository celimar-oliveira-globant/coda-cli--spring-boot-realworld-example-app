package io.spring.infrastructure.jpa.repository;

import io.spring.infrastructure.jpa.entity.JpaArticleEntity;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface JpaArticleEntityRepository extends JpaRepository<JpaArticleEntity, String> {

  Optional<JpaArticleEntity> findBySlug(String slug);

  @Query("SELECT a FROM JpaArticleEntity a ORDER BY a.createdAt DESC")
  List<JpaArticleEntity> findRecentArticles(
      @Param("limit") int limit,
      @Param("offset") int offset,
      org.springframework.data.domain.Pageable pageable);

  @Query(
      "SELECT DISTINCT a FROM JpaArticleEntity a JOIN a.tags t WHERE t.name = :tag"
          + " ORDER BY a.createdAt DESC")
  List<JpaArticleEntity> findByTagName(
      @Param("tag") String tag, org.springframework.data.domain.Pageable pageable);

  @Query("SELECT a FROM JpaArticleEntity a WHERE a.userId = :authorId ORDER BY a.createdAt DESC")
  List<JpaArticleEntity> findByUserId(
      @Param("authorId") String authorId, org.springframework.data.domain.Pageable pageable);

  @Query(
      "SELECT a FROM JpaArticleEntity a"
          + " JOIN JpaArticleFavoriteEntity f ON f.id.articleId = a.id"
          + " WHERE f.id.userId = :userId ORDER BY a.createdAt DESC")
  List<JpaArticleEntity> findFavoritedByUserId(
      @Param("userId") String userId, org.springframework.data.domain.Pageable pageable);

  @Query(
      "SELECT COUNT(a) FROM JpaArticleEntity a"
          + " JOIN JpaArticleFavoriteEntity f ON f.id.articleId = a.id"
          + " WHERE f.id.userId = :userId")
  long countFavoritedByUserId(@Param("userId") String userId);

  @Query("SELECT COUNT(a) FROM JpaArticleEntity a" + " JOIN a.tags t WHERE t.name = :tag")
  long countByTagName(@Param("tag") String tag);

  @Query("SELECT COUNT(a) FROM JpaArticleEntity a" + " WHERE a.userId = :authorId")
  long countByUserId(@Param("authorId") String authorId);

  @Query("SELECT COUNT(a) FROM JpaArticleEntity a" + " WHERE a.userId IN :authorIds")
  long countByUserIdIn(java.util.List<String> authorIds);
}
