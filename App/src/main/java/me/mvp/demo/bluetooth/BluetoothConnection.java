package me.mvp.demo.bluetooth;

import android.bluetooth.BluetoothGatt;
import android.util.Log;

import com.blankj.utilcode.util.ConvertUtils;
import com.clj.fastble.BleManager;
import com.clj.fastble.callback.BleGattCallback;
import com.clj.fastble.callback.BleIndicateCallback;
import com.clj.fastble.callback.BleNotifyCallback;
import com.clj.fastble.callback.BleReadCallback;
import com.clj.fastble.callback.BleWriteCallback;
import com.clj.fastble.data.BleDevice;
import com.clj.fastble.exception.BleException;


import me.mvp.demo.app.eventbus.BleConnectEvent;
import me.mvp.demo.app.utils.EventBusTags;
import me.mvp.demo.app.utils.EventBusUtils;

public abstract class BluetoothConnection implements BleConfigImp {
    private final String TAG = "BluetoothConnection";

    private BleManager mBleManager = BleManager.getInstance();

    private BleDevice mConnectedDeivce;

    public synchronized void connect(String address) {
        mBleManager.connect(address, new BleGattCallback() {
            @Override
            public void onStartConnect() {

            }

            @Override
            public void onConnectFail(BleDevice bleDevice, BleException exception) {
                Log.e(TAG, "onConnectFail:" + bleDevice.getMac() + ";exception:" + exception.toString());
                EventBusUtils.post(new BleConnectEvent(-1), EventBusTags.CONNECT_STATE);
            }

            @Override
            public void onConnectSuccess(BleDevice bleDevice, BluetoothGatt gatt, int status) {
                Log.e(TAG, "onConnectSuccess:" + bleDevice.getMac());
                mConnectedDeivce = bleDevice;
                openNotify(bleDevice);
            }

            @Override
            public void onDisConnected(boolean isActiveDisConnected, BleDevice device, BluetoothGatt gatt, int status) {
                Log.e(TAG, "onDisConnected:" + device.getMac());
                mConnectedDeivce = null;
                EventBusUtils.post(new BleConnectEvent(BluetoothGatt.STATE_DISCONNECTED), EventBusTags.CONNECT_STATE);
            }
        });
    }


    public void write(BluetoothMessage message, BleWriteCallback callback) {
        mBleManager.write(mConnectedDeivce, getServiceUUID(), getWriteCharcUUID(), message.getValue(), callback);
    }

    public void read(BleReadCallback callback) {
        mBleManager.read(mConnectedDeivce, getServiceUUID(), getReadCharcUUID(), callback);
    }

    public void indicate(BleIndicateCallback callback) {
        mBleManager.indicate(mConnectedDeivce, getServiceUUID(), getIndicateCharcUUID(), callback);
    }

    private void openNotify(BleDevice bleDevice) {
        mBleManager.notify(bleDevice,
                getServiceUUID(),
                getNotifyCharcUUID(), new BleNotifyCallback() {
                    @Override
                    public void onNotifySuccess() {
                        Log.e(TAG, "onNotifySuccess");
                        EventBusUtils.post(new BleConnectEvent(BluetoothGatt.STATE_CONNECTED), EventBusTags.CONNECT_STATE);
                    }

                    @Override
                    public void onNotifyFailure(BleException exception) {
                        Log.e(TAG, "onNotifyFailure " + exception.toString());
                        disconnect(bleDevice);
                    }

                    @Override
                    public void onCharacteristicChanged(byte[] data) {
                        Log.i(TAG, "recvData:" + ConvertUtils.bytes2HexString(data));
                    }
                });
    }

    public void disconnect(BleDevice bleDevice) {
        Log.e(TAG, "ble disconnect :" + bleDevice.getMac());
        mBleManager.disconnect(bleDevice);
    }

    public boolean isConnected() {
        return mConnectedDeivce != null && mBleManager.isConnected(mConnectedDeivce);
    }
}
