package me.mvp.demo.yoyo.protocol;

import com.blankj.utilcode.util.ConvertUtils;

public abstract class BaseProtocol {

    private final byte HEADER = (byte) 0xFA;

    protected abstract byte getCmdId();

    protected abstract byte[] getPayload();

    public final byte[] encode() {
        byte[] payload = getPayload();
        if (payload != null && payload.length > 0) {
            byte[] data = new byte[4 + payload.length];
            int index = 0;
            data[index++] = HEADER;
            data[index++] = getCmdId();
            data[index++] = (byte) payload.length;
            for (byte b : payload) {
                data[index++] = b;
            }
            data[index++] = calCheckCode(data);
            return data;
        } else {
            byte[] data = new byte[4];
            int index = 0;
            data[index++] = HEADER;
            data[index++] = getCmdId();
            data[index++] = 0;
            data[index++] = calCheckCode(data);
            return data;
        }
    }

    private byte calCheckCode(byte[] data) {
        byte checkCode = 0;
        for (int i = 1; i < data.length; i++) {
            checkCode ^= data[i];
        }
        return checkCode;
    }
}
