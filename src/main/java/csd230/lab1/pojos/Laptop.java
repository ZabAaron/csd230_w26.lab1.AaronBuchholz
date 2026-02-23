package csd230.lab1.pojos;

public class Laptop extends Electronics {
    private String chipSet;

    public Laptop() {
        super();
    }

    public Laptop(String brand, Double price, String chipSet) {
        super(brand, price);
        this.chipSet = chipSet;
    }

    public String getChipSet() {
        return chipSet;
    }

    public void setChipSet(String chipSet) {
        this.chipSet = chipSet;
    }

    @Override
    public void sellItem() {
        System.out.println("Selling laptop: " + getBrand() + " with " + chipSet + " for $" + getPrice());
    }

    // No need to override getPrice() - it's inherited from Electronics
}