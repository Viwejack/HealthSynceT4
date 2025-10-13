package za.ca.cput.healthapp.factory;

import org.junit.jupiter.api.Test;
import za.ca.cput.healthapp.domain.FoodItem;
import za.ca.cput.healthapp.domain.ServingSizeType;

import static org.junit.jupiter.api.Assertions.*;

class FoodItemFactoryTest {

    @Test
    void createFoodItemSuccess() {
        FoodItem item = FoodItemFactory.createFoodItem(
                "f-001",
                "Apple",
                52.0,
                14.0,
                0.3,
                0.2,
                10.0,
                ServingSizeType.SMALL
        );
        assertNotNull(item);
        assertEquals("f-001", item.getId());
        System.out.println(item);
    }

    @Test
    void createFoodItemInvalid() {
        FoodItem item = FoodItemFactory.createFoodItem(
                "f-002",
                "",
                -10,
                0,
                0,
                0,
                0,
                ServingSizeType.MEDIUM
        );
        assertNull(item);
    }
}