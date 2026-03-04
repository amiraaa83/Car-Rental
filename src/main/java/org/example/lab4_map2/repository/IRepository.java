package org.example.lab4_map2.repository;



import org.example.lab4_map2.domain.Entity;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;

public interface IRepository<T extends Entity> extends Iterable<T>, Serializable {
    //    private final List memory
    void add(T entity);

    void remove(T entity) throws Exception;

    T find(Integer id);

    ArrayList<T> getAll();

    void update(T entity) throws Exception;

    T get(int poz);

    int size();
}
