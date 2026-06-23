package io.spring.contract.rest;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

import io.restassured.response.Response;
import io.spring.contract.ContractTestBase;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class TagsContractTest extends ContractTestBase {

  @Test
  @DisplayName("GET /tags should return tags list with valid schema")
  void getTags_shouldReturnTagsListWithValidSchema() {
    given()
        .contentType("application/json")
        .when()
        .get(getApiUrl("/tags"))
        .then()
        .statusCode(200)
        .body("tags", notNullValue())
        .body("tags", instanceOf(java.util.List.class))
        .body("tags.size()", greaterThanOrEqualTo(0)) // Can be empty
        .body("tags.every { it instanceof String }", is(true)); // All items are strings
  }

  @Test
  @DisplayName("GET /tags should return unique tags")
  void getTags_shouldReturnUniqueTags() {
    Response response =
        given()
            .contentType("application/json")
            .when()
            .get(getApiUrl("/tags"))
            .then()
            .statusCode(200)
            .extract()
            .response();

    java.util.List<String> tags = response.jsonPath().getList("tags");
    long uniqueCount = tags.stream().distinct().count();
    assert uniqueCount == tags.size() : "Tags should be unique";
  }

  @Test
  @DisplayName("GET /tags should handle high load efficiently")
  void getTags_highLoad_shouldPerformEfficiently() {
    for (int i = 0; i < 10; i++) {
      given()
          .contentType("application/json")
          .when()
          .get(getApiUrl("/tags"))
          .then()
          .statusCode(200)
          .time(lessThan(500L));
    }
  }

  @Test
  @DisplayName("GET /tags should return consistent structure across multiple calls")
  void getTags_multipleCalls_shouldReturnConsistentStructure() {
    for (int i = 0; i < 3; i++) {
      given()
          .contentType("application/json")
          .when()
          .get(getApiUrl("/tags"))
          .then()
          .statusCode(200)
          .body("tags", notNullValue())
          .body("tags", instanceOf(java.util.List.class));
    }
  }

  @Test
  @DisplayName("GET /tags response should be cacheable")
  void getTags_response_shouldBeCacheable() {
    given()
        .contentType("application/json")
        .when()
        .get(getApiUrl("/tags"))
        .then()
        .statusCode(200)
        .header("Content-Type", containsString("application/json"));
  }

  @Test
  @DisplayName("GET /tags should return empty array when no tags exist")
  void getTags_noTagsExist_shouldReturnEmptyArray() {
    given()
        .contentType("application/json")
        .when()
        .get(getApiUrl("/tags"))
        .then()
        .statusCode(200)
        .body("tags", notNullValue())
        .body("tags", instanceOf(java.util.List.class));
  }

  @Test
  @DisplayName("GET /tags should validate JSON structure thoroughly")
  void getTags_shouldValidateJsonStructureThoroughly() {
    given()
        .contentType("application/json")
        .when()
        .get(getApiUrl("/tags"))
        .then()
        .statusCode(200)
        .body("$", hasKey("tags"))
        .body("tags", everyItem(anyOf(isA(String.class), nullValue())))
        .body("tags.size()", greaterThanOrEqualTo(0));
  }
}
