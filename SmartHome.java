
abstract class Device {

    final int deviceId;

    Device(int deviceId) {
        this.deviceId = deviceId;
    }

    void displayId() {
        System.out.println("Device ID: " + deviceId);
    }

    abstract void switchOn();

    void switchOff() {
        System.out.println("Device Switched OFF");
    }
}

class Light extends Device {

    Light(int deviceId) {
        super(deviceId);
    }

    @Override
    void switchOn() {
        System.out.println("Light is glowing");
    }
}

class Fan extends Device {

    Fan(int deviceId) {
        super(deviceId);
    }

    @Override
    void switchOn() {
        System.out.println("Fan is rotating");
    }
}

class AirConditioner extends Device {

    AirConditioner(int deviceId) {
        super(deviceId);
    }

    @Override
    void switchOn() {
        System.out.println("Air Conditioner is cooling");
    }
}

public class SmartHome {
    public static void main(String[] args) {

        Light l = new Light(101);
        Fan f = new Fan(102);
        AirConditioner a = new AirConditioner(103);

        l.displayId();
        l.switchOn();
        l.switchOff();

        System.out.println();

        f.displayId();
        f.switchOn();
        f.switchOff();

        System.out.println();

        a.displayId();
        a.switchOn();
        a.switchOff();
    }
}
