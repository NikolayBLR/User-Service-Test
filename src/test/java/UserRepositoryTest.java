
import org.example.entity.User;
import org.example.repository.UserRepository;
import org.example.utilita_hibernate.HibernateUtilita;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;


@Testcontainers
public class UserRepositoryTest {

    @Container
    static PostgreSQLContainer<?> db =
            new PostgreSQLContainer<>("postgres:16")
                    .withDatabaseName("testdb")
                    .withUsername("test")
                    .withPassword("test");

    private static UserRepository userRepository;

    @BeforeAll
    static void beforeAll() {

        System.setProperty("DB_URL", db.getJdbcUrl());
        System.setProperty("DB_USER", db.getUsername());
        System.setProperty("DB_PASS", db.getPassword());

        HibernateUtilita.rebuild();

        userRepository = new UserRepository();
    }

    @AfterAll
    static void afterAll() {
        HibernateUtilita.shutdown();
    }

    @Test
    public void givenUser_WhenSave_ThenGetUser() {

        User user = new User("Nikolay", "email", 25);
        userRepository.saveUser(user);

        User get = userRepository.getUser(user.getId());

        assertNotNull(get);
        assertEquals("Nikolay", get.getName());
        assertEquals("email", get.getEmail());
        assertEquals(25, get.getAge());
    }

    @Test
    public void givenUpdateUser_whenSave_thenUpdateUser() {
        User updateuser = new User("Petr", "email", 22);
        User user = new User("Nikolay", "email", 25);
        userRepository.saveUser(user);

        userRepository.updateUser(user.getId(), updateuser);

        User get = userRepository.getUser(user.getId());

        assertNotNull(get);
        assertEquals("Petr", get.getName());
        assertEquals("email", get.getEmail());
        assertEquals(22, get.getAge());

    }

    @Test
    public void givenUser_whenDelete_thenUser() {

        User user = new User("Nikolay", "email", 25);
        userRepository.saveUser(user);
        userRepository.deleteUser(user.getId());
        User get = userRepository.getUser(user.getId());
        assertNull(get);

    }
}