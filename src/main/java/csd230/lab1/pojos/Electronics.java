package csd230.lab1.pojos;

public class Electronics extends Product {
    private String brand;
    private Double price;

    public Electronics() {
        super();
    }

    public Electronics(String brand, Double price) {
        this.brand = brand;
        this.price = price;
    }

    // Implement all required methods from Product/Editable/SaleableItem

    @Override
    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    @Override
    public void sellItem() {
        System.out.println("Selling electronics: " + brand + " for $" + price);
    }

    @Override
    public void initialize() {
        System.out.println("Initializing Electronics:");
        System.out.println("Enter brand:");
        this.brand = getInput("Unknown Brand");

        System.out.println("Enter price:");
        this.price = getInput(0.0);
    }

    @Override
    public void edit() {
        System.out.println("Editing Electronics:");
        System.out.println("Edit brand [" + this.brand + "]:");
        this.brand = getInput(this.brand);

        System.out.println("Edit price [" + this.price + "]:");
        this.price = getInput(this.price);
    }

    @Override
    public String toString() {
        return "Electronics{brand='" + brand + "', price=" + price + "}";
    }
}