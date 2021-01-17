package me.mvp.demo.yoyo.protocol.cmd;

import me.mvp.demo.yoyo.protocol.BaseProtocol;
import me.mvp.demo.yoyo.protocol.ProtocolMannager;

public class StatusCmd extends BaseProtocol {
    @Override
    protected byte getCmdId() {
        return ProtocolMannager.CMD_STATUS;
    }

    @Override
    protected byte[] getPayload() {
        return new byte[0];
    }
}
