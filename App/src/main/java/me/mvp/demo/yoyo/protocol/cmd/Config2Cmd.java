package me.mvp.demo.yoyo.protocol.cmd;

import me.mvp.demo.yoyo.protocol.ProtocolMannager;

public class Config2Cmd extends ConfigCmd {

   byte _1WindPower;//第一组风力
   byte _1WuNum;//第一组雾量

   boolean isClose2Grp;//是否启用第二组定时
   byte _2WindPower;//第2组风力
   byte _2WuNum;//第2组雾量

   boolean isClose3Grp;//是否启用第3组定时
   short _3GrpOpenTime;//第3组定时开机时间，单位分钟
   short _3GrpCloseTime;//第3组定时关机时间
   short _3GrpOpenRecycerDuration;//第3组开机循环时长，单位秒
   short _3GrpCloseRecycerDuration;//第3组关机循环时长
   byte _3WindPower;//第3组风力
   byte _3WuNum;//第3组雾量

    @Override
    protected byte getCmdId() {
        return ProtocolMannager.CMD_CONFIG2;
    }

    @Override
    protected byte[] getPayload() {
        byte[] data = new byte[22 + 14];
        int index = 0;
        data[index++] = (byte) (isOff ? 0 : 1);

        data[index++] = (byte) (isCloseFirstGrp ? 0 : 1);
        index = insertBytes(data, index, _1GrpOpenTime);
        index = insertBytes(data, index, _1GrpCloseTime);
        index = insertBytes(data, index, _1GrpCloseTime);
        index = insertBytes(data, index, _1GrpOpenRecycerDuration);
        index = insertBytes(data, index, _1GrpCloseRecycerDuration);
        data[index++] = _1WindPower;
        data[index++] = _1WuNum;

        data[index++] = (byte) (isClose2Grp ? 0 : 1);
        index = insertBytes(data, index, _2GrpOpenTime);
        index = insertBytes(data, index, _2GrpCloseTime);
        index = insertBytes(data, index, _2GrpCloseTime);
        index = insertBytes(data, index, _2GrpOpenRecycerDuration);
        index = insertBytes(data, index, _2GrpCloseRecycerDuration);
        data[index++] = _2WindPower;
        data[index++] = _2WuNum;


        data[index++] = (byte) (isClose3Grp ? 0 : 1);
        index = insertBytes(data, index, _3GrpOpenTime);
        index = insertBytes(data, index, _3GrpCloseTime);
        index = insertBytes(data, index, _3GrpCloseTime);
        index = insertBytes(data, index, _3GrpOpenRecycerDuration);
        index = insertBytes(data, index, _3GrpCloseRecycerDuration);
        data[index++] = _3WindPower;
        data[index++] = _3WuNum;

        data[index++] = (byte) (isWarnNoResoure ? 0 : 1);
        data[index++] = mWeek;
        return data;
    }

    @Override
    public String toString() {
        return "Config2Cmd{" +
                "_1WindPower=" + _1WindPower +
                ", _1WuNum=" + _1WuNum +
                ", isClose2Grp=" + isClose2Grp +
                ", _2WindPower=" + _2WindPower +
                ", _2WuNum=" + _2WuNum +
                ", isClose3Grp=" + isClose3Grp +
                ", _3GrpOpenTime=" + _3GrpOpenTime +
                ", _3GrpCloseTime=" + _3GrpCloseTime +
                ", _3GrpOpenRecycerDuration=" + _3GrpOpenRecycerDuration +
                ", _3GrpCloseRecycerDuration=" + _3GrpCloseRecycerDuration +
                ", _3WindPower=" + _3WindPower +
                ", _3WuNum=" + _3WuNum +
                '}';
    }
}
