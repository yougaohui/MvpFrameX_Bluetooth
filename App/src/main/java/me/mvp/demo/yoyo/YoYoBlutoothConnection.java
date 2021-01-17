package me.mvp.demo.yoyo;

import me.mvp.demo.bluetooth.BluetoothConnection;

public class YoYoBlutoothConnection extends BluetoothConnection {

    private static YoYoBlutoothConnection mInstance = new YoYoBlutoothConnection();

    public static YoYoBlutoothConnection getInstance() {
        return mInstance;
    }

    @Override
    public String getServiceUUID() {
        return Profile.COMMON_SERVICE_UUID;
    }

    @Override
    public String getWriteCharcUUID() {
        return Profile.COMMON_WRITE_CHARAC_UUID;
    }

    @Override
    public String getReadCharcUUID() {
        return null;
    }

    @Override
    public String getNotifyCharcUUID() {
        return Profile.COMMON_NOTIFITY_CHARAC_UUID;
    }

    @Override
    public String getIndicateCharcUUID() {
        return null;
    }

}
