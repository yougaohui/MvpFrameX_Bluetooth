package me.mvp.demo.bluetooth;

import android.os.Handler;
import android.os.Message;
import android.util.Log;

import com.blankj.utilcode.util.LogUtils;
import com.clj.fastble.callback.BleWriteCallback;
import com.clj.fastble.exception.BleException;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Semaphore;
import java.util.concurrent.SynchronousQueue;

public class BluetoothMsgSender {
    private final String TAG = "BluetoothMsgSender";

    private final int MSG_RELEASE_LOCK = 0x00;
    private final int MSG_CHECK_TIMEOUT_RELEASE_LOCK = 0x01;

    private final int TIME_OUT_RELASE_THRESHOLD = 5000;
    private final int DELAY_RELASE_WRITE_LOCK_THRESHOLD = 5;

    private static BluetoothMsgSender mInstance = new BluetoothMsgSender();

    private ExecutorService mSingleThreadExecutor = Executors.newSingleThreadExecutor();
    private SynchronousQueue<BluetoothMessage> mMessagePool = new SynchronousQueue();

    private Semaphore mWriteCharacerLock = new Semaphore(1);
    private boolean isAddLock = false;


    public static BluetoothMsgSender getInstance() {
        return mInstance;
    }

    private Handler mHandler = new Handler() {
        @Override
        public void handleMessage(Message msg) {
            switch (msg.what) {
                case MSG_RELEASE_LOCK:
                case MSG_CHECK_TIMEOUT_RELEASE_LOCK:
                    releaseWriteLock();
                    break;
            }
        }
    };

    private BluetoothMsgSender() {
        startListenMessage();
    }

    private void startListenMessage() {
        mSingleThreadExecutor.execute(mListenMessageThread);
    }

    public void putMessage(BluetoothMessage message) {
        try {
            mMessagePool.put(message);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }


    private void sendMessage(BluetoothMessage msg) throws InterruptedException {
        if (BluetoothConnection.getInstance().isConnected()) {
            startCheckRelaseWriteLock();
            addWriteLock();
            BluetoothConnection.getInstance().write(msg, new BleWriteCallback() {
                @Override
                public void onWriteSuccess(int current, int total, byte[] justWrite) {
                    Log.i(TAG, "onWriteSuccess current:" + current + ",total:" + total);
                    if (current >= total) {
                        releaseWriteLock();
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
            mMessagePool.clear();
        }
    }


    ListenMessageThread mListenMessageThread = new ListenMessageThread();

    public class ListenMessageThread implements Runnable {

        @Override
        public void run() {
            while (true) {
                try {
                    Log.i(TAG, "start read msg");
                    BluetoothMessage msg = mMessagePool.take();
                    sendMessage(msg);
                } catch (InterruptedException e) {
                    LogUtils.file(LogUtils.E, "ListenMessageThread InterruptedException");
                    e.printStackTrace();
                }
            }
        }
    }

    private synchronized void addWriteLock() throws InterruptedException {
        if (!isAddLock) {
            isAddLock = true;
            mWriteCharacerLock.acquire(1);
        }
    }

    private synchronized void releaseWriteLock() {
        if (isAddLock) {
            isAddLock = false;
            mWriteCharacerLock.release();
        }
    }


    private synchronized void delayReleaseWriteLock() {
        mHandler.removeMessages(MSG_RELEASE_LOCK);
        mHandler.sendEmptyMessageDelayed(MSG_RELEASE_LOCK, DELAY_RELASE_WRITE_LOCK_THRESHOLD);
    }

    //启动检信号量是否释放，防止死锁的出现
    private synchronized void startCheckRelaseWriteLock(){
        mHandler.removeMessages(MSG_CHECK_TIMEOUT_RELEASE_LOCK);
        mHandler.sendEmptyMessageDelayed(MSG_CHECK_TIMEOUT_RELEASE_LOCK, TIME_OUT_RELASE_THRESHOLD);
    }
}
