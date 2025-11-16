package model;

import demo.DeviceType;

public class Thermostat extends Device{
    private double temperature;

    public Thermostat(String deviceId, String name,double temperature) {
        super(deviceId, name, DeviceType.THERMOSTAT);
        this.temperature = temperature;

    }


    @Override
    public void status() {
        System.out.println(getName() + "ison" + "temperature"  + temperature);
    }

}
