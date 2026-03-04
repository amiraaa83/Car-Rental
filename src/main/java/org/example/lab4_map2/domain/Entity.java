package org.example.lab4_map2.domain;

import java.io.Serializable;

public class Entity implements Serializable {
    private Integer id;

    public Entity() {
    }

    public Entity(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getForDB() {
        return this.id.toString();
    }
}
