package csd230.lab1.entities;

import jakarta.persistence.*;

@Entity
@DiscriminatorValue("LAPTOP")
public class LaptopEntity extends ElectronicsEntity {

    @Column(name = "chip_set")
    private String chipSet;

    public String getChipSet() {
        return chipSet;
    }

    public void setChipSet(String chipSet) {
        this.chipSet = chipSet;
    }

    @Override
    public String toString() {
        return "LaptopEntity{id=" + getId() +
                ", brand='" + getBrand() +
                "', chipSet='" + chipSet +
                "', price=" + getPrice() + "}";
    }
}