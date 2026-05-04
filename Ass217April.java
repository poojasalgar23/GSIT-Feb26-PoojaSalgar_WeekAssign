package weeklyassignment;

class Vehicle {
	

    static String company = "AutoWorld Ltd";
    String brand;
    int speed;

    Vehicle(String brand, int speed) {
        this.brand = brand;
        this.speed = speed;
    }

    void run() {
        System.out.println("Vehicle is running");
    }

    static void displayCompany() {
        System.out.println("Company: " + company);
    }
    final void engineType() {
        System.out.println("Engine type: Standard Engine");
    }
}

class Car extends Vehicle {
    String fuelType;

    Car(String brand, int speed, String fuelType) {
        super(brand, speed);
        this.fuelType = fuelType;
    }

    void display() {
        System.out.println("Brand: " + brand);
        System.out.println("Speed: " + speed);
        System.out.println("Fuel Type: " + fuelType);
    }

    @Override
    void run() {
        System.out.println("Car is running smoothly");
    }
}

public class Ass217April {
    public static void main(String[] args) {
        Car car = new Car("Hyundai", 120, "Petrol");
        car.display();
        car.run();

        Vehicle vehicle = new Vehicle("Hyundai", 120);
        vehicle.run();
        Vehicle.displayCompany();
        vehicle.engineType();
    }
}
