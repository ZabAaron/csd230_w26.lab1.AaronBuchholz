package csd230.lab1.entities;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("PHONE")
public class PhoneEntity extends ElectronicsEntity {

    @Column(name = "screen_size")
    private Double screenSize;  // Changed from double to Double

    public Double getScreenSize() {
        return screenSize;
    }

    public void setScreenSize(Double screenSize) {
        this.screenSize = screenSize;
    }

    @Override
    public String toString() {
        return "PhoneEntity{id=" + getId() +
                ", brand='" + getBrand() +
                "', screenSize=" + screenSize +
                ", price=" + getPrice() + "}";
    }
}