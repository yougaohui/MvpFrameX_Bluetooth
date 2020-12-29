package me.mvp.demo.bluetooth;

import android.bluetooth.BluetoothGatt;
import android.util.Log;

import com.blankj.utilcode.util.ConvertUtils;
import com.clj.fastble.BleManager;
import com.clj.fastble.callback.BleGattCallback;
import com.clj.fastble.callback.BleNotifyCallback;
import com.clj.fastble.callback.BleWriteCallback;
import com.clj.fastble.data.BleDevice;
import com.clj.fastble.exception.BleException;

import java.util.concurrent.locks.ReentrantLock;

import me.mvp.demo.app.eventbus.BleConnectEvent;
import me.mvp.demo.app.utils.EventBusTags;
import me.mvp.demo.app.utils.EventBusUtils;

public class BluetoothConnection {
    private final String TAG = "BluetoothConnection";

    private static BluetoothConnection mConnection = new BluetoothConnection();

    private BleManager mBleManager = BleManager.getInstance();

    private BleDevice mConnectedDeivce;

    public static BluetoothConnection getInstance() {
        return mConnection;
    }

    public synchronized void connect(String address) {
        mBleManager.connect(address, new BleGattCallback() {
            @Override
            public void onStartConnect() {

            }

            @Override
            public void onConnectFail(BleDevice bleDevice, BleException exception) {
                Log.e(TAG, "onConnectFail:" + exception.toString());
                EventBusUtils.post(new BleConnectEvent(-1), EventBusTags.CONNECT_STATE);
            }

            @Override
            public void onConnectSuccess(BleDevice bleDevice, BluetoothGatt gatt, int status) {
                mConnectedDeivce = bleDevice;
                openNotify(bleDevice);
            }

            @Override
            public void onDisConnected(boolean isActiveDisConnected, BleDevice device, BluetoothGatt gatt, int status) {
                mConnectedDeivce = null;
                EventBusUtils.post(new BleConnectEvent(BluetoothGatt.STATE_DISCONNECTED), EventBusTags.CONNECT_STATE);
            }
        });
    }


    protected void write(BluetoothMessage message,BleWriteCallback callback) {
        mBleManager.write(mConnectedDeivce, Profile.uartServiceUUID, Profile.uartWriteCharacteristicUUID, message.getValue(),callback);
    }

    private void openNotify(BleDevice bleDevice) {
        mBleManager.notify(bleDevice,
                Profile.uartServiceUUID,
                Profile.uartNotifyCharacteristicUUID, new BleNotifyCallback() {
                    @Override
                    public void onNotifySuccess() {
                        Log.e(TAG, "onNotifySuccess");
                        EventBusUtils.post(new BleConnectEvent(BluetoothGatt.STATE_CONNECTED), EventBusTags.CONNECT_STATE);
                    }

                    @Override
                    public void onNotifyFailure(BleException exception) {
                        Log.e(TAG, "onNotifyFailure " + exception.toString());
                        mBleManager.disconnect(bleDevice);
                    }

                    @Override
                    public void onCharacteristicChanged(byte[] data) {
                        Log.i(TAG, "recvData:" + ConvertUtils.bytes2HexString(data));
                    }
                });
    }

    public boolean isConnected() {
        return mConnectedDeivce != null && mBleManager.isConnected(mConnectedDeivce);
    }
}
