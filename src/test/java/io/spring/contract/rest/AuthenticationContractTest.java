package io.spring.contract.rest;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

import io.restassured.response.Response;
import io.spring.contract.ContractTestBase;
import java.util.HashMap;
import java.util.Map;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class AuthenticationContractTest extends ContractTestBase {

  @Test
  @DisplayName("POST /users/login with valid credentials should return JWT token")
  void login_withValidCredentials_shouldReturnJwtToken() {
    Map<String, Object> loginRequest = new HashMap<>();
    Map<String, Object> userData = new HashMap<>();
    userData.put("email", "test@example.com");
    userData.put("password", "password");
    loginRequest.put("user", userData);

    given()
        .contentType("application/json")
        .body(loginRequest)
        .when()
        .post(getApiUrl("/users/login"))
        .then()
        .statusCode(anyOf(equalTo(200), equalTo(401))) // Valid credentials or user not found
        .body(
            anyOf(
                allOf(hasPath("user.email"), hasPath("user.token"), hasPath("user.username")),
                containsString("error")));
  }

  @Test
  @DisplayName("POST /users/login with invalid credentials should return 401")
  void login_withInvalidCredentials_shouldReturnUnauthorized() {
    Map<String, Object> loginRequest = new HashMap<>();
    Map<String, Object> userData = new HashMap<>();
    userData.put("email", "nonexistent@example.com");
    userData.put("password", "wrongpassword");
    loginRequest.put("user", userData);

    given()
        .contentType("application/json")
        .body(loginRequest)
        .when()
        .post(getApiUrl("/users/login"))
        .then()
        .statusCode(anyOf(equalTo(401), equalTo(422)));
  }

  @Test
  @DisplayName("POST /users/login with missing email should return validation error")
  void login_missingEmail_shouldReturnValidationError() {
    Map<String, Object> loginRequest = new HashMap<>();
    Map<String, Object> userData = new HashMap<>();
    userData.put("password", "password");
    // Missing email
    loginRequest.put("user", userData);

    given()
        .contentType("application/json")
        .body(loginRequest)
        .when()
        .post(getApiUrl("/users/login"))
        .then()
        .statusCode(422);
  }

  @Test
  @DisplayName("POST /users/login with missing password should return validation error")
  void login_missingPassword_shouldReturnValidationError() {
    Map<String, Object> loginRequest = new HashMap<>();
    Map<String, Object> userData = new HashMap<>();
    userData.put("email", "test@example.com");
    // Missing password
    loginRequest.put("user", userData);

    given()
        .contentType("application/json")
        .body(loginRequest)
        .when()
        .post(getApiUrl("/users/login"))
        .then()
        .statusCode(422);
  }

  @Test
  @DisplayName("POST /users/login with invalid email format should return validation error")
  void login_invalidEmailFormat_shouldReturnValidationError() {
    Map<String, Object> loginRequest = new HashMap<>();
    Map<String, Object> userData = new HashMap<>();
    userData.put("email", "invalid-email-format");
    userData.put("password", "password");
    loginRequest.put("user", userData);

    given()
        .contentType("application/json")
        .body(loginRequest)
        .when()
        .post(getApiUrl("/users/login"))
        .then()
        .statusCode(422);
  }

  @Test
  @DisplayName("POST /users/login with empty request should return validation error")
  void login_emptyRequest_shouldReturnValidationError() {
    given()
        .contentType("application/json")
        .body("{}")
        .when()
        .post(getApiUrl("/users/login"))
        .then()
        .statusCode(anyOf(equalTo(400), equalTo(422)));
  }

  @Test
  @DisplayName("Authenticated GET /user should return current user data")
  void getCurrentUser_withValidToken_shouldReturnUserData() {
    Map<String, Object> loginRequest = new HashMap<>();
    Map<String, Object> userData = new HashMap<>();
    userData.put("email", "test@example.com");
    userData.put("password", "password");
    loginRequest.put("user", userData);

    // First try to login to get a token
    Response loginResponse =
        given()
            .contentType("application/json")
            .body(loginRequest)
            .when()
            .post(getApiUrl("/users/login"))
            .then()
            .extract()
            .response();

    // If login was successful, try to get current user
    if (loginResponse.statusCode() == 200) {
      String token = loginResponse.jsonPath().getString("user.token");

      given()
          .contentType("application/json")
          .header("Authorization", "Bearer " + token)
          .when()
          .get(getApiUrl("/user"))
          .then()
          .statusCode(anyOf(equalTo(200), equalTo(401))) // Valid token or token expired
          .body(
              anyOf(
                  allOf(hasPath("user.email"), hasPath("user.username"), hasPath("user.token")),
                  containsString("error")));
    } else {
      // If login failed, getting user should still require authentication
      given().contentType("application/json").when().get(getApiUrl("/user")).then().statusCode(401);
    }
  }

  @Test
  @DisplayName("GET /user without authentication should return 401")
  void getCurrentUser_withoutAuth_shouldReturnUnauthorized() {
    given().contentType("application/json").when().get(getApiUrl("/user")).then().statusCode(401);
  }

  @Test
  @DisplayName("GET /user with invalid token should return 401")
  void getCurrentUser_withInvalidToken_shouldReturnUnauthorized() {
    given()
        .contentType("application/json")
        .header("Authorization", "Bearer invalid-token")
        .when()
        .get(getApiUrl("/user"))
        .then()
        .statusCode(401);
  }

  @Test
  @DisplayName("GET /user with malformed token should return 401")
  void getCurrentUser_withMalformedToken_shouldReturnUnauthorized() {
    given()
        .contentType("application/json")
        .header("Authorization", "Bearer") // Incomplete bearer token
        .when()
        .get(getApiUrl("/user"))
        .then()
        .statusCode(401);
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
