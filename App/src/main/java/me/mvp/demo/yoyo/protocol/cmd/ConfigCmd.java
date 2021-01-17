package me.mvp.demo.yoyo.protocol.cmd;

import me.mvp.demo.app.utils.NumberUtils;
import me.mvp.demo.yoyo.protocol.BaseProtocol;
import me.mvp.demo.yoyo.protocol.ProtocolMannager;

public class ConfigCmd extends BaseProtocol {

    boolean isOff = false;//开关，0为关，1为开
    byte mWindPower = 0x0;//风力3档，B设备才有此功能
    byte mWuNum = 0x0;//雾量3档，B设备才有此功能

    boolean isCloseFirstGrp = false;//是否启用第一组定时
    short _1GrpOpenTime;//第一组定时开机时间，单位分钟
    short _1GrpCloseTime;//第一组定时关机时间
    short _1GrpOpenRecycerDuration;//第一组开机循环时长，单位秒
    short _1GrpCloseRecycerDuration;//第一组关机循环时长

    short _2GrpOpenTime;//第2组定时开机时间，单位分钟
    short _2GrpCloseTime;//第2组定时关机时间
    short _2GrpOpenRecycerDuration;//第2组开机循环时长，单位秒
    short _2GrpCloseRecycerDuration;//第2组关机循环时长

    boolean isWarnNoResoure = false;//油位报警，C设备才有此功能
    byte mWeek ;//定时重复，bit0到bit7分别为周一到周日，例如0x27，二进制为0010 0111，则表示每周一二三六重复


    @Override
    protected byte getCmdId() {
        return ProtocolMannager.CMD_CONFIG;
    }

    @Override
    protected byte[] getPayload() {
        byte[] data = new byte[26];
        int index = 0;
        data[index++] = (byte) (isOff ? 0 : 1);
        data[index++] = mWindPower;
        data[index++] = mWuNum;
        data[index++] = (byte) (isCloseFirstGrp ? 0 : 1);

        index = insertBytes(data, index, _1GrpOpenTime);
        index = insertBytes(data, index, _1GrpCloseTime);
        index = insertBytes(data, index, _1GrpCloseTime);
        index = insertBytes(data, index, _1GrpOpenRecycerDuration);
        index = insertBytes(data, index, _1GrpCloseRecycerDuration);


        index = insertBytes(data, index, _2GrpOpenTime);
        index = insertBytes(data, index, _2GrpCloseTime);
        index = insertBytes(data, index, _2GrpCloseTime);
        index = insertBytes(data, index, _2GrpOpenRecycerDuration);
        index = insertBytes(data, index, _2GrpCloseRecycerDuration);

        data[index++] = (byte) (isWarnNoResoure ? 0 : 1);
        data[index++] = mWeek;
        return data;
    }

    protected int insertBytes(byte[] data, int index, short cmd) {
        byte[] a = NumberUtils.shortToBytes(cmd);
        for (byte sa : a) {
            data[index++] = sa;
        }
        return index;
    }

    public void setOff(boolean off) {
        isOff = off;
    }

    public void setmWindPower(byte mWindPower) {
        this.mWindPower = mWindPower;
    }

    public void setmWuNum(byte mWuNum) {
        this.mWuNum = mWuNum;
    }

    public void setCloseFirstGrp(boolean closeFirstGrp) {
        isCloseFirstGrp = closeFirstGrp;
    }

    public void set_1GrpOpenTime(short _1GrpOpenTime) {
        this._1GrpOpenTime = _1GrpOpenTime;
    }

    public void set_1GrpCloseTime(short _1GrpCloseTime) {
        this._1GrpCloseTime = _1GrpCloseTime;
    }

    public void set_1GrpOpenRecycerDuration(short _1GrpOpenRecycerDuration) {
        this._1GrpOpenRecycerDuration = _1GrpOpenRecycerDuration;
    }

    public void set_1GrpCloseRecycerDuration(short _1GrpCloseRecycerDuration) {
        this._1GrpCloseRecycerDuration = _1GrpCloseRecycerDuration;
    }

    public void set_2GrpOpenTime(short _2GrpOpenTime) {
        this._2GrpOpenTime = _2GrpOpenTime;
    }

    public void set_2GrpCloseTime(short _2GrpCloseTime) {
        this._2GrpCloseTime = _2GrpCloseTime;
    }

    public void set_2GrpOpenRecycerDuration(short _2GrpOpenRecycerDuration) {
        this._2GrpOpenRecycerDuration = _2GrpOpenRecycerDuration;
    }

    public void set_2GrpCloseRecycerDuration(short _2GrpCloseRecycerDuration) {
        this._2GrpCloseRecycerDuration = _2GrpCloseRecycerDuration;
    }

    public void setWarnNoResoure(boolean warnNoResoure) {
        isWarnNoResoure = warnNoResoure;
    }

    public void setmWeek(byte mWeek) {
        this.mWeek = mWeek;
    }

    @Override
    public String toString() {
        return "ConfigCmd{" +
                "isOff=" + isOff +
                ", mWindPower=" + mWindPower +
                ", mWuNum=" + mWuNum +
                ", isOnFirstGrp=" + isCloseFirstGrp +
                ", mFirstGrpOpenTime=" + _1GrpOpenTime +
                ", mFirstGrpCloseTime=" + _1GrpCloseTime +
                ", mFirstGrpOpenRecycerDuration=" + _1GrpOpenRecycerDuration +
                ", mFirstGrpCloseRecycerDuration=" + _1GrpCloseRecycerDuration +
                ", mSecondGrpOpenTime=" + _2GrpOpenTime +
                ", mSecondGrpCloseTime=" + _2GrpCloseTime +
                ", mSecondGrpOpenRecycerDuration=" + _2GrpOpenRecycerDuration +
                ", mSecondGrpCloseRecycerDuration=" + _2GrpCloseRecycerDuration +
                ", isWarnNoResoure=" + isWarnNoResoure +
                ", mWeek=" + mWeek +
                '}';
    }
}
