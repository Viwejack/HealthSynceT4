package za.ca.cput.healthapp.service;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import za.ca.cput.healthapp.domain.User;
import za.ca.cput.healthapp.factory.UserFactory;

import static org.junit.jupiter.api.Assertions.*;

class UserServiceTest {
    private static IUserService service;
    private static User user;

    @BeforeAll
    static void setUp() {
        service = UserService.getServiceRepo();
        user = UserFactory.createUser("u-401", "serviceUser", "svc@example.com", "pwhash", 28, "female", 1.65, 65.0, "light");
    }

    @Test
    void createReadUpdateGetAll() {
        User created = service.create(user);
        assertNotNull(created);

        User read = service.read(user.getId());
        assertNotNull(read);

        User updated = new User.Builder().copy(user).setAge(29).build();
        User result = service.update(updated);
        assertNotNull(result);
        assertEquals(29, result.getAge());

        System.out.println(service.getAll());
    }
}