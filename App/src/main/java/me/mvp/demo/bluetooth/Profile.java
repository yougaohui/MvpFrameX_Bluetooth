package me.mvp.demo.bluetooth;

public class Profile {
    //String
    //Service Heart Rate
    public static final String uartServiceUUID = "6e400001-b5a3-f393-e0a9-e50e24dcca9d";

    //Characteristic 写入
    public static final String uartWriteCharacteristicUUID = "6e400002-b5a3-f393-e0a9-e50e24dcca9d";

    //setNotification Descriptor String
    public static final String uartNotifyCharacteristicUUID = "6e400003-b5a3-f393-e0a9-e50e24dcca9d";

    public static final String notificationDesUUID = "00002902-0000-1000-8000-00805f9b34fb";

    //OTA Characteristic
    public static final String otaServiceUUID = "6E40FF01-B5A3-F393-E0A9-E50E24DCCA9E";//f-->E
    public static final String otaWriteCharacteristicUUID = "6E40FF02-B5A3-F393-E0A9-E50E24DCCA9E";//f-->E
    public static final String otaNotifyCharacteristicUUID = "6E40FF03-B5A3-F393-E0A9-E50E24DCCA9E";//f-->E


    //设备信息 Service
    public static final String deviceServiceUUID = "0000180a-0000-1000-8000-00805f9b34fb";
    //设备信息  固件版本号
    public static final String deviceVersionUUID = "00002a26-0000-1000-8000-00805f9b34fb";
    //设备信息  功能定义
    public static final String deviceFunctionUUID = "00002a28-0000-1000-8000-00805f9b34fb";
    //电量 Service
    public static final String batteryServiceUUID = "0000180f-0000-1000-8000-00805f9b34fb";
    //电量 Characteristic
    public static final String batteryCharacteristicUUID = "00002a19-0000-1000-8000-00805f9b34fb";
}
