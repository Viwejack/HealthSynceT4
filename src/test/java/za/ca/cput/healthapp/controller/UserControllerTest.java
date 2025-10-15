package za.ca.cput.healthapp.controller;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import za.ca.cput.healthapp.domain.User;
import za.ca.cput.healthapp.factory.UserFactory;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class UserControllerTest {

    @Autowired
    private TestRestTemplate restTemplate;

    private static final String BASE_URL = "/healthapp/user";
    private static User user;

    @BeforeAll
    static void setup() {
        user = UserFactory.createUser(
                "u-900",
                "TestUser",
                "testuser@example.com",
                "pwHash",
                22,
                "male",
                1.75,
                70.0,
                "dark"
        );
    }

    @Test
    @Order(1)
    void a_create() {
        String url = BASE_URL + "/create";
        ResponseEntity<User> postResponse = this.restTemplate.postForEntity(url, user, User.class);
        assertNotNull(postResponse);
        User userSaved = postResponse.getBody();
        assertEquals(HttpStatus.OK, postResponse.getStatusCode());
        assertNotNull(userSaved);
        assertEquals(user.getId(), userSaved.getId());
    }

    @Test
    @Order(2)
    void b_read() {
        ResponseEntity<User> response = restTemplate.getForEntity(BASE_URL + "/read/" + user.getId(), User.class);
        assertEquals(200, response.getStatusCodeValue());
        assertNotNull(response.getBody());
        assertEquals(user.getId(), response.getBody().getId());
    }

    @Test
    @Order(3)
    void c_update() {
        User updated = new User.Builder().copy(user).setUsername("UpdatedName").build();
        String url = BASE_URL + "/update";
        HttpEntity<User> request = new HttpEntity<>(updated);
        ResponseEntity<User> putResponse = restTemplate.exchange(url, HttpMethod.PUT, request, User.class);
        // PUT returns 200 or 204; since our controller returns object, GET to read and check:
        ResponseEntity<User> response = restTemplate.getForEntity(BASE_URL + "/read/" + updated.getId(), User.class);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("UpdatedName", response.getBody().getUsername());
    }

    @Test
    @Order(4)
    void e_delete() {
        String url = BASE_URL + "/delete/" + user.getId();
        restTemplate.delete(url);
        ResponseEntity<User> response = restTemplate.getForEntity(BASE_URL + "/read/" + user.getId(), User.class);
        assertNull(response.getBody());
    }

    @Test
    @Order(5)
    void d_findAll() {
        String url = BASE_URL + "/findAll";
        ResponseEntity<User[]> response = this.restTemplate.getForEntity(url, User[].class);
        assertNotNull(response.getBody());
    }
}