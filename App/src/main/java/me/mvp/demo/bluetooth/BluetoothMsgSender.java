package me.mvp.demo.bluetooth;

import android.os.Handler;
import android.os.Message;
import android.util.Log;

import com.blankj.utilcode.util.LogUtils;
import com.clj.fastble.callback.BleWriteCallback;
import com.clj.fastble.exception.BleException;

import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Semaphore;
import java.util.concurrent.SynchronousQueue;

public abstract class BluetoothMsgSender {
    private final String TAG = "BluetoothMsgSender";

    private final int MSG_RELEASE_LOCK = 0x00;
    private final int MSG_CHECK_TIMEOUT_RELEASE_LOCK = 0x01;

    private final int TIME_OUT_RELASE_THRESHOLD = 5000;
    private final int DELAY_RELASE_WRITE_LOCK_THRESHOLD = 100;

    private boolean isWritting = false;

    private ExecutorService mSingleThreadExecutor = Executors.newSingleThreadExecutor();
    private SynchronousQueue<BluetoothMessage> mMessagePool = new SynchronousQueue();
    private Queue<BluetoothMessage> mCache = new LinkedList<>();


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
        if (!mCache.isEmpty()) {
            addQueue(mCache.poll());
        } else {
            isWritting = false;
            mHandler.removeMessages(MSG_CHECK_TIMEOUT_RELEASE_LOCK);
            Log.e(TAG, "data send finish");
        }
    }

    public void startListenMessage() {
        mSingleThreadExecutor.execute(mListenMessageThread);
    }

    public void putMessage(BluetoothMessage message) {
        mCache.offer(message);
        if (!isWritting) {
            addQueue(mCache.poll());
        }
    }


    private void addQueue(BluetoothMessage message) {
        Log.e(TAG, "addQueue cache size:" + mCache.size());
        if (message != null) {
            try {
                mMessagePool.put(message);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }


    private void sendMessage(BluetoothMessage msg) {
        if (getBluetoothConnection().isConnected()) {
            isWritting = true;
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
            mMessagePool.clear();
        }
    }


    ListenMessageThread mListenMessageThread = new ListenMessageThread();

    public class ListenMessageThread implements Runnable {

        @Override
        public void run() {
            while (true) {
                try {
                    BluetoothMessage msg = mMessagePool.take();
                    Log.i(TAG, "start read msg:" + msg.toString());
                    sendMessage(msg);
                    Log.i(TAG, "finish msg");
                } catch (InterruptedException e) {
                    LogUtils.file(LogUtils.E, "ListenMessageThread InterruptedException");
                    e.printStackTrace();
                }
            }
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
