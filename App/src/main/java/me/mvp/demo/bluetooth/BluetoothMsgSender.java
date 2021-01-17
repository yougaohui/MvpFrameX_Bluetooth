package me.mvp.demo.bluetooth;

import android.os.Handler;
import android.os.Message;
import android.util.Log;

import com.clj.fastble.callback.BleWriteCallback;
import com.clj.fastble.exception.BleException;

import java.util.LinkedList;
import java.util.Queue;

public abstract class BluetoothMsgSender {
    private final String TAG = "BluetoothMsgSender";

    private final int MSG_RELEASE_LOCK = 0x00;
    private final int MSG_CHECK_TIMEOUT_RELEASE_LOCK = 0x01;

    private final int TIME_OUT_RELASE_THRESHOLD = 5000;
    private final int DELAY_RELASE_WRITE_LOCK_THRESHOLD = 100;

    private boolean isWritting = false;

    private Queue<BluetoothMessage> mMessagePool = new LinkedList<>();


    private Handler mHandler = new Handler() {
        @Override
        public void handleMessage(Message msg) {
            switch (msg.what) {
                case MSG_RELEASE_LOCK:
                case MSG_CHECK_TIMEOUT_RELEASE_LOCK:
                    continueMsg();
                    break;
            }
        }
    };

    private void continueMsg() {
        if (!mMessagePool.isEmpty()) {
            sendMessage(mMessagePool.poll());
        } else {
            isWritting = false;
            mHandler.removeMessages(MSG_CHECK_TIMEOUT_RELEASE_LOCK);
            Log.e(TAG, "data send finish");
        }
    }


    public void putMessage(BluetoothMessage message) {
        mMessagePool.offer(message);
        if (!isWritting) {
            isWritting = true;
            sendMessage(mMessagePool.poll());
        }
    }


    private void sendMessage(BluetoothMessage msg) {
        if (getBluetoothConnection().isConnected()) {
            Log.e(TAG, "cacheSize:" + mMessagePool.size() + "；send message :" + msg.toString());
            startCheckRelaseWriteLock();
            getBluetoothConnection().write(msg, new BleWriteCallback() {
                @Override
                public void onWriteSuccess(int current, int total, byte[] justWrite) {
                    Log.i(TAG, "onWriteSuccess current:" + current + ",total:" + total);
                    if (current >= total) {
                        continueMsg();
                    }
                }

                @Override
                public void onWriteFailure(BleException exception) {
                    Log.i(TAG, "onWriteFailure:" + exception.toString());
                    delayReleaseWriteLock();
                }
            });
        } else {
            Log.e(TAG, "ble disconencted");
            isWritting = false;
            mMessagePool.clear();
        }
    }


    private synchronized void delayReleaseWriteLock() {
        Log.e(TAG, "delayReleaseWriteLock");
        mHandler.removeMessages(MSG_RELEASE_LOCK);
        mHandler.sendEmptyMessageDelayed(MSG_RELEASE_LOCK, DELAY_RELASE_WRITE_LOCK_THRESHOLD);
    }

    //启动检信号量是否释放，防止死锁的出现
    private synchronized void startCheckRelaseWriteLock() {
        mHandler.removeMessages(MSG_CHECK_TIMEOUT_RELEASE_LOCK);
        mHandler.sendEmptyMessageDelayed(MSG_CHECK_TIMEOUT_RELEASE_LOCK, TIME_OUT_RELASE_THRESHOLD);
    }

    public abstract BluetoothConnection getBluetoothConnection();
}
