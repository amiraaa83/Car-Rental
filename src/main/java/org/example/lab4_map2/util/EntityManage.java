package org.example.lab4_map2.util;


import org.example.lab4_map2.domain.Entity;
import org.example.lab4_map2.domain.Masina;
import org.example.lab4_map2.service.Service;

public class EntityManage<T extends Entity> {
    private static EntityManage instance;

    private Service<T> service;


    public Service<T> getService() {
        return service;
    }

    private void setService(Service<T> service) {
        this.service = service;
    }

    private EntityManage(Service<T> service) {
        setService(service);
    }

    public static void setInstance(Service<Masina> service) {
        EntityManage.instance = new EntityManage(service);
    }

    public static EntityManage getInstance() {
        return instance;
    }

}
