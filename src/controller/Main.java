package controller;

import model.Light;
import model.SecurityCamera;
import model.Thermostat;

public class Main {
    public static void main(String[] args) {
        HomeController home = new HomeController();

        try {
            home.addDevice(new Light("DEV-101", "Living Room Light", 70));
            home.addDevice(new Light("DEV-102", "Kitchen Light", 40));
            home.addDevice(new Thermostat("DEV-201", "Hall Thermostat", 22.5));
            home.addDevice(new Thermostat("DEV-202", "Bedroom Thermostat", 24.0));
            home.addDevice(new SecurityCamera("DEV-301", "Front Door Camera", true));

            home.turnAllOnDevice();
            home.turnAllOffDevice();
            home.getDeviceStatus("DEV-201");
            home.removeDevice("DEV-201");
            home.getDeviceStatus("DEV-201");
            home.getDeviceStatus();

        } catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }
}
