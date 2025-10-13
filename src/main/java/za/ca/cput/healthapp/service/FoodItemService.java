package za.ca.cput.healthapp.service;

import za.ca.cput.healthapp.domain.FoodItem;
import za.ca.cput.healthapp.repository.FoodItemRepository;
import za.ca.cput.healthapp.repository.IFoodItemRepository;
import za.ca.cput.healthapp.repository.IRepository;

import java.util.List;

public class FoodItemService implements IService<FoodItem, String>{
    private static IFoodItemService serviceInstance = null;
    private final IFoodItemRepository repository;

    private FoodItemService() {
        this.repository = FoodItemRepository.createRepository();
    }

    public static IFoodItemService getServiceRepo() {
        if (serviceInstance == null) serviceInstance = new FoodItemService();
        return serviceInstance;
    }

    @Override
    public FoodItem create(FoodItem t) { return repository.create(t); }

    @Override
    public FoodItem read(String id) { return repository.read(id); }

    @Override
    public FoodItem update(FoodItem t) { return repository.update(t); }

    @Override
    public boolean delete(String id) { return repository.delete(id); }

    @Override
    public List<FoodItem> getAll() { return repository.getAll(); }
}
