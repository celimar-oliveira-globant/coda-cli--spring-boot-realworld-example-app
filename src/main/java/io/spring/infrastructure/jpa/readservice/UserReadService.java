package io.spring.infrastructure.jpa.readservice;

import io.spring.application.data.UserData;
import io.spring.infrastructure.jpa.repository.JpaUserEntityRepository;
import org.springframework.stereotype.Service;

/** JPA-based implementation of UserReadService. Provides optimized read operations for users. */
@Service
public class UserReadService {
  private final JpaUserEntityRepository userRepository;

  public UserReadService(JpaUserEntityRepository userRepository) {
    this.userRepository = userRepository;
  }

  public UserData findById(String id) {
    return userRepository.findById(id).map(this::toUserData).orElse(null);
  }

  public UserData findByUsername(String username) {
    return userRepository.findByUsername(username).map(this::toUserData).orElse(null);
  }

  public UserData findByEmail(String email) {
    return userRepository.findByEmail(email).map(this::toUserData).orElse(null);
  }

  private UserData toUserData(io.spring.infrastructure.jpa.entity.JpaUserEntity entity) {
    UserData data = new UserData();
    data.setId(entity.getId());
    data.setUsername(entity.getUsername());
    data.setEmail(entity.getEmail());
    data.setBio(entity.getBio());
    data.setImage(entity.getImage());
    return data;
  }
}
