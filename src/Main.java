import deviceCommand.Command;
import deviceCommand.DeviceOffCommand;
import deviceCommand.DeviceOnCommand;
import  devices.Remote;
import  devices.Device;


void main() {


    Device light = DeviceFactory.create("light");
    Device tv = DeviceFactory.create("tv");
    Device fan = DeviceFactory.create("fan");

    Command lightOn = new DeviceOnCommand(light);
    Command lightOff = new DeviceOffCommand(light);
    Command tvOff = new DeviceOffCommand(tv);
    Command fanOn = new DeviceOnCommand(fan);

    Remote remote = new Remote();

    remote.setCommand(lightOn);
    remote.pressButton(); // Light ON
    remote.setCommand(lightOff);
    remote.pressButton(); // Light ON

    remote.setCommand(tvOff);
    remote.pressButton(); // TV OFF

    remote.setCommand(fanOn);
    remote.pressButton(); // Fan ON
}
