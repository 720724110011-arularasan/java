abstract class Vehicle {
    private final String registrationNumber;
    protected final double rentalRate;

    Vehicle(String registrationNumber, double rentalRate) {
        this.registrationNumber = registrationNumber;
        this.rentalRate = rentalRate;
    }

    abstract double calculateRentalAmount(int days);

    void displayRental(int days) {
        System.out.println("Registration number: " + registrationNumber);
        System.out.println("Rental days: " + days);
        System.out.printf("Rental amount: %.2f%n", calculateRentalAmount(days));
    }
}

class Car extends Vehicle {
    Car(String registrationNumber, double dailyRate) {
        super(registrationNumber, dailyRate);
    }

    @Override
    double calculateRentalAmount(int days) {
        return days > 0 ? rentalRate * days + 500 : 0;
    }
}

class Bike extends Vehicle {
    Bike(String registrationNumber, double hourlyRate) {
        super(registrationNumber, hourlyRate);
    }

    @Override
    double calculateRentalAmount(int days) {
        return days > 0 ? rentalRate * days * 8 : 0;
    }
}

public class VehicleRentalApplication {
    public static void main(String[] args) {
        Vehicle car = new Car("TN38AB1234", 2000);
        Vehicle bike = new Bike("TN38CD5678", 100);

        car.displayRental(2);
        System.out.println();
        bike.displayRental(2);
    }
}
