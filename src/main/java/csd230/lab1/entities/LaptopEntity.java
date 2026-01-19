package csd230.lab1.entities;

import jakarta.persistence.*;

@Entity @DiscriminatorValue("LAPTOP")
public class LaptopEntity extends ElectronicsEntity {

    @Column(name = "chip_set")
    private String chipSet;

    @Column(name = "brand")
    private String brand;

    @Column(name = "product_id")
    private String productId;


    public String getChipSet() {
        return chipSet;
    }

    public void setChipSet(String chipSet) {
        this.chipSet = chipSet;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

}