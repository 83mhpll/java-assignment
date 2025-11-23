class Vehicle {

    String brand;
    
    public void start() {
        System.out.println(brand + " is starting...");
    }
}


class Car extends Vehicle {
    public void drive() {
        System.out.println(brand + " is driving on the road");
    }
}

public class MyInfo {
    public static void main(String[] args) {

        Car myCar = new Car();
        
        myCar.brand = "Mercedes-Benz";
        
        myCar.start();
        
        myCar.drive();
    }
}
