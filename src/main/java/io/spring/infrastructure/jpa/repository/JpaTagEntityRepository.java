package io.spring.infrastructure.jpa.repository;

import io.spring.infrastructure.jpa.entity.JpaTagEntity;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JpaTagEntityRepository extends JpaRepository<JpaTagEntity, String> {
  Optional<JpaTagEntity> findByName(String name);
}
