package PACK1;
class Vehicle {
    String vehicleNumber;
    Vehicle(String vehicleNumber) {
        this.vehicleNumber = vehicleNumber;
    }
    void display() {
        System.out.println("Vehicle Number: " + vehicleNumber);
    }
}

class Car extends Vehicle {
    String fuelType;
    Car(String vehicleNumber, String fuelType) {
        super(vehicleNumber);
        this.fuelType = fuelType;
    }
    void display() {
        super.display();
        System.out.println("Fuel Type: " + fuelType);
    }
}

public class Ex2 {
    public static void main(String[] args) {

        Car c = new Car("abc123", "Petrol");

        c.display();
    }
}