package io.spring.contract.graphql;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.notNullValue;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.jayway.jsonpath.DocumentContext;
import com.jayway.jsonpath.JsonPath;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.spring.contract.ContractTestBase;
import java.util.Map;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;

public class GraphQLContractTest extends ContractTestBase {

  private static final String GRAPHQL_ENDPOINT = "/graphql";

  @BeforeEach
  protected void setUp() {
    super.setUp();
    RestAssured.baseURI = baseUrl;
  }

  @Test
  @DisplayName("GraphQL schema should be accessible and valid")
  void graphqlSchema_shouldBeAccessible() {
    String introspectionQuery =
        """
            query IntrospectionQuery {
                __schema {
                    types {
                        name
                        kind
                        description
                    }
                }
            }
            """;

    Map<String, Object> requestBody = Map.of("query", introspectionQuery);

    given()
        .contentType(MediaType.APPLICATION_JSON_VALUE)
        .body(requestBody)
        .when()
        .post(GRAPHQL_ENDPOINT)
        .then()
        .statusCode(200)
        .body("data.__schema", notNullValue())
        .body("data.__schema.types", notNullValue());
  }

  @Test
  @DisplayName("Articles query should return valid structure")
  void articlesQuery_shouldReturnValidStructure() {
    String articlesQuery =
        """
            query {
                articles(first: 10) {
                    edges {
                        node {
                            id
                            slug
                            title
                            description
                            body
                            tagList
                            createdAt
                            updatedAt
                            favorited
                            favoritesCount
                            author {
                                id
                                username
                                bio
                                image
                            }
                        }
                        cursor
                    }
                    pageInfo {
                        startCursor
                        endCursor
                        hasNextPage
                        hasPreviousPage
                    }
                }
            }
            """;

    Map<String, Object> requestBody = Map.of("query", articlesQuery);

    Response response =
        given()
            .contentType(MediaType.APPLICATION_JSON_VALUE)
            .body(requestBody)
            .when()
            .post(GRAPHQL_ENDPOINT)
            .then()
            .statusCode(200)
            .body("errors", org.hamcrest.Matchers.nullValue())
            .body("data.articles", notNullValue())
            .body("data.articles.edges", notNullValue())
            .body("data.articles.pageInfo", notNullValue())
            .extract()
            .response();

    DocumentContext jsonResponse = JsonPath.parse(response.asString());
    Integer edgesCount = jsonResponse.read("$.data.articles.edges.length()", Integer.class);

    if (edgesCount != null && edgesCount > 0) {
      assertTrue(
          jsonResponse.read("$.data.articles.edges[0].node") != null,
          "First edge node should exist");
      assertTrue(
          jsonResponse.read("$.data.articles.edges[0].cursor") != null,
          "First edge cursor should exist");
      assertTrue(
          jsonResponse.read("$.data.articles.edges[0].node.id") != null, "Article id should exist");
      assertTrue(
          jsonResponse.read("$.data.articles.edges[0].node.slug") != null,
          "Article slug should exist");
      assertTrue(
          jsonResponse.read("$.data.articles.edges[0].node.title") != null,
          "Article title should exist");
      assertTrue(
          jsonResponse.read("$.data.articles.edges[0].node.description") != null,
          "Article description should exist");
      assertTrue(
          jsonResponse.read("$.data.articles.edges[0].node.body") != null,
          "Article body should exist");
      assertTrue(
          jsonResponse.read("$.data.articles.edges[0].node.tagList") != null,
          "Article tagList should exist");
      assertTrue(
          jsonResponse.read("$.data.articles.edges[0].node.createdAt") != null,
          "Article createdAt should exist");
      assertTrue(
          jsonResponse.read("$.data.articles.edges[0].node.updatedAt") != null,
          "Article updatedAt should exist");
      assertTrue(
          jsonResponse.read("$.data.articles.edges[0].node.favorited") != null,
          "Article favorited should exist");
      assertTrue(
          jsonResponse.read("$.data.articles.edges[0].node.favoritesCount") != null,
          "Article favoritesCount should exist");
      assertTrue(
          jsonResponse.read("$.data.articles.edges[0].node.author") != null,
          "Article author should exist");
      assertTrue(
          jsonResponse.read("$.data.articles.edges[0].node.author.username") != null,
          "Article author username should exist");
    }
  }

  @Test
  @DisplayName("Articles query with pagination should work correctly")
  void articlesQuery_withPagination_shouldReturnPaginatedResults() {
    String paginatedQuery =
        """
            query($first: Int!, $after: String) {
                articles(first: $first, after: $after) {
                    edges {
                        node {
                            id
                            title
                        }
                        cursor
                    }
                    pageInfo {
                        startCursor
                        endCursor
                        hasNextPage
                        hasPreviousPage
                    }
                }
            }
            """;

    Map<String, Object> variables = Map.of("first", 5);
    Map<String, Object> requestBody =
        Map.of(
            "query", paginatedQuery,
            "variables", variables);

    given()
        .contentType(MediaType.APPLICATION_JSON_VALUE)
        .body(requestBody)
        .when()
        .post(GRAPHQL_ENDPOINT)
        .then()
        .statusCode(200)
        .body("data.articles", notNullValue())
        .body("data.articles.edges.size()", org.hamcrest.Matchers.lessThanOrEqualTo(5))
        .body("data.articles.pageInfo.hasNextPage", notNullValue())
        .body("data.articles.pageInfo.hasPreviousPage", notNullValue());
  }

  @Test
  @DisplayName("Tags query should return tag list")
  void tagsQuery_shouldReturnTagsList() {
    String tagsQuery =
        """
            query {
                tags
            }
            """;

    Map<String, Object> requestBody = Map.of("query", tagsQuery);

    given()
        .contentType(MediaType.APPLICATION_JSON_VALUE)
        .body(requestBody)
        .when()
        .post(GRAPHQL_ENDPOINT)
        .then()
        .statusCode(200)
        .body("data.tags", notNullValue());
  }

  @Test
  @DisplayName("Me query should require authentication")
  void meQuery_withoutAuthentication_shouldReturnError() {
    String meQuery =
        """
            query {
                me {
                    id
                    username
                    email
                    bio
                    image
                }
            }
            """;

    Map<String, Object> requestBody = Map.of("query", meQuery);

    given()
        .contentType(MediaType.APPLICATION_JSON_VALUE)
        .body(requestBody)
        .when()
        .post(GRAPHQL_ENDPOINT)
        .then()
        .statusCode(200)
        .body("errors", notNullValue())
        .body("errors[0].message", notNullValue());
  }

  @Test
  @DisplayName("Invalid GraphQL query should return proper error structure")
  void invalidQuery_shouldReturnValidationError() {
    String invalidQuery =
        """
            query {
                nonExistentField {
                    id
                }
            }
            """;

    Map<String, Object> requestBody = Map.of("query", invalidQuery);

    given()
        .contentType(MediaType.APPLICATION_JSON_VALUE)
        .body(requestBody)
        .when()
        .post(GRAPHQL_ENDPOINT)
        .then()
        .statusCode(200)
        .body("errors", notNullValue())
        .body("errors[0].message", notNullValue());
  }

  @Test
  @DisplayName("Malformed GraphQL query should return client error")
  void malformedQuery_shouldReturnBadRequest() {
    String malformedQuery = "query { invalid syntax }";

    Map<String, Object> requestBody = Map.of("query", malformedQuery);

    given()
        .contentType(MediaType.APPLICATION_JSON_VALUE)
        .body(requestBody)
        .when()
        .post(GRAPHQL_ENDPOINT)
        .then()
        .statusCode(200)
        .body("errors", notNullValue())
        .body("errors[0].message", notNullValue());
  }
}
