package com.example.mobile;

public class test {

    public static void main(String[] args) throws InterruptedException {
        for (int i = 0; i < 4; i++) {
            DevicePool.DeviceConfig device = DevicePool.getDevice();
            System.out.println("Iteration " + (i + 1) + ":");
            System.out.println("Device UDID: " + device.udid);
            System.out.println("Grid URL: " + device.gridUrl);
            System.out.println("System Port: " + device.systemPort);
            DevicePool.releaseDevice(device);
        }
    }
}
