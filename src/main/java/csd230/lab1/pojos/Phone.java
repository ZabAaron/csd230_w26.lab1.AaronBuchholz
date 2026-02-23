package csd230.lab1.pojos;

public class Phone extends Electronics {
    private Double screenSize;  // Use Double wrapper, not double primitive

    public Phone() {
        super();
    }

    public Phone(String brand, Double price, Double screenSize) {
        super(brand, price);
        this.screenSize = screenSize;
    }

    public Double getScreenSize() {
        return screenSize;
    }

    public void setScreenSize(Double screenSize) {
        this.screenSize = screenSize;
    }

    @Override
    public void sellItem() {
        System.out.println("Selling phone: " + getBrand() +
                " with " + screenSize + "\" screen for $" + getPrice());
    }
}