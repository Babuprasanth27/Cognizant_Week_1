import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        VehicleFactory factory = new VehicleFactory();

        System.out.print("Enter vehicle type (BIKE / CAR / TRUCK): ");
        String vehicleType = scanner.nextLine();

        Vehicle vehicle = factory.getVehicle(vehicleType);

        if (vehicle != null) {
            vehicle.start();
        } else {
            System.out.println("Invalid vehicle type entered.");
        }

        scanner.close();

    }
}