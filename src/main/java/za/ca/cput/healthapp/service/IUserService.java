package za.ca.cput.healthapp.service;

import za.ca.cput.healthapp.domain.User;

public interface IUserService extends IService<User, String>{
    boolean delete(String id);
}
