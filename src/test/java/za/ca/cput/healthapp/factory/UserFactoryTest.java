package za.ca.cput.healthapp.factory;

import org.junit.jupiter.api.Test;
import za.ca.cput.healthapp.domain.User;

import static org.junit.jupiter.api.Assertions.*;

class UserFactoryTest {

    @Test
    void createUserSuccess() {
        User user = UserFactory.createUser(
                "u-100",
                "viwejack",
                "viwe@example.com",
                "hashedPassword123",
                21,
                "male",
                1.78,
                75.0,
                "dark"
        );
        assertNotNull(user);
        assertEquals("u-100", user.getId());
        System.out.println(user);
    }

    @Test
    void createUserInvalidEmail() {
        User user = UserFactory.createUser(
                "u-101",
                "test",
                "invalid-email",
                "hash",
                25,
                "female",
                1.65,
                60.0,
                "light"
        );
        assertNull(user);
    }
}