package org.example.lab4_map2.domain;

public class Masina extends Entity {
    private String marca;
    private String model;

    public Masina() {
    }

    public Masina(int id, String marca, String model) {
        super(id);
        this.marca = marca;
        this.model = model;
    }

    public Masina(String[] data) {
        super(Integer.parseInt(data[0]));
        this.marca = data[1];
        this.model = data[2];
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    @Override
    public String toString() {
        return "Masina{" + "id=" + getId() + ", marca=" + marca + ", model=" + model + '}';
    }

    @Override
    public String getForDB() {
        return super.getForDB() + "/" + this.marca + "/" + this.model;
    }

    // public String getForDB(){
    // return this.getId() + ";" + this.getMarca() + ";" + this.getModel() + "\n";
    // }

}
