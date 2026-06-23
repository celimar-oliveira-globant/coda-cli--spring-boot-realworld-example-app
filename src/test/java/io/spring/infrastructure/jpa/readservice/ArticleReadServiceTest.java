package io.spring.infrastructure.jpa.readservice;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import io.spring.application.data.ArticleData;
import io.spring.infrastructure.jpa.repository.JpaArticleEntityRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;

@DataJpaTest
@ActiveProfiles("test")
public class ArticleReadServiceTest {

  @Autowired private JpaArticleEntityRepository articleRepository;

  private ArticleReadService articleReadService;

  @BeforeEach
  public void setUp() {
    articleReadService = new ArticleReadService(articleRepository);
  }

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
}
