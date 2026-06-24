package io.spring.contract.rest;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

import io.spring.contract.ContractTestBase;
import java.util.HashMap;
import java.util.Map;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class UsersContractTest extends ContractTestBase {

  @Test
  @DisplayName("POST /users should create new user with valid schema")
  void registerUser_withValidData_shouldCreateUserSuccessfully() {
    String uniqueSuffix = String.valueOf(System.nanoTime());
    String username = "testuser" + uniqueSuffix;
    String email = "test" + uniqueSuffix + "@example.com";

    Map<String, Object> userRequest = new HashMap<>();
    Map<String, Object> userData = new HashMap<>();
    userData.put("username", username);
    userData.put("email", email);
    userData.put("password", "password123");
    userRequest.put("user", userData);

    given()
        .contentType("application/json")
        .body(userRequest)
        .when()
        .post(getApiUrl("/users"))
        .then()
        .statusCode(201)
        .body("user", notNullValue())
        .body("user.email", equalTo(email))
        .body("user.username", equalTo(username))
        .body("user.token", notNullValue())
        .body("user.bio", anyOf(nullValue(), instanceOf(String.class)))
        .body("user.image", anyOf(nullValue(), instanceOf(String.class)));
  }

  @Test
  @DisplayName("POST /users with invalid email should return validation error")
  void registerUser_withInvalidEmail_shouldReturnValidationError() {
    Map<String, Object> userRequest = new HashMap<>();
    Map<String, Object> userData = new HashMap<>();
    userData.put("username", "testuser123");
    userData.put("email", "invalid-email");
    userData.put("password", "password123");
    userRequest.put("user", userData);

    given()
        .contentType("application/json")
        .body(userRequest)
        .when()
        .post(getApiUrl("/users"))
        .then()
        .statusCode(422);
  }

  @Test
  @DisplayName("POST /users with short username should return validation error")
  void registerUser_withShortUsername_shouldReturnValidationError() {
    Map<String, Object> userRequest = new HashMap<>();
    Map<String, Object> userData = new HashMap<>();
    userData.put("username", "ab");
    userData.put("email", "test@example.com");
    userData.put("password", "password123");
    userRequest.put("user", userData);

    given()
        .contentType("application/json")
        .body(userRequest)
        .when()
        .post(getApiUrl("/users"))
        .then()
        .statusCode(422);
  }

  @Test
  @DisplayName("POST /users with missing required fields should return validation error")
  void registerUser_missingRequiredFields_shouldReturnValidationError() {
    Map<String, Object> userRequest = new HashMap<>();
    Map<String, Object> userData = new HashMap<>();
    userData.put("username", "testuser123");
    // Missing email and password
    userRequest.put("user", userData);

    given()
        .contentType("application/json")
        .body(userRequest)
        .when()
        .post(getApiUrl("/users"))
        .then()
        .statusCode(422);
  }

  @Test
  @DisplayName("POST /users with empty request should return validation error")
  void registerUser_emptyRequest_shouldReturnValidationError() {
    given()
        .contentType("application/json")
        .body("{}")
        .when()
        .post(getApiUrl("/users"))
        .then()
        .statusCode(anyOf(equalTo(400), equalTo(422)));
  }
}
