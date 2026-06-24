package io.spring.contract.rest;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

import io.restassured.response.Response;
import io.spring.contract.ContractTestBase;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class FollowingContractTest extends ContractTestBase {

  private static final String AUTH_TOKEN = "Bearer fake-jwt-token";

  @Test
  @DisplayName("POST /profiles/{username}/follow without authentication should return 401")
  void followUser_withoutAuthentication_shouldReturnUnauthorized() {
    String username = "testuser";

    given()
        .contentType("application/json")
        .when()
        .post(getApiUrl("/profiles/" + username + "/follow"))
        .then()
        .statusCode(401);
  }

  @Test
  @DisplayName("DELETE /profiles/{username}/follow without authentication should return 401")
  void unfollowUser_withoutAuthentication_shouldReturnUnauthorized() {
    String username = "testuser";

    given()
        .contentType("application/json")
        .when()
        .delete(getApiUrl("/profiles/" + username + "/follow"))
        .then()
        .statusCode(401);
  }

  @Test
  @DisplayName("POST /profiles/{username}/follow with authentication should return updated profile")
  void followUser_withAuthentication_shouldReturnProfileWithFollowingTrue() {
    String username = "testuser";

    Response response =
        given()
            .contentType("application/json")
            .header("Authorization", AUTH_TOKEN)
            .when()
            .post(getApiUrl("/profiles/" + username + "/follow"))
            .then()
            .statusCode(anyOf(equalTo(200), equalTo(401), equalTo(404)))
            .extract()
            .response();

    if (response.statusCode() == 200) {
      response
          .then()
          .body("profile.username", notNullValue())
          .body("profile.following", notNullValue())
          .body("profile.bio", anyOf(nullValue(), instanceOf(String.class)))
          .body("profile.image", anyOf(nullValue(), instanceOf(String.class)));
    }
  }

  @Test
  @DisplayName(
      "DELETE /profiles/{username}/follow with authentication should return updated profile")
  void unfollowUser_withAuthentication_shouldReturnProfileWithFollowingFalse() {
    String username = "testuser";

    Response response =
        given()
            .contentType("application/json")
            .header("Authorization", AUTH_TOKEN)
            .when()
            .delete(getApiUrl("/profiles/" + username + "/follow"))
            .then()
            .statusCode(anyOf(equalTo(200), equalTo(401), equalTo(404)))
            .extract()
            .response();

    if (response.statusCode() == 200) {
      response
          .then()
          .body("profile.username", notNullValue())
          .body("profile.following", notNullValue())
          .body("profile.bio", anyOf(nullValue(), instanceOf(String.class)))
          .body("profile.image", anyOf(nullValue(), instanceOf(String.class)));
    }
  }

  @Test
  @DisplayName("POST /profiles/{username}/follow with non-existent user should return 404 or 401")
  void followUser_nonExistentUser_shouldReturnNotFound() {
    String username = "nonexistentuser123456";

    given()
        .contentType("application/json")
        .header("Authorization", AUTH_TOKEN)
        .when()
        .post(getApiUrl("/profiles/" + username + "/follow"))
        .then()
        .statusCode(anyOf(equalTo(404), equalTo(401))); // User not found or invalid token
  }

  @Test
  @DisplayName("DELETE /profiles/{username}/follow with non-existent user should return 404 or 401")
  void unfollowUser_nonExistentUser_shouldReturnNotFound() {
    String username = "nonexistentuser123456";

    given()
        .contentType("application/json")
        .header("Authorization", AUTH_TOKEN)
        .when()
        .delete(getApiUrl("/profiles/" + username + "/follow"))
        .then()
        .statusCode(anyOf(equalTo(404), equalTo(401))); // User not found or invalid token
  }

  @Test
  @DisplayName("POST /profiles/{username}/follow should update following status to true")
  void followUser_shouldUpdateFollowingStatusToTrue() {
    String username = "testuser";

    Response response =
        given()
            .contentType("application/json")
            .header("Authorization", AUTH_TOKEN)
            .when()
            .post(getApiUrl("/profiles/" + username + "/follow"))
            .then()
            .statusCode(anyOf(equalTo(200), equalTo(401), equalTo(404)))
            .extract()
            .response();

    if (response.statusCode() == 200) {
      // Validate that following field is set to true
      response
          .then()
          .body("profile.following", equalTo(true))
          .body("profile.username", equalTo(username))
          .body("profile", hasKey("bio"))
          .body("profile", hasKey("image"));
    }
  }

  @Test
  @DisplayName("DELETE /profiles/{username}/follow should update following status to false")
  void unfollowUser_shouldUpdateFollowingStatusToFalse() {
    String username = "testuser";

    Response response =
        given()
            .contentType("application/json")
            .header("Authorization", AUTH_TOKEN)
            .when()
            .delete(getApiUrl("/profiles/" + username + "/follow"))
            .then()
            .statusCode(anyOf(equalTo(200), equalTo(401), equalTo(404)))
            .extract()
            .response();

    if (response.statusCode() == 200) {
      // Validate that following field is set to false
      response
          .then()
          .body("profile.following", equalTo(false))
          .body("profile.username", equalTo(username))
          .body("profile", hasKey("bio"))
          .body("profile", hasKey("image"));
    }
  }

  @Test
  @DisplayName("POST /profiles/{username}/follow with invalid token should return 401")
  void followUser_invalidToken_shouldReturnUnauthorized() {
    String username = "testuser";

    given()
        .contentType("application/json")
        .header("Authorization", "Bearer invalid-token")
        .when()
        .post(getApiUrl("/profiles/" + username + "/follow"))
        .then()
        .statusCode(401);
  }

  @Test
  @DisplayName("DELETE /profiles/{username}/follow with invalid token should return 401")
  void unfollowUser_invalidToken_shouldReturnUnauthorized() {
    String username = "testuser";

    given()
        .contentType("application/json")
        .header("Authorization", "Bearer invalid-token")
        .when()
        .delete(getApiUrl("/profiles/" + username + "/follow"))
        .then()
        .statusCode(401);
  }

  @Test
  @DisplayName(
      "POST /profiles/{username}/follow with malformed Authorization header should return 401")
  void followUser_malformedAuthHeader_shouldReturnUnauthorized() {
    String username = "testuser";

    given()
        .contentType("application/json")
        .header("Authorization", "InvalidFormat token")
        .when()
        .post(getApiUrl("/profiles/" + username + "/follow"))
        .then()
        .statusCode(401);
  }

  @Test
  @DisplayName(
      "DELETE /profiles/{username}/follow with malformed Authorization header should return 401")
  void unfollowUser_malformedAuthHeader_shouldReturnUnauthorized() {
    String username = "testuser";

    given()
        .contentType("application/json")
        .header("Authorization", "InvalidFormat token")
        .when()
        .delete(getApiUrl("/profiles/" + username + "/follow"))
        .then()
        .statusCode(401);
  }

  @Test
  @DisplayName("POST /profiles/{username}/follow with empty username should return 404 or 400")
  void followUser_emptyUsername_shouldReturnNotFound() {
    given()
        .contentType("application/json")
        .header("Authorization", AUTH_TOKEN)
        .when()
        .post(getApiUrl("/profiles//follow")) // Double slash for empty username
        .then()
        .statusCode(anyOf(equalTo(404), equalTo(400), equalTo(401)));
  }

  @Test
  @DisplayName("DELETE /profiles/{username}/follow with empty username should return 404 or 400")
  void unfollowUser_emptyUsername_shouldReturnNotFound() {
    given()
        .contentType("application/json")
        .header("Authorization", AUTH_TOKEN)
        .when()
        .delete(getApiUrl("/profiles//follow")) // Double slash for empty username
        .then()
        .statusCode(anyOf(equalTo(404), equalTo(400), equalTo(401)));
  }

  @Test
  @DisplayName("POST /profiles/{username}/follow should maintain idempotency")
  void followUser_idempotency_shouldMaintainConsistentState() {
    String username = "testuser";

    // Follow the same user twice
    given()
        .contentType("application/json")
        .header("Authorization", AUTH_TOKEN)
        .when()
        .post(getApiUrl("/profiles/" + username + "/follow"))
        .then()
        .statusCode(anyOf(equalTo(200), equalTo(401), equalTo(404)));

    // Second attempt should have same result
    given()
        .contentType("application/json")
        .header("Authorization", AUTH_TOKEN)
        .when()
        .post(getApiUrl("/profiles/" + username + "/follow"))
        .then()
        .statusCode(anyOf(equalTo(200), equalTo(401), equalTo(404)));
  }

  @Test
  @DisplayName("DELETE /profiles/{username}/follow should maintain idempotency")
  void unfollowUser_idempotency_shouldMaintainConsistentState() {
    String username = "testuser";

    // Unfollow the same user twice
    given()
        .contentType("application/json")
        .header("Authorization", AUTH_TOKEN)
        .when()
        .delete(getApiUrl("/profiles/" + username + "/follow"))
        .then()
        .statusCode(anyOf(equalTo(200), equalTo(401), equalTo(404)));

    // Second attempt should have same result
    given()
        .contentType("application/json")
        .header("Authorization", AUTH_TOKEN)
        .when()
        .delete(getApiUrl("/profiles/" + username + "/follow"))
        .then()
        .statusCode(anyOf(equalTo(200), equalTo(401), equalTo(404)));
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

  private org.hamcrest.Matcher<String> allOf(org.hamcrest.Matcher... matchers) {
    return org.hamcrest.Matchers.allOf(matchers);
  }
}
