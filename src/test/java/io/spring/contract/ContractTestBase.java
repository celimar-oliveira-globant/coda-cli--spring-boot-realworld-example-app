package io.spring.contract;

import static com.jayway.jsonpath.JsonPath.read;

import com.jayway.jsonpath.PathNotFoundException;
import io.spring.RealWorldApplication;
import org.hamcrest.Description;
import org.hamcrest.Matcher;
import org.hamcrest.TypeSafeDiagnosingMatcher;
import org.junit.jupiter.api.BeforeEach;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest(
    classes = RealWorldApplication.class,
    webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ActiveProfiles("test")
public abstract class ContractTestBase {

  @LocalServerPort protected int port;

  @Autowired protected TestRestTemplate restTemplate;

  protected String baseUrl;
  protected String apiUrl;

  @BeforeEach
  protected void setUp() {
    this.baseUrl = "http://localhost:" + port;
    this.apiUrl = baseUrl;
  }

  protected String getApiUrl(String path) {
    return apiUrl + (path.startsWith("/") ? path : "/" + path);
  }

  protected String getJsonSchema(String endpoint, String method) {
    return String.format("schemas/%s/%s.json", endpoint, method.toLowerCase());
  }

  protected Matcher<String> hasPath(String path) {
    return new TypeSafeDiagnosingMatcher<>() {
      @Override
      protected boolean matchesSafely(String responseBody, Description mismatchDescription) {
        try {
          read(responseBody, "$." + path);
          return true;
        } catch (PathNotFoundException | IllegalArgumentException exception) {
          mismatchDescription.appendText("missing JSON path '").appendText(path).appendText("'");
          return false;
        }
      }

      @Override
      public void describeTo(Description description) {
        description.appendText("JSON containing path '").appendText(path).appendText("'");
      }
    };
  }
}
