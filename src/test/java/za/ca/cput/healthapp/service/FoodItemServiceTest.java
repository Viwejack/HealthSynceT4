package za.ca.cput.healthapp.service;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import za.ca.cput.healthapp.domain.FoodItem;
import za.ca.cput.healthapp.domain.ServingSizeType;
import za.ca.cput.healthapp.domain.User;
import za.ca.cput.healthapp.factory.FoodItemFactory;
import za.ca.cput.healthapp.factory.UserFactory;

import static org.junit.jupiter.api.Assertions.*;

class FoodItemServiceTest {

    private static IFoodItemService service;
    private static FoodItem item;

    @BeforeAll
    static void setUp() {
        service = FoodItemService.getServiceRepo();
        item = FoodItemFactory.createFoodItem("f-401", "Banana", 89.0, 23.0, 1.1, 0.3, 12.0, ServingSizeType.MEDIUM);
    }

    @Test
    void createReadUpdateGetAll() {
        FoodItem created = service.create(item);
        assertNotNull(created);

        FoodItem read = service.read(item.getId());
        assertNotNull(read);

        FoodItem updated = new FoodItem.Builder().copy(item).setSugar(11.0).build();
        FoodItem result = service.update(updated);
        assertNotNull(result);
        assertEquals(11.0, result.getSugar());

        System.out.println(service.getAll());
    }
}