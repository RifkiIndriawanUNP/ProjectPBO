// src/dao/InterfaceDAO.java
package dao;

import java.util.List;

public interface InterfaceDAO<T> {
    void insert(T obj) throws Exception;
    void update(T obj) throws Exception;
    void delete(int id) throws Exception;
    T findById(int id) throws Exception;
    List<T> findAll() throws Exception;
}