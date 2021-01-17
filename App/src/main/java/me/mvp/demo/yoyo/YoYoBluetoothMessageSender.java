package me.mvp.demo.yoyo;

import me.mvp.demo.bluetooth.BluetoothConnection;
import me.mvp.demo.bluetooth.BluetoothMessage;
import me.mvp.demo.bluetooth.BluetoothMsgSender;

public class YoYoBluetoothMessageSender extends BluetoothMsgSender {

    private static YoYoBluetoothMessageSender mInstance = new YoYoBluetoothMessageSender();

    public static YoYoBluetoothMessageSender getInstance() {
        return mInstance;
    }

    public YoYoBluetoothMessageSender() {
        startListenMessage();
    }

    @Override
    public BluetoothConnection getBluetoothConnection() {
        return YoYoBlutoothConnection.getInstance();
    }
}
