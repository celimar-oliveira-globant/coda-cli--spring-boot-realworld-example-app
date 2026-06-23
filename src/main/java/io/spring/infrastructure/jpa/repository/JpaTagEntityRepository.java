package io.spring.infrastructure.jpa.repository;

import io.spring.infrastructure.jpa.entity.JpaTagEntity;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface JpaTagEntityRepository extends JpaRepository<JpaTagEntity, String> {
  Optional<JpaTagEntity> findByName(String name);

  @Query("SELECT t FROM JpaTagEntity t" + " JOIN t.articles a WHERE a.id = :articleId")
  List<JpaTagEntity> findTagsByArticleId(@Param("articleId") String articleId);
}
