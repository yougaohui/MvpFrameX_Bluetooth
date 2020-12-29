package me.mvp.demo.bluetooth;

import java.util.Arrays;

public class BluetoothMessage {
    private String mExplain;
    private byte[] mData;

    public BluetoothMessage(byte[] data,String explain) {
        mExplain = explain;
        mData = data;
    }

    public String getExplain() {
        return mExplain;
    }

    public byte[] getValue() {
        return mData;
    }

    @Override
    public String toString() {
        return "BluetoothMessage{" +
                "mExplain='" + mExplain + '\'' +
                ", mData=" + Arrays.toString(mData) +
                '}';
    }
}
