package Factory;

// Creates objects without exposing creation logic
// Use When:
// Multiple possible object types at runtime
// Remove if-else object creation logic
public class VehicleFactory {
    public static Vehicle getVehicle(String type) {
        return switch(type) {
            case "car" -> new Car();
            case "bike" -> new Bike();
            default -> throw new IllegalArgumentException("Unknown type");
        };
    }
}
