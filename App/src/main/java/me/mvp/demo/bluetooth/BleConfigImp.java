package me.mvp.demo.bluetooth;

public interface BleConfigImp {

     String getServiceUUID();

     String getWriteCharcUUID();

     String getReadCharcUUID();

     String getNotifyCharcUUID();

     String getIndicateCharcUUID();
}
