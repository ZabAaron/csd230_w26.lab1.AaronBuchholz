package csd230.lab1.pojos;

/**
 * DTO for {@link csd230.lab1.entities.PhoneEntity}
 */
public class Phone extends Electronics{
    private double screenSize;

    public Phone(){

    }

    public Phone(double screenSize, String brand){
        super(brand);
        this.screenSize = screenSize;
    }

    public double getScreenSize(){
        return screenSize;

    }
    public void setScreenSize(double screenSize){
        this.screenSize = screenSize;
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
