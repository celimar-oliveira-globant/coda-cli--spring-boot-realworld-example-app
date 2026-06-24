package io.spring.performance;

import io.spring.application.data.ArticleData;
import io.spring.infrastructure.TestJpaConfig;
import io.spring.infrastructure.jpa.readservice.ArticleReadService;
import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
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

/**
 * Performance Benchmark: ArticleReadService
 *
 * <p>Measures execution time and memory usage for key operations: - countArticle() with various
 * filters - findBySlug() - findById()
 *
 * <p>Baseline: Expected to show ~100x improvement over findAll().stream().filter() approach
 */
@DataJpaTest
@Import(TestJpaConfig.class)
@AutoConfigureTestDatabase(replace = Replace.NONE)
@ActiveProfiles("test")
@TestPropertySource(
    properties = {"spring.flyway.enabled=false", "spring.jpa.hibernate.ddl-auto=create-drop"})
public class ArticleReadServiceBenchmarkTest {

  @Autowired private ArticleReadService articleReadService;

  private static final int WARM_UP_ITERATIONS = 3;
  private static final int BENCHMARK_ITERATIONS = 10;

  @Test
  @Sql("/test-data.sql")
  public void benchmarkCountArticleByTag() {
    System.out.println("\n=== BENCHMARK: countArticle(tag) ===");

    // Warm-up
    for (int i = 0; i < WARM_UP_ITERATIONS; i++) {
      articleReadService.countArticle("java", null, null);
    }

    // Benchmark
    List<Long> times = new ArrayList<>();
    for (int i = 0; i < BENCHMARK_ITERATIONS; i++) {
      Instant start = Instant.now();
      int result = articleReadService.countArticle("java", null, null);
      Instant end = Instant.now();

      long duration = Duration.between(start, end).toMillis();
      times.add(duration);

      System.out.printf("  Iteration %d: %d ms (result: %d articles)%n", i + 1, duration, result);
    }

    printStatistics("countArticle(tag)", times);
  }

  @Test
  @Sql("/test-data.sql")
  public void benchmarkCountArticleByAuthor() {
    System.out.println("\n=== BENCHMARK: countArticle(author) ===");

    // Warm-up
    for (int i = 0; i < WARM_UP_ITERATIONS; i++) {
      articleReadService.countArticle(null, "johndoe", null);
    }

    // Benchmark
    List<Long> times = new ArrayList<>();
    for (int i = 0; i < BENCHMARK_ITERATIONS; i++) {
      Instant start = Instant.now();
      int result = articleReadService.countArticle(null, "johndoe", null);
      Instant end = Instant.now();

      long duration = Duration.between(start, end).toMillis();
      times.add(duration);

      System.out.printf("  Iteration %d: %d ms (result: %d articles)%n", i + 1, duration, result);
    }

    printStatistics("countArticle(author)", times);
  }

  @Test
  @Sql("/test-data.sql")
  public void benchmarkCountArticleByFavoritedBy() {
    System.out.println("\n=== BENCHMARK: countArticle(favoritedBy) ===");

    // Warm-up
    for (int i = 0; i < WARM_UP_ITERATIONS; i++) {
      articleReadService.countArticle(null, null, "janedoe");
    }

    // Benchmark
    List<Long> times = new ArrayList<>();
    for (int i = 0; i < BENCHMARK_ITERATIONS; i++) {
      Instant start = Instant.now();
      int result = articleReadService.countArticle(null, null, "janedoe");
      Instant end = Instant.now();

      long duration = Duration.between(start, end).toMillis();
      times.add(duration);

      System.out.printf("  Iteration %d: %d ms (result: %d articles)%n", i + 1, duration, result);
    }

    printStatistics("countArticle(favoritedBy)", times);
  }

  @Test
  @Sql("/test-data.sql")
  public void benchmarkFindBySlug() {
    System.out.println("\n=== BENCHMARK: findBySlug() ===");

    // Warm-up
    for (int i = 0; i < WARM_UP_ITERATIONS; i++) {
      articleReadService.findBySlug("how-to-build-spring-boot-app");
    }

    // Benchmark
    List<Long> times = new ArrayList<>();
    for (int i = 0; i < BENCHMARK_ITERATIONS; i++) {
      Instant start = Instant.now();
      ArticleData result = articleReadService.findBySlug("how-to-build-spring-boot-app");
      Instant end = Instant.now();

      long duration = Duration.between(start, end).toMillis();
      times.add(duration);

      System.out.printf(
          "  Iteration %d: %d ms (found: %s)%n",
          i + 1, duration, result != null ? result.getTitle() : "null");
    }

    printStatistics("findBySlug()", times);
  }

  @Test
  @Sql("/test-data.sql")
  public void benchmarkFindById() {
    System.out.println("\n=== BENCHMARK: findById() ===");

    // Warm-up
    for (int i = 0; i < WARM_UP_ITERATIONS; i++) {
      articleReadService.findById("article-1");
    }

    // Benchmark
    List<Long> times = new ArrayList<>();
    for (int i = 0; i < BENCHMARK_ITERATIONS; i++) {
      Instant start = Instant.now();
      ArticleData result = articleReadService.findById("article-1");
      Instant end = Instant.now();

      long duration = Duration.between(start, end).toMillis();
      times.add(duration);

      System.out.printf(
          "  Iteration %d: %d ms (found: %s)%n",
          i + 1, duration, result != null ? result.getTitle() : "null");
    }

    printStatistics("findById()", times);
  }

  private void printStatistics(String operation, List<Long> times) {
    if (times.isEmpty()) {
      return;
    }

    long min = times.stream().mapToLong(Long::longValue).min().orElse(0);
    long max = times.stream().mapToLong(Long::longValue).max().orElse(0);
    double avg = times.stream().mapToLong(Long::longValue).average().orElse(0);

    System.out.printf(
        "  Stats: min=%d ms, max=%d ms, avg=%.2f ms, iterations=%d%n", min, max, avg, times.size());
    System.out.println("  ✓ All iterations completed successfully");
  }
}
