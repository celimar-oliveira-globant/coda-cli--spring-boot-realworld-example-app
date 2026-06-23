package io.spring.infrastructure.jpa.repository;

import io.spring.infrastructure.jpa.entity.JpaCommentEntity;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;

public interface JpaCommentEntityRepository extends JpaRepository<JpaCommentEntity, String> {

  Optional<JpaCommentEntity> findByArticleIdAndId(
      @Param("articleId") String articleId, @Param("id") String id);
}
