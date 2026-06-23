package io.spring.infrastructure.jpa.readservice;

import io.spring.infrastructure.jpa.repository.JpaTagEntityRepository;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

/** JPA-based implementation of TagReadService. Provides read operations for tags. */
@Service
public class TagReadService {
  private final JpaTagEntityRepository tagRepository;

  public TagReadService(JpaTagEntityRepository tagRepository) {
    this.tagRepository = tagRepository;
  }

  public List<String> all() {
    return tagRepository.findAll().stream().map(t -> t.getName()).collect(Collectors.toList());
  }

  public List<String> allTags() {
    return all();
  }

  public List<String> findByArticleId(String articleId) {
    return tagRepository.findTagsByArticleId(articleId).stream()
        .map(t -> t.getName())
        .collect(Collectors.toList());
  }
}
