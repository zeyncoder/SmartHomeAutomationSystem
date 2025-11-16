package model;

import demo.DeviceType;

public class SecurityCamera extends Device{
    private boolean recording;

    public SecurityCamera(String deviceId, String name, boolean recording) {
        super(deviceId, name,DeviceType.CAMERA);
        this.recording = recording;
    }

    @Override
    public void status() {
        System.out.println(getName() + isOn() + "recording" + recording);
    }
}
