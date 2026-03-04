package org.example.lab4_map2.service;

import org.example.lab4_map2.domain.Entity;
import org.example.lab4_map2.repository.IRepository;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Service<T extends Entity> {
    private final IRepository<T> repository;

    public Service(IRepository<T> repository) {
        this.repository = repository;
    }

    public void add(T entity) throws Exception {
        repository.add(entity);
    }

    public List<T> returnAll() {
        ArrayList<T> arrayList = new ArrayList<>();

        repository.getAll().forEach(n -> arrayList.add(n));
        return arrayList;
    }

    public void update(T entity) throws Exception {
        repository.update(entity);
    }

    public void delete(T entity) throws Exception {
        repository.remove(entity);
    }

    public int getId() {
        List<T> all = returnAll();
        if (all.isEmpty()) {
            return 1;
        }
        return all.stream().sorted(Comparator.comparing(Entity::getId).reversed()).toList().get(0).getId() + 1;
    }

}