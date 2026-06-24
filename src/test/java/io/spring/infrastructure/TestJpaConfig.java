package io.spring.infrastructure;

import io.spring.infrastructure.jpa.readservice.ArticleFavoritesReadService;
import io.spring.infrastructure.jpa.readservice.ArticleReadService;
import io.spring.infrastructure.jpa.readservice.CommentReadService;
import io.spring.infrastructure.jpa.readservice.TagReadService;
import io.spring.infrastructure.jpa.readservice.UserReadService;
import io.spring.infrastructure.jpa.readservice.UserRelationshipQueryService;
import io.spring.infrastructure.jpa.repository.JpaArticleEntityRepository;
import io.spring.infrastructure.jpa.repository.JpaArticleFavoriteEntityRepository;
import io.spring.infrastructure.jpa.repository.JpaCommentEntityRepository;
import io.spring.infrastructure.jpa.repository.JpaFollowRelationEntityRepository;
import io.spring.infrastructure.jpa.repository.JpaTagEntityRepository;
import io.spring.infrastructure.jpa.repository.JpaUserEntityRepository;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;

@TestConfiguration
public class TestJpaConfig {

  @Bean
  public ArticleReadService articleReadService(
      JpaArticleEntityRepository articleRepository, UserReadService userReadService) {
    return new ArticleReadService(articleRepository, userReadService);
  }

  @Bean
  public UserReadService userReadService(JpaUserEntityRepository userRepository) {
    return new UserReadService(userRepository);
  }

  @Bean
  public UserRelationshipQueryService userRelationshipQueryService(
      JpaFollowRelationEntityRepository followRelationRepository) {
    return new UserRelationshipQueryService(followRelationRepository);
  }

  @Bean
  public ArticleFavoritesReadService articleFavoritesReadService(
      JpaArticleFavoriteEntityRepository articleFavoriteRepository) {
    return new ArticleFavoritesReadService(articleFavoriteRepository);
  }

  @Bean
  public CommentReadService commentReadService(
      JpaCommentEntityRepository commentRepository, UserReadService userReadService) {
    return new CommentReadService(commentRepository, userReadService);
  }

  @Bean
  public TagReadService tagReadService(JpaTagEntityRepository tagRepository) {
    return new TagReadService(tagRepository);
  }
}
