package io.spring.infrastructure.jpa.readservice;

import io.spring.application.CursorPageParameter;
import io.spring.application.data.CommentData;
import io.spring.infrastructure.jpa.entity.JpaCommentEntity;
import io.spring.infrastructure.jpa.repository.JpaCommentEntityRepository;
import java.util.List;
import java.util.stream.Collectors;
import org.joda.time.DateTime;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

/** JPA-based implementation of CommentReadService. Provides read operations for comments. */
@Service
public class CommentReadService {
  private final JpaCommentEntityRepository commentRepository;

  public CommentReadService(JpaCommentEntityRepository commentRepository) {
    this.commentRepository = commentRepository;
  }

  public List<CommentData> findByArticleId(String articleId) {
    return commentRepository.findAll().stream()
        .filter(c -> c.getArticleId().equals(articleId))
        .map(this::toCommentData)
        .collect(Collectors.toList());
  }

  public CommentData findById(String id) {
    return commentRepository.findById(id).map(this::toCommentData).orElse(null);
  }

  public List<CommentData> findByArticleIdWithCursor(
      String articleId, CursorPageParameter<DateTime> page) {
    Pageable pageable = PageRequest.of(0, page.getLimit());
    return commentRepository.findAll(pageable).stream()
        .filter(c -> c.getArticleId().equals(articleId))
        .map(this::toCommentData)
        .collect(Collectors.toList());
  }

  private CommentData toCommentData(JpaCommentEntity entity) {
    CommentData data = new CommentData();
    data.setId(entity.getId());
    data.setBody(entity.getBody());
    data.setCreatedAt(entity.getCreatedAt());
    data.setUpdatedAt(entity.getUpdatedAt());
    return data;
  }
}
