package me.mvp.demo.bluetooth;

import com.blankj.utilcode.util.ConvertUtils;

public class BluetoothMessage {
    private String mExpression;
    private byte[] mData;

    public BluetoothMessage(byte[] data,String explain) {
        mExpression = explain;
        mData = data;
    }

    public String getExplain() {
        return mExpression;
    }

    public byte[] getValue() {
        return mData;
    }

    @Override
    public String toString() {
        return "BluetoothMessage{" +
                "mExpression='" + mExpression + '\'' +
                ", mData=" + ConvertUtils.bytes2HexString(mData) +
                '}';
    }
}
