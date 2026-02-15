import java.util.Scanner;

interface IVehicle {
    void drive();
    void refuel();
}

class Car implements IVehicle {
    private String brand;
    private String model;
    private String fuelType;

    public Car(String brand, String model, String fuelType) {
        this.brand = brand;
        this.model = model;
        this.fuelType = fuelType;
    }

    @Override
    public void drive() {
        System.out.println("Автомобиль " + brand + " " + model + " едет.");
    }

    @Override
    public void refuel() {
        System.out.println("Автомобиль заправляется топливом: " + fuelType);
    }
}

class Motorcycle implements IVehicle {
    private String type;
    private int engineVolume;

    public Motorcycle(String type, int engineVolume) {
        this.type = type;
        this.engineVolume = engineVolume;
    }

    @Override
    public void drive() {
        System.out.println("Мотоцикл типа " + type + " едет.");
    }

    @Override
    public void refuel() {
        System.out.println("Мотоцикл с объемом двигателя " + engineVolume + "cc заправляется.");
    }
}

class Truck implements IVehicle {
    private double loadCapacity;
    private int axles;

    public Truck(double loadCapacity, int axles) {
        this.loadCapacity = loadCapacity;
        this.axles = axles;
    }

    @Override
    public void drive() {
        System.out.println("Грузовик с грузоподъемностью " + loadCapacity + " тонн едет.");
    }

    @Override
    public void refuel() {
        System.out.println("Грузовик с " + axles + " осями заправляется.");
    }
}

class Bus implements IVehicle {
    private int passengerCapacity;
    private String routeNumber;

    public Bus(int passengerCapacity, String routeNumber) {
        this.passengerCapacity = passengerCapacity;
        this.routeNumber = routeNumber;
    }

    @Override
    public void drive() {
        System.out.println("Автобус маршрута " + routeNumber + " едет.");
    }

    @Override
    public void refuel() {
        System.out.println("Автобус на " + passengerCapacity + " пассажиров заправляется.");
    }
}

abstract class VehicleFactory {
    public abstract IVehicle createVehicle();
}

class CarFactory extends VehicleFactory {
    private String brand;
    private String model;
    private String fuelType;

    public CarFactory(String brand, String model, String fuelType) {
        this.brand = brand;
        this.model = model;
        this.fuelType = fuelType;
    }

    @Override
    public IVehicle createVehicle() {
        return new Car(brand, model, fuelType);
    }
}

class MotorcycleFactory extends VehicleFactory {
    private String type;
    private int engineVolume;

    public MotorcycleFactory(String type, int engineVolume) {
        this.type = type;
        this.engineVolume = engineVolume;
    }

    @Override
    public IVehicle createVehicle() {
        return new Motorcycle(type, engineVolume);
    }
}

class TruckFactory extends VehicleFactory {
    private double loadCapacity;
    private int axles;

    public TruckFactory(double loadCapacity, int axles) {
        this.loadCapacity = loadCapacity;
        this.axles = axles;
    }

    @Override
    public IVehicle createVehicle() {
        return new Truck(loadCapacity, axles);
    }
}

class BusFactory extends VehicleFactory {
    private int passengerCapacity;
    private String routeNumber;

    public BusFactory(int passengerCapacity, String routeNumber) {
        this.passengerCapacity = passengerCapacity;
        this.routeNumber = routeNumber;
    }

    @Override
    public IVehicle createVehicle() {
        return new Bus(passengerCapacity, routeNumber);
    }
}

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        VehicleFactory factory = null;
        IVehicle vehicle;

        System.out.println("Выберите тип транспорта:");
        System.out.println("1 - Автомобиль");
        System.out.println("2 - Мотоцикл");
        System.out.println("3 - Грузовик");
        System.out.println("4 - Автобус");

        int choice = scanner.nextInt();
        scanner.nextLine();

        switch (choice) {
            case 1:
                System.out.print("Введите марку: ");
                String brand = scanner.nextLine();

                System.out.print("Введите модель: ");
                String model = scanner.nextLine();

                System.out.print("Введите тип топлива: ");
                String fuelType = scanner.nextLine();

                factory = new CarFactory(brand, model, fuelType);
                break;

            case 2:
                System.out.print("Введите тип мотоцикла (спортивный/туристический): ");
                String type = scanner.nextLine();

                System.out.print("Введите объем двигателя: ");
                int engineVolume = scanner.nextInt();

                factory = new MotorcycleFactory(type, engineVolume);
                break;

            case 3:
                System.out.print("Введите грузоподъемность (тонны): ");
                double capacity = scanner.nextDouble();

                System.out.print("Введите количество осей: ");
                int axles = scanner.nextInt();

                factory = new TruckFactory(capacity, axles);
                break;

            case 4:
                System.out.print("Введите вместимость пассажиров: ");
                int passengers = scanner.nextInt();
                scanner.nextLine();

                System.out.print("Введите номер маршрута: ");
                String route = scanner.nextLine();

                factory = new BusFactory(passengers, route);
                break;

            default:
                System.out.println("Неверный выбор.");
                System.exit(0);
        }

        vehicle = factory.createVehicle();

        System.out.println("\nСоздан транспорт:");
        vehicle.drive();
        vehicle.refuel();

        scanner.close();
    }
}