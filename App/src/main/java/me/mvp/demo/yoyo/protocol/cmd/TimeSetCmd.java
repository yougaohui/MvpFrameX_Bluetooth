package me.mvp.demo.yoyo.protocol.cmd;

import me.mvp.demo.app.utils.NumberUtils;
import me.mvp.demo.yoyo.protocol.BaseProtocol;
import me.mvp.demo.yoyo.protocol.ProtocolMannager;

public class TimeSetCmd extends BaseProtocol {

    private short mNowMins;//当前时间，单位分钟

    @Override
    protected byte getCmdId() {
        return ProtocolMannager.CMD_SET_TIME;
    }

    @Override
    protected byte[] getPayload() {
        return NumberUtils.shortToBytes(mNowMins);
    }

    public void setmNowMins(short mNowMins) {
        this.mNowMins = mNowMins;
    }
}
