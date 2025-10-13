package za.ca.cput.healthapp.repository;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import za.ca.cput.healthapp.domain.FoodItem;
import za.ca.cput.healthapp.domain.ServingSizeType;
import za.ca.cput.healthapp.factory.FoodItemFactory;

import static org.junit.jupiter.api.Assertions.*;

class FoodItemRepositoryTest {


    private static IFoodItemRepository repository;
    private static FoodItem item;

    @BeforeAll
    static void setup() {
        repository = FoodItemRepository.createRepository();
        item = FoodItemFactory.createFoodItem("f-300", "Coke", 140.0, 39.0, 0.0, 0.0, 39.0, ServingSizeType.MEDIUM);
    }

    @Test
    void createReadUpdateDelete() {
        FoodItem created = repository.create(item);
        assertNotNull(created);

        FoodItem read = repository.read(item.getId());
        assertNotNull(read);

        FoodItem updated = new FoodItem.Builder().copy(item).setCaloriesPerServing(150.0).build();
        FoodItem result = repository.update(updated);
        assertNotNull(result);
        assertEquals(150.0, result.getCaloriesPerServing());

        assertTrue(repository.delete(item.getId()));
        assertNull(repository.read(item.getId()));
    }

    @Test
    void getAll() {
        System.out.println(repository.getAll());
    }
}