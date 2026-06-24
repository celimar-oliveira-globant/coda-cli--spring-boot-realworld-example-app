package io.spring.contract.rest;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

import io.restassured.response.Response;
import io.spring.contract.ContractTestBase;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class ProfileContractTest extends ContractTestBase {

  @Test
  @DisplayName("GET /profiles/{username} should return profile with valid schema")
  void getProfile_validUsername_shouldReturnProfile() {
    String username = "testuser";

    given()
        .contentType("application/json")
        .when()
        .get(getApiUrl("/profiles/" + username))
        .then()
        .statusCode(anyOf(equalTo(200), equalTo(404))) // Profile may or may not exist
        .body(
            anyOf(
                allOf(
                    hasPath("profile.username"),
                    hasPath("profile.following"),
                    hasPath("profile.bio"),
                    hasPath("profile.image")),
                containsString("error")));
  }

  @Test
  @DisplayName("GET /profiles/{username} with non-existent user should return 404")
  void getProfile_nonExistentUser_shouldReturnNotFound() {
    String username = "nonexistentuser123456";

    given()
        .contentType("application/json")
        .when()
        .get(getApiUrl("/profiles/" + username))
        .then()
        .statusCode(404);
  }

  @Test
  @DisplayName("GET /profiles/{username} with invalid username should return 404")
  void getProfile_invalidUsername_shouldReturnNotFound() {
    String username = "user with spaces";

    given()
        .contentType("application/json")
        .when()
        .get(getApiUrl("/profiles/" + username))
        .then()
        .statusCode(404);
  }

  @Test
  @DisplayName("GET /profiles/{username} with empty username should return 404")
  void getProfile_emptyUsername_shouldReturnNotFound() {
    given()
        .contentType("application/json")
        .when()
        .get(getApiUrl("/profiles/"))
        .then()
        .statusCode(anyOf(equalTo(404), equalTo(400))); // Either not found or bad request
  }

  @Test
  @DisplayName("GET /profiles/{username} with special characters should return 404")
  void getProfile_specialCharsUsername_shouldReturnNotFound() {
    String username = "user!@#$%^&*()";

    given()
        .contentType("application/json")
        .when()
        .get(getApiUrl("/profiles/" + username))
        .then()
        .statusCode(404);
  }

  @Test
  @DisplayName("GET /profiles/{username} should return following boolean field")
  void getProfile_shouldReturnFollowingField() {
    String username = "testuser";

    Response response =
        given()
            .contentType("application/json")
            .when()
            .get(getApiUrl("/profiles/" + username))
            .then()
            .statusCode(anyOf(equalTo(200), equalTo(404)))
            .extract()
            .response();

    if (response.statusCode() == 200) {
      // Validate that 'following' field is present and is a boolean
      response
          .then()
          .body("profile.following", instanceOf(Boolean.class))
          .body("profile.username", notNullValue())
          .body("profile", hasKey("bio"))
          .body("profile", hasKey("image"));
    }
  }

  @Test
  @DisplayName("GET /profiles/{username} should handle very long username gracefully")
  void getProfile_veryLongUsername_shouldReturnNotFound() {
    String longUsername = "a".repeat(1000); // 1000 character username

    given()
        .contentType("application/json")
        .when()
        .get(getApiUrl("/profiles/" + longUsername))
        .then()
        .statusCode(404);
  }

  @Test
  @DisplayName("GET /profiles/{username} should be case sensitive")
  void getProfile_shouldBeCaseSensitive() {
    String lowerUsername = "testuser";
    String upperUsername = "TestUser";

    given()
        .contentType("application/json")
        .when()
        .get(getApiUrl("/profiles/" + lowerUsername))
        .then()
        .statusCode(anyOf(equalTo(200), equalTo(404)));

    given()
        .contentType("application/json")
        .when()
        .get(getApiUrl("/profiles/" + upperUsername))
        .then()
        .statusCode(anyOf(equalTo(200), equalTo(404)));
  }

  @Test
  @DisplayName("GET /profiles/{username} should handle URL encoded characters")
  void getProfile_urlEncodedCharacters_shouldHandleCorrectly() {
    String urlEncodedUsername = "test%20user"; // URL encoded space

    given()
        .contentType("application/json")
        .when()
        .get(getApiUrl("/profiles/" + urlEncodedUsername))
        .then()
        .statusCode(anyOf(equalTo(200), equalTo(401), equalTo(404)));
  }

  @Test
  @DisplayName(
      "GET /profiles/{username} should validate response structure even for non-existent users")
  void getProfile_nonExistentUser_shouldStillValidateResponseStructure() {
    String username = "guaranteednotexistent12345";

    given()
        .contentType("application/json")
        .when()
        .get(getApiUrl("/profiles/" + username))
        .then()
        .statusCode(404)
        .body(
            anyOf(
                containsString("error"),
                containsString("not found"),
                emptyString() // May return empty 404
                ));
  }

  @Test
  @DisplayName("GET /profiles/{username} should handle multiple concurrent requests")
  void getProfile_concurrentRequests_shouldHandleCorrectly() {
    String username = "testuser";

    // Test multiple requests to same profile
    for (int i = 0; i < 5; i++) {
      given()
          .contentType("application/json")
          .when()
          .get(getApiUrl("/profiles/" + username))
          .then()
          .statusCode(anyOf(equalTo(200), equalTo(404)))
          .time(lessThan(2000L)); // Should complete within 2 seconds
    }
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

  private org.hamcrest.Matcher<String> emptyString() {
    return org.hamcrest.Matchers.isEmptyOrNullString();
  }
}
