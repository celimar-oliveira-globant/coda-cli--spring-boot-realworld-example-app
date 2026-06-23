package io.spring.contract.graphql;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;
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

public class GraphQLMutationContractTest extends ContractTestBase {

  private static final String GRAPHQL_ENDPOINT = "/graphql";

  @BeforeEach
  protected void setUp() {
    super.setUp();
    RestAssured.baseURI = baseUrl;
  }

  @Test
  @DisplayName("CreateArticle mutation without authentication should return error")
  void createArticle_withoutAuthentication_shouldReturnError() {
    String createArticleMutation =
        """
            mutation($article: ArticleInput!) {
                createArticle(article: $article) {
                    article {
                        id
                        slug
                        title
                        description
                        body
                        tagList
                        createdAt
                        updatedAt
                    }
                    errors {
                        field
                        message
                    }
                }
            }
            """;

    Map<String, Object> variables =
        Map.of(
            "article",
            Map.of(
                "title", "Test Article",
                "description", "Test Description",
                "body", "Test Body",
                "tagList", new String[] {"test", "article"}));

    Map<String, Object> requestBody =
        Map.of(
            "query", createArticleMutation,
            "variables", variables);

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
  @DisplayName("CreateArticle mutation with invalid input should return validation errors")
  void createArticle_withInvalidInput_shouldReturnValidationErrors() {
    String createArticleMutation =
        """
            mutation($article: ArticleInput!) {
                createArticle(article: $article) {
                    article {
                        id
                        slug
                        title
                    }
                    errors {
                        field
                        message
                    }
                }
            }
            """;

    Map<String, Object> variables =
        Map.of(
            "article",
            Map.of(
                "title", "", // Empty title
                "description", "", // Empty description
                "body", "", // Empty body
                "tagList", new String[] {}));

    Map<String, Object> requestBody =
        Map.of(
            "query", createArticleMutation,
            "variables", variables);

    given()
        .contentType(MediaType.APPLICATION_JSON_VALUE)
        .body(requestBody)
        .when()
        .post(GRAPHQL_ENDPOINT)
        .then()
        .statusCode(200)
        .body(
            anyOf(
                hasPath("errors"), // GraphQL validation errors
                hasPath("data.createArticle.errors") // Application validation errors
                ));
  }

  @Test
  @DisplayName("CreateComment mutation without authentication should return error")
  void createComment_withoutAuthentication_shouldReturnError() {
    String createCommentMutation =
        """
            mutation($slug: String!, $comment: CommentInput!) {
                createComment(slug: $slug, comment: $comment) {
                    comment {
                        id
                        createdAt
                        body
                        author {
                            id
                            username
                        }
                    }
                    errors {
                        field
                        message
                    }
                }
            }
            """;

    Map<String, Object> variables =
        Map.of("slug", "test-article-slug", "comment", Map.of("body", "This is a test comment"));

    Map<String, Object> requestBody =
        Map.of(
            "query", createCommentMutation,
            "variables", variables);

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
  @DisplayName("FavoriteArticle mutation without authentication should return error")
  void favoriteArticle_withoutAuthentication_shouldReturnError() {
    String favoriteMutation =
        """
            mutation($slug: String!) {
                favoriteArticle(slug: $slug) {
                    article {
                        id
                        slug
                        favorited
                        favoritesCount
                        favoritedBy {
                            id
                            username
                        }
                    }
                    errors {
                        field
                        message
                    }
                }
            }
            """;

    Map<String, Object> variables = Map.of("slug", "test-article-slug");

    Map<String, Object> requestBody =
        Map.of(
            "query", favoriteMutation,
            "variables", variables);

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
  @DisplayName("UnfavoriteArticle mutation without authentication should return error")
  void unfavoriteArticle_withoutAuthentication_shouldReturnError() {
    String unfavoriteMutation =
        """
            mutation($slug: String!) {
                unfavoriteArticle(slug: $slug) {
                    article {
                        id
                        slug
                        favorited
                        favoritesCount
                        favoritedBy {
                            id
                            username
                        }
                    }
                    errors {
                        field
                        message
                    }
                }
            }
            """;

    Map<String, Object> variables = Map.of("slug", "test-article-slug");

    Map<String, Object> requestBody =
        Map.of(
            "query", unfavoriteMutation,
            "variables", variables);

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
  @DisplayName("FollowUser mutation without authentication should return error")
  void followUser_withoutAuthentication_shouldReturnError() {
    String followMutation =
        """
            mutation($username: String!) {
                followUser(username: $username) {
                    user {
                        id
                        username
                        following
                        followers {
                            id
                            username
                        }
                    }
                    errors {
                        field
                        message
                    }
                }
            }
            """;

    Map<String, Object> variables = Map.of("username", "testuser");

    Map<String, Object> requestBody =
        Map.of(
            "query", followMutation,
            "variables", variables);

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
  @DisplayName("UnfollowUser mutation without authentication should return error")
  void unfollowUser_withoutAuthentication_shouldReturnError() {
    String unfollowMutation =
        """
            mutation($username: String!) {
                unfollowUser(username: $username) {
                    user {
                        id
                        username
                        following
                        followers {
                            id
                            username
                        }
                    }
                    errors {
                        field
                        message
                    }
                }
            }
            """;

    Map<String, Object> variables = Map.of("username", "testuser");

    Map<String, Object> requestBody =
        Map.of(
            "query", unfollowMutation,
            "variables", variables);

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
  @DisplayName("DeleteArticle mutation without authentication should return error")
  void deleteArticle_withoutAuthentication_shouldReturnError() {
    String deleteMutation =
        """
            mutation($slug: String!) {
                deleteArticle(slug: $slug) {
                    success
                    errors {
                        field
                        message
                    }
                }
            }
            """;

    Map<String, Object> variables = Map.of("slug", "test-article-slug");

    Map<String, Object> requestBody =
        Map.of(
            "query", deleteMutation,
            "variables", variables);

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
  @DisplayName("Invalid mutation structure should return proper error")
  void invalidMutationStructure_shouldReturnError() {
    String invalidMutation =
        """
            mutation {
                nonExistentMutation {
                    id
                }
            }
            """;

    Map<String, Object> requestBody = Map.of("query", invalidMutation);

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
  @DisplayName("Mutation with missing required variables should return validation error")
  void mutation_missingRequiredVariables_shouldReturnValidationError() {
    String createArticleMutation =
        """
            mutation($article: ArticleInput!) {
                createArticle(article: $article) {
                    article {
                        id
                        slug
                        title
                    }
                    errors {
                        field
                        message
                    }
                }
            }
            """;

    // Missing required 'article' variable
    Map<String, Object> requestBody = Map.of("query", createArticleMutation, "variables", Map.of());

    Response response =
        given()
            .contentType(MediaType.APPLICATION_JSON_VALUE)
            .body(requestBody)
            .when()
            .post(GRAPHQL_ENDPOINT)
            .then()
            .extract()
            .response();

    DocumentContext jsonResponse = JsonPath.parse(response.asString());

    assertTrue(
        jsonResponse.read("$.errors") != null, "Should contain errors for missing variables");
  }

  protected org.hamcrest.Matcher<String> hasPath(String path) {
    return super.hasPath(path);
  }
}
