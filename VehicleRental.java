
abstract class Vehicle {

    final String registrationNumber;
    double rentalRate;

    Vehicle(String registrationNumber, double rentalRate) {
        this.registrationNumber = registrationNumber;
        this.rentalRate = rentalRate;
    }

    abstract double calculateRentalAmount(int days);

    void displayDetails() {
        System.out.println("Registration Number: " + registrationNumber);
        System.out.println("Rental Rate: " + rentalRate);
    }
}

class Car extends Vehicle {

    Car(String registrationNumber, double rentalRate) {
        super(registrationNumber, rentalRate);
    }

    @Override
    double calculateRentalAmount(int days) {
        return (rentalRate * days) + 500;
    }
}

class Bike extends Vehicle {

    Bike(String registrationNumber, double rentalRate) {
        super(registrationNumber, rentalRate);
    }

    @Override
    double calculateRentalAmount(int days) {
        return rentalRate * days;
    }
}

public class VehicleRental{
    public static void main(String[] args) {

        Car car = new Car("TN38AB1234", 2000);
        Bike bike = new Bike("TN38CD5678", 500);

        System.out.println("Car Details");
        car.displayDetails();
        System.out.println("Rental Amount: " +
                           car.calculateRentalAmount(3));

        System.out.println();

        System.out.println("Bike Details");
        bike.displayDetails();
        System.out.println("Rental Amount: " +
                           bike.calculateRentalAmount(3));
    }
}


