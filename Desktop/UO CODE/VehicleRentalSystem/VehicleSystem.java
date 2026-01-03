import java.util.*;

// ===== INTERFACES =====
interface Vehicle {
    String getMake();
    String getModel();
    int getYear();
}

interface CarVehicle {
    void setNumberOfDoors(int doors);
    int getNumberOfDoors();
    void setFuelType(String fuelType);
    String getFuelType();
}

interface MotorVehicle {
    void setNumberOfWheels(int wheels);
    int getNumberOfWheels();
    void setMotorcycleType(String type);
    String getMotorcycleType();
}

interface TruckVehicle {
    void setCargoCapacity(double capacity);
    double getCargoCapacity();
    void setTransmissionType(String type);
    String getTransmissionType();
}

// ===== CLASSES =====
class Car implements Vehicle, CarVehicle {
    private String make, model, fuelType;
    private int year, numberOfDoors;

    public Car(String make, String model, int year) {
        this.make = make;
        this.model = model;
        this.year = year;
    }

    public String getMake() { return make; }
    public String getModel() { return model; }
    public int getYear() { return year; }
    public void setNumberOfDoors(int doors) { this.numberOfDoors = doors; }
    public int getNumberOfDoors() { return numberOfDoors; }
    public void setFuelType(String fuelType) { this.fuelType = fuelType; }
    public String getFuelType() { return fuelType; }

    public void displayDetails() {
        System.out.println("\nCar Details:");
        System.out.println("Make: " + make + ", Model: " + model + ", Year: " + year);
        System.out.println("Doors: " + numberOfDoors + ", Fuel Type: " + fuelType);
    }
}

class Motorcycle implements Vehicle, MotorVehicle {
    private String make, model, motorcycleType;
    private int year, numberOfWheels;

    public Motorcycle(String make, String model, int year) {
        this.make = make;
        this.model = model;
        this.year = year;
    }

    public String getMake() { return make; }
    public String getModel() { return model; }
    public int getYear() { return year; }
    public void setNumberOfWheels(int wheels) { this.numberOfWheels = wheels; }
    public int getNumberOfWheels() { return numberOfWheels; }
    public void setMotorcycleType(String type) { this.motorcycleType = type; }
    public String getMotorcycleType() { return motorcycleType; }

    public void displayDetails() {
        System.out.println("\nMotorcycle Details:");
        System.out.println("Make: " + make + ", Model: " + model + ", Year: " + year);
        System.out.println("Wheels: " + numberOfWheels + ", Type: " + motorcycleType);
    }
}

class Truck implements Vehicle, TruckVehicle {
    private String make, model, transmissionType;
    private int year;
    private double cargoCapacity;

    public Truck(String make, String model, int year) {
        this.make = make;
        this.model = model;
        this.year = year;
    }

    public String getMake() { return make; }
    public String getModel() { return model; }
    public int getYear() { return year; }
    public void setCargoCapacity(double capacity) { this.cargoCapacity = capacity; }
    public double getCargoCapacity() { return cargoCapacity; }
    public void setTransmissionType(String type) { this.transmissionType = type; }
    public String getTransmissionType() { return transmissionType; }

    public void displayDetails() {
        System.out.println("\nTruck Details:");
        System.out.println("Make: " + make + ", Model: " + model + ", Year: " + year);
        System.out.println("Cargo Capacity: " + cargoCapacity + " tons, Transmission: " + transmissionType);
    }
}

// ===== MAIN CLASS =====
public class VehicleSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.println("=== Welcome to Hertz Vehicle Management System ===");
            System.out.println("Choose Vehicle Type: 1. Car  2. Motorcycle  3. Truck");
            int choice = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Vehicle Make: ");
            String make = sc.nextLine();
            System.out.print("Enter Vehicle Model: ");
            String model = sc.nextLine();
            System.out.print("Enter Year of Manufacture: ");
            int year = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> {
                    Car car = new Car(make, model, year);
                    System.out.print("Enter number of doors: ");
                    car.setNumberOfDoors(sc.nextInt());
                    sc.nextLine();
                    System.out.print("Enter fuel type (Petrol/Diesel/Electric): ");
                    car.setFuelType(sc.nextLine());
                    car.displayDetails();
                }
                case 2 -> {
                    Motorcycle moto = new Motorcycle(make, model, year);
                    System.out.print("Enter number of wheels: ");
                    moto.setNumberOfWheels(sc.nextInt());
                    sc.nextLine();
                    System.out.print("Enter motorcycle type (Sport/Cruiser/Off-road): ");
                    moto.setMotorcycleType(sc.nextLine());
                    moto.displayDetails();
                }
                case 3 -> {
                    Truck truck = new Truck(make, model, year);
                    System.out.print("Enter cargo capacity (in tons): ");
                    truck.setCargoCapacity(sc.nextDouble());
                    sc.nextLine();
                    System.out.print("Enter transmission type (Manual/Automatic): ");
                    truck.setTransmissionType(sc.nextLine());
                    truck.displayDetails();
                }
                default -> System.out.println("Invalid choice! Please restart the program.");
            }
        } catch (Exception e) {
            System.out.println("Error: Invalid input. Please try again.");
        } finally {
            sc.close();
        }
    }
}
