package me.mvp.demo.app.eventbus;

/**
 * 蓝牙通知打开事件
 * Created by gaohui.you on 2019/12/21 0021
 * Email:839939978@qq.com
 */
public class OpenNotifyEvent {

    boolean isOpenSuccess;

    public OpenNotifyEvent(boolean isOpenSuccess) {
        this.isOpenSuccess = isOpenSuccess;
    }

    public boolean isOpenSuccess() {
        return isOpenSuccess;
    }
}
