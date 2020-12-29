package me.mvp.demo.app.eventbus;

/**
 * 蓝牙数据
 * Created by gaohui.you on 2019/12/23 0023
 * Email:839939978@qq.com
 */
public class BleDataEvent {
    byte[] data;

    public BleDataEvent(byte[] data) {
        this.data = data;
    }

    public byte[] getData() {
        return data;
    }
}
