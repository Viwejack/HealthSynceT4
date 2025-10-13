package za.ca.cput.healthapp.service;

import za.ca.cput.healthapp.domain.User;
import za.ca.cput.healthapp.repository.IRepository;
import za.ca.cput.healthapp.repository.IUserRepository;
import za.ca.cput.healthapp.repository.UserRepository;

import java.util.List;

public class UserService implements IUserService{
    private static IUserService serviceInstance ;
    private IUserRepository repository;

    private UserService() {
        this.repository = UserRepository.createRepository();
    }

    public static IUserService getServiceRepo() {
        if (serviceInstance == null) {
            serviceInstance = new UserService();
        }return serviceInstance;
    }

    @Override
    public User create(User t) { return repository.create(t); }

    @Override
    public User read(String id) { return repository.read(id); }

    @Override
    public User update(User t) { return repository.update(t); }
//
//    @Override
//    public boolean delete(String id) { return repository.delete(id); }

    @Override
    public List<User> getAll() { return repository.getAll(); }
}
