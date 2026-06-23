package io.spring.infrastructure.jpa.entity;

import io.spring.infrastructure.jpa.converter.DateTimeAttributeConverter;
import jakarta.persistence.Column;
import jakarta.persistence.Convert;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import java.util.ArrayList;
import java.util.List;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.joda.time.DateTime;

@Entity
@Table(name = "articles")
@Getter
@NoArgsConstructor
public class JpaArticleEntity {
  @Id
  @Column(name = "id", nullable = false)
  private String id;

  @Column(name = "user_id")
  private String userId;

  @Column(name = "slug", unique = true)
  private String slug;

  @Column(name = "title")
  private String title;

  @Column(name = "description")
  private String description;

  @Column(name = "body")
  private String body;

  @Column(name = "created_at", nullable = false)
  @Convert(converter = DateTimeAttributeConverter.class)
  private DateTime createdAt;

  @Column(name = "updated_at", nullable = false)
  @Convert(converter = DateTimeAttributeConverter.class)
  private DateTime updatedAt;

  @ManyToMany(fetch = FetchType.EAGER)
  @JoinTable(
      name = "article_tags",
      joinColumns = @JoinColumn(name = "article_id"),
      inverseJoinColumns = @JoinColumn(name = "tag_id"))
  private List<JpaTagEntity> tags = new ArrayList<>();

  public JpaArticleEntity(
      String id,
      String userId,
      String slug,
      String title,
      String description,
      String body,
      DateTime createdAt,
      DateTime updatedAt,
      List<JpaTagEntity> tags) {
    this.id = id;
    this.userId = userId;
    this.slug = slug;
    this.title = title;
    this.description = description;
    this.body = body;
    this.createdAt = createdAt;
    this.updatedAt = updatedAt;
    this.tags = tags;
  }

  public void update(
      String slug, String title, String description, String body, DateTime updatedAt) {
    this.slug = slug;
    this.title = title;
    this.description = description;
    this.body = body;
    this.updatedAt = updatedAt;
  }
}
