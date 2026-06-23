package io.spring.infrastructure.jpa.entity;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "follows")
@Getter
@NoArgsConstructor
public class JpaFollowRelationEntity {
  @EmbeddedId private JpaFollowRelationId id;

  public JpaFollowRelationEntity(JpaFollowRelationId id) {
    this.id = id;
  }
}
