package model;

import demo.DeviceType;

public class Light extends Device {

   private int brightness;

    public Light(String deviceId, String name, int brightness) {
        super(deviceId, name, DeviceType.LIGHT);
        this.brightness = brightness;

    }

    @Override
    public void status() {
        System.out.println(getName() + " is on" +  "bringhtness" +brightness);

    }
}
