import java.util.*;

public class est2vehicle {
    public String brand;
    protected int speed;

    public est2vehicle(String brand, int speed) {
        this.brand = brand;
        this.speed = speed;
    }

    public void displayinfo() {
        System.out.println("Brand: " + brand);
        System.out.println("Speed: " + speed + " km/h");    
    }
    public void displayinfo(String brand, int speed) {
        System.out.println("Brand: " + brand);
        System.out.println("Speed: " + speed + " km/h");    
    }

    public static void main(String[] args) {
        car c = new car("BMW", 200);
        bike b = new bike("Yamaha", 150);

        c.displayinfo();
        b.displayinfo();
    }
}
class car extends est2vehicle {

    public car(String brand, int speed) {
        super(brand, speed);
    }

    @Override
    public void displayinfo() {
        super.displayinfo();
        System.out.println("info of vehicle is: " + brand + " and speed is: " + speed);
    }
}
class bike extends est2vehicle {

    public bike(String brand, int speed) {
        super(brand, speed);
    }

    @Override
    public void displayinfo() {
        super.displayinfo();
        System.out.println("info of vehicle is: " + brand + " and speed is: " + speed);
    }

    public static void main(String[] args) {
        car c = new car("BMW", 200);
        bike b = new bike("Yamaha", 150);

        c.displayinfo();
        b.displayinfo();
    }
}
