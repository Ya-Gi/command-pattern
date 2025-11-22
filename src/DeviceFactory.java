import  devices.Device;
import devices.Fan;
import devices.Light;
import devices.TV;

class DeviceFactory {
    public static Device create(String type) {
        return switch (type.toLowerCase()) {
            case "light" -> new Light();
            case "tv"    -> new TV();
            case "fan"   -> new Fan();
            default -> throw new IllegalArgumentException("Unknown device: " + type);
        };
    }
}