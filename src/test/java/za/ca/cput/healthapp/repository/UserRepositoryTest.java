package za.ca.cput.healthapp.repository;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import za.ca.cput.healthapp.domain.User;
import za.ca.cput.healthapp.factory.UserFactory;

import static org.junit.jupiter.api.Assertions.*;

class UserRepositoryTest {

    private static IUserRepository repository;
    private static User user;

    @BeforeAll
    static void setup() {
        repository = UserRepository.createRepository();
        user = UserFactory.createUser("u-201", "repoUser", "repo@example.com", "hash", 30, "male", 1.8, 80, "dark");
    }

    @Test
    void createReadUpdateDelete() {
        User created = repository.create(user);
        assertNotNull(created);
        User read = repository.read(user.getId());
        assertNotNull(read);

        User updated = new User.Builder().copy(user).setUsername("repoUserUpdated").build();
        User result = repository.update(updated);
        assertNotNull(result);
        assertEquals("repoUserUpdated", result.getUsername());

        boolean deleted = repository.delete(user.getId());
        assertTrue(deleted);
        assertNull(repository.read(user.getId()));
    }

    @Test
    void getAll() {
        System.out.println(repository.getAll());
    }
}