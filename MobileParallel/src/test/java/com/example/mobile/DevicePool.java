package com.example.mobile;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

public class DevicePool {
    
    private static final BlockingQueue<DeviceConfig> availableDevices = new LinkedBlockingQueue<>();
    
    static {
        // Initialize device pool
        availableDevices.offer(new DeviceConfig("emulator-5554", "http://127.0.0.1:4723", 8200));
        availableDevices.offer(new DeviceConfig("emulator-5556", "http://127.0.0.1:4725", 8201));
    }
    
    public static DeviceConfig getDevice() throws InterruptedException {
        return availableDevices.take(); // Blocks until device available
    }
    
    public static void releaseDevice(DeviceConfig device) {
        availableDevices.offer(device);
    }
    
    public static class DeviceConfig {
        public final String udid;
        public final String gridUrl;
        public final int systemPort;
        
        public DeviceConfig(String udid, String gridUrl, int systemPort) {
            this.udid = udid;
            this.gridUrl = gridUrl;
            this.systemPort = systemPort;
        }
    }
}