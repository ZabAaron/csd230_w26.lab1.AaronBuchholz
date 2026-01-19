package csd230.lab1.pojos;

import csd230.lab1.entities.ElectronicsEntity;

/**
 * DTO for {@link ElectronicsEntity}
 */
public abstract class Electronics extends Product{

    private String brand;

    public Electronics(){

    }

    public Electronics(String brand){
        this.brand = brand;
    }

    @Override
    public void initialize() {
        System.out.println("Enter Brand:");
        this.brand = getInput("Brand");

    }



    public String getBrand() {
        return brand;

    }
    public void setBrand(String brand) {
        this.brand = brand;

    }


}
