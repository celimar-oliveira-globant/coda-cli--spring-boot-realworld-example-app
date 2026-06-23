package io.spring.infrastructure;

import io.spring.infrastructure.jpa.readservice.ArticleReadService;
import io.spring.infrastructure.jpa.readservice.CommentReadService;
import io.spring.infrastructure.jpa.readservice.TagReadService;
import io.spring.infrastructure.jpa.readservice.UserReadService;
import io.spring.infrastructure.jpa.repository.JpaArticleEntityRepository;
import io.spring.infrastructure.jpa.repository.JpaCommentEntityRepository;
import io.spring.infrastructure.jpa.repository.JpaTagEntityRepository;
import io.spring.infrastructure.jpa.repository.JpaUserEntityRepository;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;

@TestConfiguration
public class TestJpaConfig {

  @Bean
  public ArticleReadService articleReadService(JpaArticleEntityRepository articleRepository) {
    return new ArticleReadService(articleRepository);
  }

  @Bean
  public UserReadService userReadService(JpaUserEntityRepository userRepository) {
    return new UserReadService(userRepository);
  }

  @Bean
  public CommentReadService commentReadService(JpaCommentEntityRepository commentRepository) {
    return new CommentReadService(commentRepository);
  }

  @Bean
  public TagReadService tagReadService(JpaTagEntityRepository tagRepository) {
    return new TagReadService(tagRepository);
  }
}
