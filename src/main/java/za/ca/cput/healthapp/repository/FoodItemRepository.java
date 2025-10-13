package za.ca.cput.healthapp.repository;

import za.ca.cput.healthapp.domain.FoodItem;

import java.util.ArrayList;
import java.util.List;

public class FoodItemRepository implements IFoodItemRepository{
    private static IFoodItemRepository repository = null;
    private final List<FoodItem> list;

    private FoodItemRepository() {
        list = new ArrayList<>();
    }

    public static IFoodItemRepository createRepository() {
        if (repository == null) repository = new FoodItemRepository();
        return repository;
    }

    @Override
    public FoodItem create(FoodItem t) {
        boolean success = list.add(t);
        return success ? t : null;
    }

    @Override
    public FoodItem read(String id) {
        for (FoodItem f : list) {
            if (f.getId().equals(id)) return f;
        }
        return null;
    }

    @Override
    public FoodItem update(FoodItem t) {
        String id = t.getId();
        FoodItem existing = read(id);
        if (existing == null) return null;
        boolean deleted = delete(id);
        if (deleted) {
            boolean added = list.add(t);
            return added ? t : null;
        }
        return null;
    }

    @Override
    public boolean delete(String id) {
        FoodItem toDelete = read(id);
        if (toDelete == null) return false;
        return list.remove(toDelete);
    }

    @Override
    public List<FoodItem> getAll() {
        return list;
    }
}
