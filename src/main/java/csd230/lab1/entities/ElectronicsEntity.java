package csd230.lab1.entities;

import jakarta.persistence.*;

@Entity
public class ElectronicsEntity extends ProductEntity {

    @Column(name = "brand")
    private String brand;

    // Change from double to Double wrapper
    private Double price;  // Add price field since ProductEntity is abstract

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    @Override
    public void sellItem() {
        // Implementation
        System.out.println("Selling electronics: " + brand);
    }

    @Override
    public Double getPrice() {
        return price;  // Return the wrapper Double
    }

    public void setPrice(Double price) {
        this.price = price;
    }
}