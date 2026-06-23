package io.spring.infrastructure.repository;

import io.spring.core.user.FollowRelation;
import io.spring.core.user.User;
import io.spring.core.user.UserRepository;
import io.spring.infrastructure.jpa.entity.JpaFollowRelationEntity;
import io.spring.infrastructure.jpa.entity.JpaFollowRelationId;
import io.spring.infrastructure.jpa.entity.JpaUserEntity;
import io.spring.infrastructure.jpa.repository.JpaFollowRelationEntityRepository;
import io.spring.infrastructure.jpa.repository.JpaUserEntityRepository;
import java.util.Optional;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Repository;

@Repository
public class JpaUserRepositoryAdapter implements UserRepository {
  private final JpaUserEntityRepository userEntityRepository;
  private final JpaFollowRelationEntityRepository followRelationEntityRepository;

  public JpaUserRepositoryAdapter(
      JpaUserEntityRepository userEntityRepository,
      JpaFollowRelationEntityRepository followRelationEntityRepository) {
    this.userEntityRepository = userEntityRepository;
    this.followRelationEntityRepository = followRelationEntityRepository;
  }

  @Override
  @CacheEvict(
      value = {"users", "user-by-username", "user-by-email", "follow-relations"},
      allEntries = true)
  public void save(User user) {
    userEntityRepository.save(toEntity(user));
  }

  @Override
  @Cacheable(value = "users", key = "#id")
  public Optional<User> findById(String id) {
    return userEntityRepository.findById(id).map(this::toDomain);
  }

  @Override
  @Cacheable(value = "user-by-username", key = "#username")
  public Optional<User> findByUsername(String username) {
    return userEntityRepository.findByUsername(username).map(this::toDomain);
  }

  @Override
  @Cacheable(value = "user-by-email", key = "#email")
  public Optional<User> findByEmail(String email) {
    return userEntityRepository.findByEmail(email).map(this::toDomain);
  }

  @Override
  @CacheEvict(
      value = {"follow-relations"},
      allEntries = true)
  public void saveRelation(FollowRelation followRelation) {
    JpaFollowRelationId relationId = toRelationId(followRelation);
    if (!followRelationEntityRepository.existsById(relationId)) {
      followRelationEntityRepository.save(new JpaFollowRelationEntity(relationId));
    }
  }

  @Override
  @Cacheable(value = "follow-relations", key = "#userId + '-' + #targetId")
  public Optional<FollowRelation> findRelation(String userId, String targetId) {
    JpaFollowRelationId relationId = new JpaFollowRelationId(userId, targetId);
    return followRelationEntityRepository.findById(relationId).map(this::toDomain);
  }

  @Override
  @CacheEvict(
      value = {"follow-relations"},
      allEntries = true)
  public void removeRelation(FollowRelation followRelation) {
    followRelationEntityRepository.deleteById(toRelationId(followRelation));
  }

  private JpaUserEntity toEntity(User user) {
    return new JpaUserEntity(
        user.getId(),
        user.getEmail(),
        user.getUsername(),
        user.getPassword(),
        user.getBio(),
        user.getImage());
  }

  private User toDomain(JpaUserEntity entity) {
    return User.fromPersistence(
        entity.getId(),
        entity.getEmail(),
        entity.getUsername(),
        entity.getPassword(),
        entity.getBio(),
        entity.getImage());
  }

  private JpaFollowRelationId toRelationId(FollowRelation relation) {
    return new JpaFollowRelationId(relation.getUserId(), relation.getTargetId());
  }

  private FollowRelation toDomain(JpaFollowRelationEntity entity) {
    return new FollowRelation(entity.getId().getUserId(), entity.getId().getFollowId());
  }
}
