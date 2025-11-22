package deviceCommand;

import devices.Device;

public class DeviceOffCommand implements Command {
    private Device device;

    public DeviceOffCommand(Device device) {
        this.device = device;
    }

    public void execute() {
        device.off();
    }
}