package org.example.lab4_map2.util;

import org.example.lab4_map2.domain.Inchiriere;
import org.example.lab4_map2.service.Service;

public class RentManage {
    private static RentManage instance;

    private Service<Inchiriere> service;

    public Service<Inchiriere> getService() {
        return service;
    }

    private void setService(Service<Inchiriere> service) {
        this.service = service;
    }

    private RentManage(Service<Inchiriere> service) {
        setService(service);
    }

    public static void setInstance(Service<Inchiriere> service) {
        RentManage.instance = new RentManage(service);
    }

    public static RentManage getInstance() {
        return instance;
    }
}
