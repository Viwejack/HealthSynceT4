package za.ca.cput.healthapp.service;

import za.ca.cput.healthapp.domain.FoodItem;

public interface IFoodItemService extends IService<FoodItem, String>{
    boolean delete(String id);
}
