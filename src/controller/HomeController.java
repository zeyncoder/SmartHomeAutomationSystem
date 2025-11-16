package controller;

import model.Device;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class HomeController {

    List<Device> devices = new ArrayList<>();
    Set<String> deviceIds = new HashSet<>();
    String DeviceRegex = "DEV-[0-9]{3}";

    public void addDevice(Device device) {
        if (!device.getDeviceId().matches(DeviceRegex)) {
            throw new IllegalArgumentException("Invalid device ID. Correct format: DEV-123");
        }
        if (deviceIds.contains(device.getDeviceId())) {
            throw new IllegalArgumentException("Device already exists");
        }

        devices.add(device);
        deviceIds.add(device.getDeviceId());
    }

    public void removeDevice(String deviceId) {
        Device found = null;

        for (Device device : devices) {
            if (device.getDeviceId().equals(deviceId)) {
                found = device;
                break;
            }
        }

        if (found == null) {
            throw new RuntimeException("Device not found");
        }


        devices.remove(found);
        deviceIds.remove(deviceId);

        System.out.println(deviceId + " successfully removed.");
    }

    public void turnAllOnDevice() {
        for (Device device : devices) {
            device.turnOn();
        }
    }

    public void turnAllOffDevice() {
        for (Device device : devices) {
            device.turnOff();
        }
    }

    //getAll ve getById

    public void getDeviceStatus(String deviceId) {

        Device found = null;

        for (Device device : devices) {
            if (device.getDeviceId().equals(deviceId)) {
                found = device;
                break;
            }
        }

        if (found == null) {
            throw new RuntimeException("Device not found");
        }

        found.status();
    }

    public void getDeviceStatus() {
        for(Device device : devices) {
            device.status();
        }
    }
}
