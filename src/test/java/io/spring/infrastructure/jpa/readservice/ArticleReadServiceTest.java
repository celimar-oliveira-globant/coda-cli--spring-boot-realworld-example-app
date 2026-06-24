package io.spring.infrastructure.jpa.readservice;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import io.spring.application.data.ArticleData;
import io.spring.infrastructure.TestJpaConfig;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase.Replace;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.context.jdbc.Sql;

@DataJpaTest
@Import(TestJpaConfig.class)
@AutoConfigureTestDatabase(replace = Replace.NONE)
@ActiveProfiles("test")
@TestPropertySource(
    properties = {"spring.flyway.enabled=false", "spring.jpa.hibernate.ddl-auto=create-drop"})
public class ArticleReadServiceTest {

  @Autowired private ArticleReadService articleReadService;

  @Test
  public void testFindByIdReturnsNullWhenArticleNotFound() {
    ArticleData result = articleReadService.findById("non-existent-id");
    assertNull(result);
  }

  @Test
  public void testFindBySlugReturnsNullWhenArticleNotFound() {
    ArticleData result = articleReadService.findBySlug("non-existent-slug");
    assertNull(result);
  }

  @Test
  public void testCountArticleReturnsZeroWhenNoArticles() {
    int count = articleReadService.countArticle(null, null, null);
    assertEquals(0, count);
  }

  @Test
  @Sql("/test-data.sql")
  public void testFindByIdWithRealData() {
    ArticleData result = articleReadService.findById("article-1");
    assertNotNull(result);
    assertEquals("article-1", result.getId());
    assertEquals("How to Build a Spring Boot App", result.getTitle());
  }

  @Test
  @Sql("/test-data.sql")
  public void testFindBySlugWithRealData() {
    ArticleData result = articleReadService.findBySlug("how-to-build-spring-boot-app");
    assertNotNull(result);
    assertEquals("How to Build a Spring Boot App", result.getTitle());
  }

  @Test
  @Sql("/test-data.sql")
  public void testCountArticleByTag() {
    int count = articleReadService.countArticle("java", null, null);
    assertEquals(2, count); // article-1 and article-2 have "java" tag
  }

  @Test
  @Sql("/test-data.sql")
  public void testCountArticleByAuthor() {
    int count = articleReadService.countArticle(null, "johndoe", null);
    assertEquals(1, count); // johndoe authored article-1
  }

  @Test
  @Sql("/test-data.sql")
  public void testCountArticleByFavoritedBy() {
    int count = articleReadService.countArticle(null, null, "janedoe");
    assertEquals(1, count); // janedoe favorited article-1
  }

  @Test
  @Sql("/test-data.sql")
  public void testFindByArticleIdReturnsTagList() {
    List<ArticleData> articles = articleReadService.findArticles(List.of("article-1"));
    assertEquals(1, articles.size());
    ArticleData article = articles.get(0);
    assertNotNull(article.getTagList());
    assertTrue(article.getTagList().contains("java"));
    assertTrue(article.getTagList().contains("spring"));
  }
}
