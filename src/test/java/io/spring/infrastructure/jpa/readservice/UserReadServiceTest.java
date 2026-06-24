package io.spring.infrastructure.jpa.readservice;

import static org.junit.jupiter.api.Assertions.assertNull;

import io.spring.application.data.UserData;
import io.spring.infrastructure.jpa.repository.JpaUserEntityRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase.Replace;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.TestPropertySource;

@DataJpaTest
@AutoConfigureTestDatabase(replace = Replace.NONE)
@ActiveProfiles("test")
@TestPropertySource(
    properties = {"spring.flyway.enabled=false", "spring.jpa.hibernate.ddl-auto=create-drop"})
public class UserReadServiceTest {

  @Autowired private JpaUserEntityRepository userRepository;

  private UserReadService userReadService;

  @BeforeEach
  public void setUp() {
    userReadService = new UserReadService(userRepository);
  }

  @Test
  public void testFindByIdReturnsNullWhenUserNotFound() {
    UserData result = userReadService.findById("non-existent-id");
    assertNull(result);
  }

  @Test
  public void testFindByUsernameReturnsNullWhenUserNotFound() {
    UserData result = userReadService.findByUsername("non-existent-username");
    assertNull(result);
  }

  @Test
  public void testFindByEmailReturnsNullWhenUserNotFound() {
    UserData result = userReadService.findByEmail("non-existent@email.com");
    assertNull(result);
  }
}
