package io.spring.infrastructure.jpa.entity;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "article_favorites")
@Getter
@NoArgsConstructor
public class JpaArticleFavoriteEntity {
  @EmbeddedId private JpaArticleFavoriteId id;

  public JpaArticleFavoriteEntity(JpaArticleFavoriteId id) {
    this.id = id;
  }
}
