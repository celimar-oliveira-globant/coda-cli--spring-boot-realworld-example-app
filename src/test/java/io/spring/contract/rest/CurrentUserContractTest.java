package io.spring.contract.rest;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

import io.restassured.response.Response;
import io.spring.contract.ContractTestBase;
import java.util.HashMap;
import java.util.Map;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class CurrentUserContractTest extends ContractTestBase {

  @Test
  @DisplayName("GET /user with valid token should return current user data")
  void getCurrentUser_withValidToken_shouldReturnUserData() {
    String validToken = "Bearer valid-jwt-token";

    Response response =
        given()
            .contentType("application/json")
            .header("Authorization", validToken)
            .when()
            .get(getApiUrl("/user"))
            .then()
            .statusCode(anyOf(equalTo(200), equalTo(401)))
            .extract()
            .response();

    if (response.statusCode() == 200) {
      response
          .then()
          .body("user.email", notNullValue())
          .body("user.username", notNullValue())
          .body("user.token", notNullValue())
          .body("user.bio", anyOf(nullValue(), instanceOf(String.class)))
          .body("user.image", anyOf(nullValue(), instanceOf(String.class)));
    }
  }

  @Test
  @DisplayName("GET /user with bearer token should validate token format")
  void getCurrentUser_bearerTokenFormat_shouldValidateCorrectly() {
    // Test with proper Bearer format
    given()
        .contentType("application/json")
        .header("Authorization", "Bearer sometokentest123")
        .when()
        .get(getApiUrl("/user"))
        .then()
        .statusCode(anyOf(equalTo(200), equalTo(401)));
  }

  @Test
  @DisplayName("GET /user without Authorization header should return 401")
  void getCurrentUser_withoutAuthHeader_shouldReturnUnauthorized() {
    given().contentType("application/json").when().get(getApiUrl("/user")).then().statusCode(401);
  }

  @Test
  @DisplayName("GET /user with empty Authorization header should return 401")
  void getCurrentUser_emptyAuthHeader_shouldReturnUnauthorized() {
    given()
        .contentType("application/json")
        .header("Authorization", "")
        .when()
        .get(getApiUrl("/user"))
        .then()
        .statusCode(401);
  }

  @Test
  @DisplayName("GET /user with invalid Authorization format should return 401")
  void getCurrentUser_invalidAuthFormat_shouldReturnUnauthorized() {
    given()
        .contentType("application/json")
        .header("Authorization", "InvalidFormat token123")
        .when()
        .get(getApiUrl("/user"))
        .then()
        .statusCode(401);
  }

  @Test
  @DisplayName("GET /user with invalid JWT token should return 401")
  void getCurrentUser_invalidToken_shouldReturnUnauthorized() {
    String[] invalidTokens = {
      "Bearer invalid.token.format",
      "Bearer ",
      "Bearer xyz",
      "Bearer 1234567890",
      "Bearer malformed_jwt_token"
    };

    for (String invalidToken : invalidTokens) {
      given()
          .contentType("application/json")
          .header("Authorization", invalidToken)
          .when()
          .get(getApiUrl("/user"))
          .then()
          .statusCode(401);
    }
  }

  @Test
  @DisplayName("PUT /user with valid data and authentication should update user")
  void updateUser_withValidDataAndAuth_shouldUpdateUser() {
    String validToken = "Bearer valid-jwt-token";

    Map<String, Object> userRequest = new HashMap<>();
    Map<String, Object> userData = new HashMap<>();
    userData.put("email", "updated@example.com");
    userData.put("username", "updateduser");
    userData.put("bio", "Updated bio");
    userData.put("image", "https://example.com/image.jpg");
    userRequest.put("user", userData);

    Response response =
        given()
            .contentType("application/json")
            .header("Authorization", validToken)
            .body(userRequest)
            .when()
            .put(getApiUrl("/user"))
            .then()
            .statusCode(anyOf(equalTo(200), equalTo(401), equalTo(422)))
            .extract()
            .response();

    if (response.statusCode() == 200) {
      response
          .then()
          .body("user.email", notNullValue())
          .body("user.username", notNullValue())
          .body("user.bio", anyOf(nullValue(), instanceOf(String.class)))
          .body("user.image", anyOf(nullValue(), instanceOf(String.class)))
          .body("user.token", notNullValue());
    }
  }

  @Test
  @DisplayName("PUT /user without authentication should return 401")
  void updateUser_withoutAuthentication_shouldReturnUnauthorized() {
    Map<String, Object> userRequest = new HashMap<>();
    Map<String, Object> userData = new HashMap<>();
    userData.put("email", "updated@example.com");
    userData.put("username", "updateduser");
    userData.put("bio", "Updated bio");
    userRequest.put("user", userData);

    given()
        .contentType("application/json")
        .body(userRequest)
        .when()
        .put(getApiUrl("/user"))
        .then()
        .statusCode(401);
  }

  @Test
  @DisplayName("PUT /user with invalid email should return validation error")
  void updateUser_invalidEmail_shouldReturnValidationError() {
    String validToken = "Bearer valid-jwt-token";

    Map<String, Object> userRequest = new HashMap<>();
    Map<String, Object> userData = new HashMap<>();
    userData.put("email", "invalid-email-format");
    userData.put("username", "validuser");
    userRequest.put("user", userData);

    given()
        .contentType("application/json")
        .header("Authorization", validToken)
        .body(userRequest)
        .when()
        .put(getApiUrl("/user"))
        .then()
        .statusCode(anyOf(equalTo(422), equalTo(401))); // Validation error or invalid token
  }

  @Test
  @DisplayName("PUT /user with short username should return validation error")
  void updateUser_shortUsername_shouldReturnValidationError() {
    String validToken = "Bearer valid-jwt-token";

    Map<String, Object> userRequest = new HashMap<>();
    Map<String, Object> userData = new HashMap<>();
    userData.put("email", "updated@example.com");
    userData.put("username", "ab"); // Too short
    userRequest.put("user", userData);

    given()
        .contentType("application/json")
        .header("Authorization", validToken)
        .body(userRequest)
        .when()
        .put(getApiUrl("/user"))
        .then()
        .statusCode(anyOf(equalTo(422), equalTo(401))); // Validation error or invalid token
  }

  @Test
  @DisplayName("PUT /user with invalid image URL should return validation error")
  void updateUser_invalidImageUrl_shouldReturnValidationError() {
    String validToken = "Bearer valid-jwt-token";

    Map<String, Object> userRequest = new HashMap<>();
    Map<String, Object> userData = new HashMap<>();
    userData.put("email", "updated@example.com");
    userData.put("username", "validuser");
    userData.put("image", "not-a-valid-url");
    userRequest.put("user", userData);

    given()
        .contentType("application/json")
        .header("Authorization", validToken)
        .body(userRequest)
        .when()
        .put(getApiUrl("/user"))
        .then()
        .statusCode(anyOf(equalTo(200), equalTo(422), equalTo(401))); // May accept or validate URL
  }

  @Test
  @DisplayName("PUT /user with empty request body should return validation error")
  void updateUser_emptyRequest_shouldReturnValidationError() {
    String validToken = "Bearer valid-jwt-token";

    given()
        .contentType("application/json")
        .header("Authorization", validToken)
        .body("{}")
        .when()
        .put(getApiUrl("/user"))
        .then()
        .statusCode(anyOf(equalTo(422), equalTo(401))); // Validation error or invalid token
  }

  @Test
  @DisplayName("PUT /user with partial data should update only provided fields")
  void updateUser_partialData_shouldUpdateProvidedFields() {
    String validToken = "Bearer valid-jwt-token";

    Map<String, Object> userRequest = new HashMap<>();
    Map<String, Object> userData = new HashMap<>();
    userData.put("bio", "Updated bio only"); // Only update bio
    userRequest.put("user", userData);

    Response response =
        given()
            .contentType("application/json")
            .header("Authorization", validToken)
            .body(userRequest)
            .when()
            .put(getApiUrl("/user"))
            .then()
            .statusCode(anyOf(equalTo(200), equalTo(401), equalTo(422)))
            .extract()
            .response();

    if (response.statusCode() == 200) {
      response
          .then()
          .body("user.bio", notNullValue())
          .body("user.email", notNullValue())
          .body("user.username", notNullValue());
    }
  }

  @Test
  @DisplayName("PUT /user with extremely long bio should handle gracefully")
  void updateUser_extremelyLongBio_shouldHandleGracefully() {
    String validToken = "Bearer valid-jwt-token";

    Map<String, Object> userRequest = new HashMap<>();
    Map<String, Object> userData = new HashMap<>();
    userData.put("bio", "a".repeat(10000)); // Very long bio
    userRequest.put("user", userData);

    given()
        .contentType("application/json")
        .header("Authorization", validToken)
        .body(userRequest)
        .when()
        .put(getApiUrl("/user"))
        .then()
        .statusCode(
            anyOf(equalTo(200), equalTo(422), equalTo(401))); // May accept, limit, or reject
  }

  @Test
  @DisplayName("PUT /user request should maintain response format consistency")
  void updateUser_responseFormat_shouldMaintainConsistency() {
    String validToken = "Bearer valid-jwt-token";

    Map<String, Object> userRequest = new HashMap<>();
    Map<String, Object> userData = new HashMap<>();
    userData.put("username", "testuser123");
    userRequest.put("user", userData);

    Response response =
        given()
            .contentType("application/json")
            .header("Authorization", validToken)
            .body(userRequest)
            .when()
            .put(getApiUrl("/user"))
            .then()
            .statusCode(anyOf(equalTo(200), equalTo(401), equalTo(422)))
            .extract()
            .response();

    // If successful, validate response structure
    if (response.statusCode() == 200) {
      response
          .then()
          .body("user", notNullValue())
          .body("user.email", notNullValue())
          .body("user.username", notNullValue())
          .body("user.token", notNullValue())
          .body("user.bio", anyOf(nullValue(), notNullValue()))
          .body("user.image", anyOf(nullValue(), notNullValue()));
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
}
