package io.spring.core.comment;

import java.util.UUID;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.joda.time.DateTime;

@Getter
@NoArgsConstructor
@EqualsAndHashCode(of = "id")
public class Comment {
  private String id;
  private String body;
  private String userId;
  private String articleId;
  private DateTime createdAt;
  private DateTime updatedAt;

  public Comment(String body, String userId, String articleId) {
    this.id = UUID.randomUUID().toString();
    this.body = body;
    this.userId = userId;
    this.articleId = articleId;
    this.createdAt = new DateTime();
    this.updatedAt = new DateTime();
  }

  public Comment(
      String id,
      String body,
      String userId,
      String articleId,
      DateTime createdAt,
      DateTime updatedAt) {
    this.id = id;
    this.body = body;
    this.userId = userId;
    this.articleId = articleId;
    this.createdAt = createdAt;
    this.updatedAt = updatedAt;
  }

  public static Comment fromPersistence(
      String id,
      String body,
      String userId,
      String articleId,
      DateTime createdAt,
      DateTime updatedAt) {
    return new Comment(id, body, userId, articleId, createdAt, updatedAt);
  }
}
