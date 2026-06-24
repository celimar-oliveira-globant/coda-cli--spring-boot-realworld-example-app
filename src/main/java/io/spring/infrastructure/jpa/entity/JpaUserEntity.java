package io.spring.infrastructure.jpa.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "users")
@Getter
@NoArgsConstructor
public class JpaUserEntity {
  @Id
  @Column(name = "id", nullable = false)
  private String id;

  @Column(name = "email", nullable = false)
  private String email;

  @Column(name = "username", nullable = false)
  private String username;

  @Column(name = "password", nullable = false)
  private String password;

  @Column(name = "bio")
  private String bio;

  @Column(name = "image")
  private String image;

  public JpaUserEntity(
      String id, String email, String username, String password, String bio, String image) {
    this.id = id;
    this.email = email;
    this.username = username;
    this.password = password;
    this.bio = bio;
    this.image = image;
  }
}
