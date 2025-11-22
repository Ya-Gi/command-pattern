package deviceCommand;

import devices.Device;


public class DeviceOnCommand implements Command {
    private Device device;

    public DeviceOnCommand(Device device) {
        this.device = device;
    }

    public void execute() {
        device.on();
    }
}