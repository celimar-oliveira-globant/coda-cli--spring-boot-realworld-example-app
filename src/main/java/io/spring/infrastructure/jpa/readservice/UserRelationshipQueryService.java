package io.spring.infrastructure.jpa.readservice;

import io.spring.infrastructure.jpa.repository.JpaFollowRelationEntityRepository;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

/**
 * JPA-based implementation of UserRelationshipQueryService. Provides user relationship queries
 * (follows, followers).
 */
@Service
public class UserRelationshipQueryService {
  private final JpaFollowRelationEntityRepository followRepository;

  public UserRelationshipQueryService(JpaFollowRelationEntityRepository followRepository) {
    this.followRepository = followRepository;
  }

  public List<String> followedUsers(String userId) {
    return followRepository.findAll().stream()
        .filter(f -> f.getId().getUserId().equals(userId))
        .map(f -> f.getId().getFollowId())
        .collect(Collectors.toList());
  }

  public List<String> followers(String userId) {
    return followRepository.findAll().stream()
        .filter(f -> f.getId().getFollowId().equals(userId))
        .map(f -> f.getId().getUserId())
        .collect(Collectors.toList());
  }

  public boolean isUserFollowing(String userId, String followId) {
    return followRepository.findAll().stream()
        .anyMatch(
            f -> f.getId().getUserId().equals(userId) && f.getId().getFollowId().equals(followId));
  }

  public Set<String> followingAuthors(String userId, List<String> authorIds) {
    Set<String> following = new HashSet<>();
    List<String> followedUsers = followedUsers(userId);
    for (String authorId : authorIds) {
      if (followedUsers.contains(authorId)) {
        following.add(authorId);
      }
    }
    return following;
  }
}
