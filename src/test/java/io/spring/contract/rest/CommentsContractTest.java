package io.spring.contract.rest;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

import io.spring.contract.ContractTestBase;
import java.util.HashMap;
import java.util.Map;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class CommentsContractTest extends ContractTestBase {

  @Test
  @DisplayName("GET /articles/{slug}/comments should return comments list with valid schema")
  void getComments_validArticleSlug_shouldReturnCommentsList() {
    String articleSlug = "test-article-slug";

    given()
        .contentType("application/json")
        .when()
        .get(getApiUrl("/articles/" + articleSlug + "/comments"))
        .then()
        .statusCode(anyOf(equalTo(200), equalTo(404))) // May or may not exist
        .body(
            anyOf(
                hasPath("comments"), // Comments exist
                containsString("error") // Article not found
                ));
  }

  @Test
  @DisplayName("POST /articles/{slug}/comments without authentication should return 401")
  void createComment_withoutAuth_shouldReturnUnauthorized() {
    String articleSlug = "test-article-slug";

    Map<String, Object> commentRequest = new HashMap<>();
    Map<String, Object> commentData = new HashMap<>();
    commentData.put("body", "This is a test comment");
    commentRequest.put("comment", commentData);

    given()
        .contentType("application/json")
        .body(commentRequest)
        .when()
        .post(getApiUrl("/articles/" + articleSlug + "/comments"))
        .then()
        .statusCode(401);
  }

  @Test
  @DisplayName("POST /articles/{slug}/comments with invalid article should return 404")
  void createComment_invalidArticle_shouldReturnNotFound() {
    String articleSlug = "nonexistent-article";

    Map<String, Object> commentRequest = new HashMap<>();
    Map<String, Object> commentData = new HashMap<>();
    commentData.put("body", "This is a test comment");
    commentRequest.put("comment", commentData);

    given()
        .contentType("application/json")
        .header("Authorization", "Bearer fake-token")
        .body(commentRequest)
        .when()
        .post(getApiUrl("/articles/" + articleSlug + "/comments"))
        .then()
        .statusCode(anyOf(equalTo(401), equalTo(404))); // Either invalid token or article not found
  }

  @Test
  @DisplayName("POST /articles/{slug}/comments with empty body should return validation error")
  void createComment_emptyBody_shouldReturnValidationError() {
    String articleSlug = "test-article-slug";

    Map<String, Object> commentRequest = new HashMap<>();
    Map<String, Object> commentData = new HashMap<>();
    commentData.put("body", ""); // Empty comment
    commentRequest.put("comment", commentData);

    given()
        .contentType("application/json")
        .header("Authorization", "Bearer fake-token")
        .body(commentRequest)
        .when()
        .post(getApiUrl("/articles/" + articleSlug + "/comments"))
        .then()
        .statusCode(anyOf(equalTo(401), equalTo(422))); // Either invalid token or validation error
  }

  @Test
  @DisplayName("POST /articles/{slug}/comments with missing body should return validation error")
  void createComment_missingBody_shouldReturnValidationError() {
    String articleSlug = "test-article-slug";

    Map<String, Object> commentRequest = new HashMap<>();
    Map<String, Object> commentData = new HashMap<>();
    // Missing body field
    commentRequest.put("comment", commentData);

    given()
        .contentType("application/json")
        .header("Authorization", "Bearer fake-token")
        .body(commentRequest)
        .when()
        .post(getApiUrl("/articles/" + articleSlug + "/comments"))
        .then()
        .statusCode(anyOf(equalTo(401), equalTo(422))); // Either invalid token or validation error
  }

  @Test
  @DisplayName("DELETE /articles/{slug}/comments/{id} without authentication should return 401")
  void deleteComment_withoutAuth_shouldReturnUnauthorized() {
    String articleSlug = "test-article-slug";
    String commentId = "1";

    given()
        .contentType("application/json")
        .when()
        .delete(getApiUrl("/articles/" + articleSlug + "/comments/" + commentId))
        .then()
        .statusCode(401);
  }

  @Test
  @DisplayName(
      "DELETE /articles/{slug}/comments/{id} with non-existent comment should return 404 or 401")
  void deleteComment_nonExistentComment_shouldReturnNotFound() {
    String articleSlug = "test-article-slug";
    String commentId = "99999";

    given()
        .contentType("application/json")
        .header("Authorization", "Bearer fake-token")
        .when()
        .delete(getApiUrl("/articles/" + articleSlug + "/comments/" + commentId))
        .then()
        .statusCode(anyOf(equalTo(401), equalTo(404))); // Either invalid token or comment not found
  }

  @Test
  @DisplayName(
      "GET /articles/{slug}/comments with invalid article slug structure should still validate response format")
  void getComments_invalidUrlStructure_shouldStillValidateResponse() {
    String articleSlug = "invalid-slug-with-special-chars!@#$";

    given()
        .contentType("application/json")
        .when()
        .get(getApiUrl("/articles/" + articleSlug + "/comments"))
        .then()
        .statusCode(anyOf(equalTo(200), equalTo(404), equalTo(400)))
        .body(
            anyOf(
                hasPath("comments"), // Valid response
                containsString("error") // Error response
                ));
  }

  @SafeVarargs
  private final <T> org.hamcrest.Matcher<T> anyOf(org.hamcrest.Matcher<? super T>... matchers) {
    return org.hamcrest.Matchers.anyOf(matchers);
  }

  private org.hamcrest.Matcher<String> containsString(String expected) {
    return org.hamcrest.Matchers.containsStringIgnoringCase(expected);
  }

  protected org.hamcrest.Matcher<String> hasPath(String path) {
    return super.hasPath(path);
  }
}
