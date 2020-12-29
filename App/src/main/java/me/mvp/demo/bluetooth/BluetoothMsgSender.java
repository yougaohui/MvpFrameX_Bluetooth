package me.mvp.demo.bluetooth;

import android.util.Log;

import com.clj.fastble.callback.BleWriteCallback;
import com.clj.fastble.exception.BleException;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.locks.ReentrantLock;

public class BluetoothMsgSender {
    private final String TAG = "BluetoothMsgSender";

    private static BluetoothMsgSender mInstance = new BluetoothMsgSender();

    private ExecutorService mSingleThreadExecutor = Executors.newSingleThreadExecutor();
    private SynchronousQueue<BluetoothMessage> mMessagePool = new SynchronousQueue();

    public static BluetoothMsgSender getInstance() {
        return mInstance;
    }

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
            BluetoothConnection.getInstance().write(msg, new BleWriteCallback() {
                @Override
                public void onWriteSuccess(int current, int total, byte[] justWrite) {
                    mListenMessageThread.notify();
                }

                @Override
                public void onWriteFailure(BleException exception) {
                    mListenMessageThread.unLock();
                }
            });
            wait();
        } else {
            Log.e(TAG, "ble disconencted");
            mMessagePool.clear();
        }
    }

    ListenMessageThread mListenMessageThread = new ListenMessageThread();

    public class ListenMessageThread implements Runnable {

        private final ReentrantLock mLock = new ReentrantLock();

        @Override
        public void run() {
            while (true) {
                try {
                    Log.i(TAG, "start read msg");
                    BluetoothMessage msg = mMessagePool.take();
                    sendMessage(msg);
                    Log.i(TAG, "send msg:" + msg.toString());
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }

        public void lock() {
            mLock.lock();
        }

        public void unLock() {
            mLock.unlock();
        }
    }
}
