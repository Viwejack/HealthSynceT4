package za.ca.cput.healthapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import za.ca.cput.healthapp.domain.FoodItem;
import za.ca.cput.healthapp.service.FoodItemService;
import za.ca.cput.healthapp.service.IFoodItemService;

import java.util.List;

public class FoodItemController {
    private final IFoodItemService service;

    public FoodItemController() {
        this.service = FoodItemService.getServiceRepo();
    }

    @PostMapping("/create")
    public FoodItem create(@RequestBody FoodItem item) {
        return service.create(item);
    }

    @GetMapping("/read/{id}")
    public FoodItem read(@PathVariable String id) {
        return service.read(id);
    }

    @PutMapping("/update")
    public FoodItem update(@RequestBody FoodItem item) {
        return service.update(item);
    }

//    @DeleteMapping("/delete/{id}")
//    public boolean delete(@PathVariable String id) {
//        return service.delete(id);
//    }

    @GetMapping("/findAll")
    public List<FoodItem> findAll() {
        return service.getAll();
    }
}
