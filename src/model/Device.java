package model;

import demo.DeviceType;

public abstract class Device {
    private String name;
    private boolean isOn;
    private String deviceId;
    private DeviceType type;

    public Device(String deviceId, String name, DeviceType type) {
        this.deviceId = deviceId;
        this.name = name;
        this.type = type;
    }


    public String getDeviceId() {
        return deviceId;
    }

    public String getName() {
        return name;
    }

    public boolean isOn() {
        return isOn;
    }

    public void turnOn() {
        isOn = true;
        System.out.println(name + " turned on");
    }

    public void turnOff() {
        isOn = false;
        System.out.println(name + " turned off");

    }

    public DeviceType getType() {
        return type;
    }

    public abstract void status();


}
