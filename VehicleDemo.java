class Vehicle {
    void start() {
        System.out.println("Vehicle is starting...");
    }
}

class Car extends Vehicle {
    void drive() { System.out.println("Car has 4 wheels."); }
}

class Bike extends Vehicle {
    void ride() { System.out.println("Bike has 2 wheels."); }
}

class Truck extends Vehicle {
    void haul() { System.out.println("Truck carries heavy cargo."); }
}

public class VehicleDemo {
    public static void main(String[] args) {
        Car car = new Car();
        car.start();
        car.drive();

        Bike bike = new Bike();
        bike.start();
        bike.ride();

        Truck truck = new Truck();
        truck.start();
        truck.haul();
    }
}
