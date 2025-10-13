package za.ca.cput.healthapp.repository;

import za.ca.cput.healthapp.domain.User;

import java.util.ArrayList;
import java.util.List;

public class UserRepository implements IUserRepository{
    private static IUserRepository repository = null;
    private final List<User> userList;

    private UserRepository() {
        userList = new ArrayList<>();
    }

    public static IUserRepository createRepository() {
        if (repository == null) repository = new UserRepository();
        return repository;
    }

    @Override
    public User create(User t) {
        boolean success = userList.add(t);
        return success ? t : null;
    }

    @Override
    public User read(String id) {
        for (User u : userList) {
            if (u.getId().equals(id)) return u;
        }
        return null;
    }

    @Override
    public User update(User t) {
        String id = t.getId();
        User existing = read(id);
        if (existing == null) return null;
        boolean deleted = delete(id);
        if (deleted) {
            boolean added = userList.add(t);
            return added ? t : null;
        }
        return null;
    }

    @Override
    public boolean delete(String id) {
        User toDelete = read(id);
        if (toDelete == null) return false;
        return userList.remove(toDelete);
    }

    @Override
    public List<User> getAll() {
        return userList;
    }
}
