package za.ca.cput.healthapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import za.ca.cput.healthapp.domain.User;
import za.ca.cput.healthapp.service.IUserService;
import za.ca.cput.healthapp.service.UserService;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {
    private final IUserService service;
//
//    @Autowired
    public UserController() {
        this.service = UserService.getServiceRepo();
    }

    @PostMapping("/create")
    public User create(@RequestBody User user) {
        return service.create(user);
    }

    @GetMapping("/read/{id}")
    public User read(@PathVariable String id) {
        return service.read(id);
    }

    @PutMapping("/update")
    public User update(@RequestBody User user) {
        return service.update(user);
    }

//    @DeleteMapping("/delete/{id}")
//    public boolean delete(@PathVariable String id) {
//        return service.delete(id);
//    }

    @GetMapping("/findAll")
    public List<User> findAll() { return service.getAll(); }
}
