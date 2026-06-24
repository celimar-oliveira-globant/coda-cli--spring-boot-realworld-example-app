package io.spring.infrastructure.jpa.readservice;

import io.spring.application.CursorPageParameter;
import io.spring.application.data.CommentData;
import io.spring.application.data.ProfileData;
import io.spring.application.data.UserData;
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
  private final UserReadService userReadService;

  public CommentReadService(
      JpaCommentEntityRepository commentRepository, UserReadService userReadService) {
    this.commentRepository = commentRepository;
    this.userReadService = userReadService;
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
    data.setArticleId(entity.getArticleId());
    data.setCreatedAt(entity.getCreatedAt());
    data.setUpdatedAt(entity.getUpdatedAt());

    UserData authorData = userReadService.findById(entity.getUserId());
    if (authorData != null) {
      data.setProfileData(
          new ProfileData(
              authorData.getId(),
              authorData.getUsername(),
              authorData.getBio(),
              authorData.getImage(),
              false));
    } else {
      data.setProfileData(new ProfileData(entity.getUserId(), null, null, null, false));
    }

    return data;
  }
}
