package io.spring.infrastructure.jpa.repository;

import io.spring.infrastructure.jpa.entity.JpaArticleFavoriteEntity;
import io.spring.infrastructure.jpa.entity.JpaArticleFavoriteId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JpaArticleFavoriteEntityRepository
    extends JpaRepository<JpaArticleFavoriteEntity, JpaArticleFavoriteId> {}
