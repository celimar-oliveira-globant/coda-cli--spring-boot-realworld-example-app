package io.spring.infrastructure.jpa.entity;

import io.spring.infrastructure.jpa.converter.DateTimeAttributeConverter;
import jakarta.persistence.Column;
import jakarta.persistence.Convert;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.joda.time.DateTime;

@Entity
@Table(name = "comments")
@Getter
@NoArgsConstructor
public class JpaCommentEntity {
  @Id
  @Column(name = "id", nullable = false)
  private String id;

  @Column(name = "body")
  private String body;

  @Column(name = "article_id")
  private String articleId;

  @Column(name = "user_id")
  private String userId;

  @Column(name = "created_at", nullable = false)
  @Convert(converter = DateTimeAttributeConverter.class)
  private DateTime createdAt;

  @Column(name = "updated_at", nullable = false)
  @Convert(converter = DateTimeAttributeConverter.class)
  private DateTime updatedAt;

  public JpaCommentEntity(
      String id,
      String body,
      String articleId,
      String userId,
      DateTime createdAt,
      DateTime updatedAt) {
    this.id = id;
    this.body = body;
    this.articleId = articleId;
    this.userId = userId;
    this.createdAt = createdAt;
    this.updatedAt = updatedAt;
  }
}
