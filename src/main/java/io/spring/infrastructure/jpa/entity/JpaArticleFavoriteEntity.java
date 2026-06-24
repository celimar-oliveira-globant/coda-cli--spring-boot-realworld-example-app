package io.spring.infrastructure.jpa.entity;

import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
import javax.persistence.Table;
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
