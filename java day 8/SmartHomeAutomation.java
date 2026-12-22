abstract class SmartDevice {
    private final String deviceId;
    private boolean isOn;

    SmartDevice(String deviceId) {
        this.deviceId = deviceId;
    }

    abstract void performOnBehaviour();

    void switchOn() {
        isOn = true;
        System.out.println(deviceId + " switched ON.");
        performOnBehaviour();
    }

    void switchOff() {
        isOn = false;
        System.out.println(deviceId + " switched OFF.");
    }

    void displayStatus() {
        System.out.println("Device ID: " + deviceId + ", Status: " + (isOn ? "ON" : "OFF"));
    }
}

class Light extends SmartDevice {
    Light(String id) { super(id); }

    @Override
    void performOnBehaviour() {
        System.out.println("Light is glowing.");
    }
}

class Fan extends SmartDevice {
    Fan(String id) { super(id); }

    @Override
    void performOnBehaviour() {
        System.out.println("Fan is rotating at normal speed.");
    }
}

class AirConditioner extends SmartDevice {
    AirConditioner(String id) { super(id); }

    @Override
    void performOnBehaviour() {
        System.out.println("Air conditioner is cooling the room.");
    }
}

public class SmartHomeAutomation {
    public static void main(String[] args) {
        SmartDevice[] devices = {
            new Light("L101"), new Fan("F102"), new AirConditioner("AC103")
        };

        for (SmartDevice device : devices) {
            device.switchOn();
            device.displayStatus();
            device.switchOff();
            System.out.println();
        }
    }
}
