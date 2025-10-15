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
import za.ca.cput.healthapp.domain.FoodItem;
import za.ca.cput.healthapp.domain.ServingSizeType;
import za.ca.cput.healthapp.factory.FoodItemFactory;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class FoodItemControllerTest {

    @Autowired
    private TestRestTemplate restTemplate;

    private static final String BASE_URL = "/healthapp/fooditem";
    private static FoodItem item;

    @BeforeAll
    static void setup() {
        item = FoodItemFactory.createFoodItem("f-900", "Orange", 47.0, 12.0, 0.9, 0.1, 9.0, ServingSizeType.SMALL);
    }

    @Test
    @Order(1)
    void a_create() {
        String url = BASE_URL + "/create";
        ResponseEntity<FoodItem> postResponse = this.restTemplate.postForEntity(url, item, FoodItem.class);
        assertNotNull(postResponse);
        FoodItem saved = postResponse.getBody();
        assertEquals(HttpStatus.OK, postResponse.getStatusCode());
        assertNotNull(saved);
        assertEquals(item.getId(), saved.getId());
    }

    @Test
    @Order(2)
    void b_read() {
        ResponseEntity<FoodItem> response = restTemplate.getForEntity(BASE_URL + "/read/" + item.getId(), FoodItem.class);
        assertEquals(200, response.getStatusCodeValue());
        assertNotNull(response.getBody());
        assertEquals(item.getId(), response.getBody().getId());
    }

    @Test
    @Order(3)
    void c_update() {
        FoodItem updated = new FoodItem.Builder().copy(item).setCaloriesPerServing(50.0).build();
        String url = BASE_URL + "/update";
        HttpEntity<FoodItem> request = new HttpEntity<>(updated);
        restTemplate.exchange(url, HttpMethod.PUT, request, FoodItem.class);

        ResponseEntity<FoodItem> response = restTemplate.getForEntity(BASE_URL + "/read/" + updated.getId(), FoodItem.class);
        assertNotNull(response.getBody());
        assertEquals(50.0, response.getBody().getCaloriesPerServing());
    }

    @Test
    @Order(4)
    void e_delete() {
        String url = BASE_URL + "/delete/" + item.getId();
        restTemplate.delete(url);
        ResponseEntity<FoodItem> response = restTemplate.getForEntity(BASE_URL + "/read/" + item.getId(), FoodItem.class);
        assertNull(response.getBody());
    }

    @Test
    @Order(5)
    void d_findAll() {
        String url = BASE_URL + "/findAll";
        ResponseEntity<FoodItem[]> response = this.restTemplate.getForEntity(url, FoodItem[].class);
        assertNotNull(response.getBody());
    }
}