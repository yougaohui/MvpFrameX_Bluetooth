package me.mvp.demo.app.eventbus;

/**
 * 连接状态
 * Created by gaohui.you on 2019/12/21 0021
 * Email:839939978@qq.com
 */
public class BleConnectEvent {

    int state;

    public BleConnectEvent(int state) {
        this.state = state;
    }

    public int getState() {
        return state;
    }
}
