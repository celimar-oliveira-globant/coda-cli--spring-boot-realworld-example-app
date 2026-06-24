package io.spring.contract;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.lessThan;

import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

public class PerformanceBenchmarkTest extends ContractTestBase {

  private static final int PERFORMANCE_TIMEOUT_SECONDS = 30;
  private static final long SINGLE_REQUEST_MAX_MS = 2000L; // 2 seconds per request
  private static final int CONCURRENT_REQUESTS = 5;

  @Test
  @DisplayName("REST API endpoints should meet performance targets")
  @Timeout(value = PERFORMANCE_TIMEOUT_SECONDS, unit = TimeUnit.SECONDS)
  void restEndpoints_shouldMeetPerformanceTargets() {
    // Test multiple endpoints for performance
    testEndpointPerformance("/tags");
    testEndpointPerformance("/articles");

    System.out.println("Performance test completed successfully");
  }

  @Test
  @DisplayName("GraphQL queries should meet performance targets")
  @Timeout(value = PERFORMANCE_TIMEOUT_SECONDS, unit = TimeUnit.SECONDS)
  void graphqlQueries_shouldMeetPerformanceTargets() {
    String articlesQuery =
        """
            query {
                articles(first: 10) {
                    edges {
                        node {
                            slug
                            title
                        }
                    }
                }
            }
            """;

    Map<String, Object> requestBody = Map.of("query", articlesQuery);

    given()
        .contentType("application/json")
        .body(requestBody)
        .when()
        .post(getApiUrl("/graphql"))
        .then()
        .statusCode(200)
        .time(lessThan(SINGLE_REQUEST_MAX_MS));

    System.out.println("GraphQL performance test completed successfully");
  }

  @Test
  @DisplayName("Concurrent requests should handle load")
  @Timeout(value = PERFORMANCE_TIMEOUT_SECONDS, unit = TimeUnit.SECONDS)
  void concurrentRequests_shouldHandleLoad() {
    long startTime = System.currentTimeMillis();

    // Run multiple concurrent requests
    Thread[] threads = new Thread[CONCURRENT_REQUESTS];
    for (int i = 0; i < CONCURRENT_REQUESTS; i++) {
      threads[i] =
          new Thread(
              () -> {
                given()
                    .contentType("application/json")
                    .when()
                    .get(getApiUrl("/tags"))
                    .then()
                    .statusCode(200);
              });
    }

    // Start all threads
    for (Thread thread : threads) {
      thread.start();
    }

    // Wait for all threads to complete
    for (Thread thread : threads) {
      try {
        thread.join();
      } catch (InterruptedException e) {
        Thread.currentThread().interrupt();
        throw new RuntimeException("Performance test interrupted", e);
      }
    }

    long totalTime = System.currentTimeMillis() - startTime;
    long avgTimePerRequest = totalTime / CONCURRENT_REQUESTS;

    System.out.println(
        "Concurrent test completed - Total: "
            + totalTime
            + "ms, Avg per request: "
            + avgTimePerRequest
            + "ms");

    // Ensure average time per concurrent request is reasonable
    org.junit.jupiter.api.Assertions.assertTrue(
        avgTimePerRequest < SINGLE_REQUEST_MAX_MS * 2, // Allow some overhead for concurrency
        "Average time per concurrent request (" + avgTimePerRequest + "ms) exceeds threshold");
  }

  private void testEndpointPerformance(String endpoint) {
    given()
        .contentType("application/json")
        .when()
        .get(getApiUrl(endpoint))
        .then()
        .statusCode(200)
        .time(lessThan(SINGLE_REQUEST_MAX_MS));
  }
}
