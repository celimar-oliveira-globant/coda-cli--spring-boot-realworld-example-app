package io.spring.infrastructure.jpa.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import java.io.Serializable;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Embeddable
@Getter
@NoArgsConstructor
@EqualsAndHashCode
public class JpaFollowRelationId implements Serializable {
  @Column(name = "user_id", nullable = false)
  private String userId;

  @Column(name = "follow_id", nullable = false)
  private String followId;

  public JpaFollowRelationId(String userId, String followId) {
    this.userId = userId;
    this.followId = followId;
  }
}
