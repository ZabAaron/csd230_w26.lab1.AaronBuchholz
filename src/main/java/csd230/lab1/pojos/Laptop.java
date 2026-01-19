package csd230.lab1.pojos;

/**
 * DTO for {@link csd230.lab1.entities.LaptopEntity}
 */
public class Laptop extends Electronics{

    private String chipSet;

    public Laptop(){

    };

    public Laptop(String brand, String chipSet){
        super(brand);
        this.chipSet = chipSet;
    }

    public String getChipSet() {
        return chipSet;
    }
    public void setChipSet(String chipSet) {
        this.chipSet = chipSet;
    }


    @Override
    public void edit() {

    }

    @Override
    public void sellItem() {

    }

    @Override
    public double getPrice() {
        return 0;
    }
}
