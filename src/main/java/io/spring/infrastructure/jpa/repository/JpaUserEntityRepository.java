package io.spring.infrastructure.jpa.repository;

import io.spring.infrastructure.jpa.entity.JpaUserEntity;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JpaUserEntityRepository extends JpaRepository<JpaUserEntity, String> {
  Optional<JpaUserEntity> findByUsername(String username);

  Optional<JpaUserEntity> findByEmail(String email);
}
