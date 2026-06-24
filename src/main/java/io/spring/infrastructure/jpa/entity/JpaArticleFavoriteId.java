package io.spring.infrastructure.jpa.entity;

import java.io.Serializable;
import javax.persistence.Column;
import javax.persistence.Embeddable;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Embeddable
@Getter
@NoArgsConstructor
@EqualsAndHashCode
public class JpaArticleFavoriteId implements Serializable {
  @Column(name = "article_id", nullable = false)
  private String articleId;

  @Column(name = "user_id", nullable = false)
  private String userId;

  public JpaArticleFavoriteId(String articleId, String userId) {
    this.articleId = articleId;
    this.userId = userId;
  }
}
