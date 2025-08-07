public class VehicleFactory {
    public Vehicle getVehicle(String type) {
        if (type == null || type.isEmpty()) return null;

        switch (type.toUpperCase()) {
            case "BIKE":
                return new Bike();
            case "CAR":
                return new Car();
            case "TRUCK":
                return new Truck();
            default:
                return null;
        }
    }
}
