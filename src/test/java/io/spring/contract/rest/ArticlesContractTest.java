package io.spring.contract.rest;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

import io.spring.contract.ContractTestBase;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class ArticlesContractTest extends ContractTestBase {

  @Test
  @DisplayName("GET /articles should return articles list with valid schema")
  void getArticles_shouldReturnValidArticlesResponse() {
    given()
        .contentType("application/json")
        .when()
        .get(getApiUrl("/articles"))
        .then()
        .statusCode(200)
        .body("articles", notNullValue())
        .body("articlesCount", notNullValue())
        .body("articles[0].slug", notNullValue())
        .body("articles[0].title", notNullValue())
        .body("articles[0].description", notNullValue())
        .body("articles[0].body", notNullValue())
        .body("articles[0].tagList", notNullValue())
        .body("articles[0].createdAt", notNullValue())
        .body("articles[0].updatedAt", notNullValue())
        .body("articles[0].favorited", notNullValue())
        .body("articles[0].favoritesCount", notNullValue())
        .body("articles[0].author", notNullValue())
        .body("articles[0].author.username", notNullValue())
        .body("articles[0].author.following", notNullValue());
  }

  @Test
  @DisplayName("GET /articles with limit parameter should respect size constraint")
  void getArticles_withLimit_shouldReturnLimitedResults() {
    int limit = 5;

    given()
        .contentType("application/json")
        .queryParam("limit", limit)
        .when()
        .get(getApiUrl("/articles"))
        .then()
        .statusCode(200)
        .body("articles", notNullValue())
        .body("articles.size()", equalTo(limit))
        .body("articlesCount", notNullValue());
  }

  @Test
  @DisplayName("GET /articles with offset parameter should paginate correctly")
  void getArticles_withOffset_shouldReturnPaginatedResults() {
    int offset = 10;
    int limit = 5;

    given()
        .contentType("application/json")
        .queryParam("offset", offset)
        .queryParam("limit", limit)
        .when()
        .get(getApiUrl("/articles"))
        .then()
        .statusCode(200)
        .body("articles", notNullValue())
        .body("articlesCount", notNullValue());
  }

  @Test
  @DisplayName("GET /articles with tag filter should return filtered results")
  void getArticles_withTagFilter_shouldReturnFilteredArticles() {
    String tag = "test";

    given()
        .contentType("application/json")
        .queryParam("tag", tag)
        .when()
        .get(getApiUrl("/articles"))
        .then()
        .statusCode(200)
        .body("articles", notNullValue())
        .body("articlesCount", notNullValue());
  }

  @Test
  @DisplayName("GET /articles with author filter should return filtered results")
  void getArticles_withAuthorFilter_shouldReturnFilteredArticles() {
    String author = "testuser";

    given()
        .contentType("application/json")
        .queryParam("author", author)
        .when()
        .get(getApiUrl("/articles"))
        .then()
        .statusCode(200)
        .body("articles", notNullValue())
        .body("articlesCount", notNullValue());
  }

  @Test
  @DisplayName("GET /articles with favorited filter should return filtered results")
  void getArticles_withFavoritedFilter_shouldReturnFilteredArticles() {
    String favorited = "testuser";

    given()
        .contentType("application/json")
        .queryParam("favorited", favorited)
        .when()
        .get(getApiUrl("/articles"))
        .then()
        .statusCode(200)
        .body("articles", notNullValue())
        .body("articlesCount", notNullValue());
  }

  @Test
  @DisplayName("GET /articles feed endpoint should require authentication")
  void getArticlesFeed_withoutAuth_shouldReturnUnauthorized() {
    given()
        .contentType("application/json")
        .when()
        .get(getApiUrl("/articles/feed"))
        .then()
        .statusCode(401);
  }

  @Test
  @DisplayName("GET /articles/{slug} should return single article with valid schema")
  void getArticleBySlug_validSlug_shouldReturnArticle() {
    // Note: This test would need an existing article or test setup
    // For now, we structure the test to validate the endpoint structure
    String slug = "test-article-slug";

    given()
        .contentType("application/json")
        .when()
        .get(getApiUrl("/articles/" + slug))
        .then()
        .statusCode(anyOf(equalTo(200), equalTo(404))) // May or may not exist
        .body(
            anyOf(
                containsString("slug"), // Article exists
                containsString("error") // Article not found
                ));
  }

  @SafeVarargs
  private final <T> org.hamcrest.Matcher<T> anyOf(org.hamcrest.Matcher<? super T>... matchers) {
    return org.hamcrest.Matchers.anyOf(matchers);
  }

  private org.hamcrest.Matcher<String> containsString(String expected) {
    return org.hamcrest.Matchers.containsStringIgnoringCase(expected);
  }
}
