package za.ca.cput.healthapp.factory;

import za.ca.cput.healthapp.domain.FoodItem;
import za.ca.cput.healthapp.domain.ServingSizeType;
import za.ca.cput.healthapp.util.Helper;

public class FoodItemFactory {
    public static FoodItem createFoodItem(String id, String name,
                                          double caloriesPerServing, double carbs,
                                          double protein, double fat, double sugar,
                                          ServingSizeType servingSizeType) {

        if (Helper.isNullOrEmpty(id) || Helper.isNullOrEmpty(name)) return null;

        if (!Helper.isPositiveNumber(caloriesPerServing) ||
                !Helper.isPositiveNumber(carbs) ||
                !Helper.isPositiveNumber(protein) ||
                !Helper.isPositiveNumber(fat) ||
                !Helper.isPositiveNumber(sugar) ||
                servingSizeType == null) {
            return null;
        }

        return new FoodItem.Builder()
                .setId(id)
                .setName(name)
                .setCaloriesPerServing(caloriesPerServing)
                .setCarbs(carbs)
                .setProtein(protein)
                .setFat(fat)
                .setSugar(sugar)
                .setServingSizeType(servingSizeType)
                .build();
    }
}
