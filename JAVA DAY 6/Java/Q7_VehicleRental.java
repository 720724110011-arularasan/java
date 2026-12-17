class Vehicle {
    String registrationNumber;
    String vehicleType;
    static int totalVehicles = 0;

    Vehicle(String registrationNumber, String vehicleType) {
        this.registrationNumber = registrationNumber;
        this.vehicleType = vehicleType;
        totalVehicles++;
    }

    void display() {
        System.out.println("Registration: " + registrationNumber + ", Type: " + vehicleType);
    }

    static boolean sameCategory(Vehicle v1, Vehicle v2) {
        return v1.vehicleType.equalsIgnoreCase(v2.vehicleType);
    }
}

public class Q7_VehicleRental {
    public static void main(String[] args) {
        Vehicle v1 = new Vehicle("TN01AB1234", "Car");
        Vehicle v2 = new Vehicle("TN02CD5678", "Car");
        Vehicle v3 = new Vehicle("TN03EF9012", "Bike");

        v1.display();
        v2.display();
        v3.display();

        System.out.println("Total vehicles: " + Vehicle.totalVehicles);
        System.out.println("Vehicle 1 and 2 same category? " + Vehicle.sameCategory(v1, v2));
        System.out.println("Vehicle 1 and 3 same category? " + Vehicle.sameCategory(v1, v3));
    }
}
