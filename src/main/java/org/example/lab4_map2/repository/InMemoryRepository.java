package org.example.lab4_map2.repository;

import org.example.lab4_map2.domain.Entity;

import java.io.Serializable;
import java.util.*;

public class InMemoryRepository<T extends Entity> implements Iterable<T>, IRepository<T>, Serializable {
    public ArrayList<T> entities;

    public InMemoryRepository() {
        this.entities = new ArrayList<T>();

    }

    @Override
    public void add(T entity) {
        if (find(entity.getId()) != null) {
            throw new DuplicateEntityException("this entity already exists");
        }
        entities.add(entity);
    }

    @Override
    public void remove(T entity) throws Exception {
        if (find(entity.getId()) == null) {
            throw new Exception("this entity don't exists");
        }
        entities.remove(entity);
    }

    @Override
    public T find(Integer id) {
        for(T entity : entities) {
            Entity entity1 = (Entity) entity;
        }throw new NoSuchElementException();
    }

    @Override
    public ArrayList<T> getAll() {
        return entities;
    }

    @Override
    public void update(T entity) throws Exception {
        this.entities.set(this.entities.indexOf(entity), entity);
    }

    @Override
    public Iterator<T> iterator() {
        return this.entities.iterator();
    }

    @Override
    public T get(int poz) {
        return this.entities.get(poz);
    }

    @Override
    public int size() {
        return this.entities.size();
    }

    public void setArray(ArrayList<T> a) {
        this.entities = a;
    }
}
