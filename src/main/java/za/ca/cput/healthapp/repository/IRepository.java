package za.ca.cput.healthapp.repository;

import java.util.List;

public interface IRepository <Type , ID>{
    Type create(Type t);
    Type read(ID id);
    Type update(Type t);
    boolean delete(ID id);
    List<Type> getAll();
}
