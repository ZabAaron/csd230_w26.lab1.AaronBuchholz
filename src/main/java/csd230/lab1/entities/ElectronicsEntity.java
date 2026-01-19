package csd230.lab1.entities;

import jakarta.persistence.*;

@Entity
public class ElectronicsEntity extends ProductEntity{


    @Column(name = "brand")
    private String brand;


    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }


    @Override
    public void sellItem() {

    }

    @Override
    public double getPrice() {
        return 0;
    }
}