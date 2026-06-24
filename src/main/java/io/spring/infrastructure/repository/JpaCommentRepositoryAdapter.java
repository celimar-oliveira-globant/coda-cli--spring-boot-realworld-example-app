package io.spring.infrastructure.repository;

import io.spring.core.comment.Comment;
import io.spring.core.comment.CommentRepository;
import io.spring.infrastructure.jpa.entity.JpaCommentEntity;
import io.spring.infrastructure.jpa.repository.JpaCommentEntityRepository;
import java.util.Optional;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
public class JpaCommentRepositoryAdapter implements CommentRepository {

  private final JpaCommentEntityRepository commentEntityRepository;

  public JpaCommentRepositoryAdapter(JpaCommentEntityRepository commentEntityRepository) {
    this.commentEntityRepository = commentEntityRepository;
  }

  @Override
  @Transactional
  public void save(Comment comment) {
    commentEntityRepository.save(toEntity(comment));
  }

  @Override
  public Optional<Comment> findById(String articleId, String id) {
    return commentEntityRepository.findByArticleIdAndId(articleId, id).map(this::toDomain);
  }

  @Override
  @Transactional
  public void remove(Comment comment) {
    commentEntityRepository.deleteById(comment.getId());
  }

  private JpaCommentEntity toEntity(Comment comment) {
    return new JpaCommentEntity(
        comment.getId(),
        comment.getBody(),
        comment.getArticleId(),
        comment.getUserId(),
        comment.getCreatedAt(),
        comment.getCreatedAt());
  }

  private Comment toDomain(JpaCommentEntity entity) {
    return Comment.fromPersistence(
        entity.getId(),
        entity.getBody(),
        entity.getUserId(),
        entity.getArticleId(),
        entity.getCreatedAt(),
        entity.getUpdatedAt());
  }
}
