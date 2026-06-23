package io.spring.infrastructure.jpa.repository;

import io.spring.infrastructure.jpa.entity.JpaFollowRelationEntity;
import io.spring.infrastructure.jpa.entity.JpaFollowRelationId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JpaFollowRelationEntityRepository
    extends JpaRepository<JpaFollowRelationEntity, JpaFollowRelationId> {}
