package me.mvp.demo.mvp;


import android.bluetooth.BluetoothGatt;
import android.content.Intent;
import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import com.blankj.utilcode.constant.PermissionConstants;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.PermissionUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.clj.fastble.BleManager;
import com.clj.fastble.callback.BleScanCallback;
import com.clj.fastble.data.BleDevice;

import org.simple.eventbus.Subscriber;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import me.mvp.demo.R;
import me.mvp.demo.app.eventbus.BleConnectEvent;
import me.mvp.demo.app.utils.EventBusTags;
import me.mvp.demo.bluetooth.BluetoothConnection;
import me.mvp.demo.ui.adapter.BleDeviceListAdapter;
import me.mvp.demo.ui.widget.dialog.LoadingDialog;
import me.mvp.demo.yoyo.YoYoBlutoothConnection;
import me.mvp.frame.base.BaseActivity;
import me.mvp.frame.frame.IPresenter;

public class ScanBluetoothActivity extends BaseActivity {

    private final String TAG = "ScanBluetoothActivity";

    @BindView(R.id.deviceList)
    RecyclerView mDeviceList;
    @BindView(R.id.refresh)
    SwipeRefreshLayout mRefresh;

    BleDeviceListAdapter mAdapter;

    @Nullable
    @Override
    public IPresenter obtainPresenter() {
        return null;
    }

    @Override
    public int getLayoutId() {
        return R.layout.activity_scan_bluetooth;
    }

    @Override
    public void create(@Nullable Bundle savedInstanceState) {
        mAdapter = new BleDeviceListAdapter(this, new ArrayList<>());
        mDeviceList.setLayoutManager(new LinearLayoutManager(this));
        mDeviceList.setAdapter(mAdapter);
        initListener();

        PermissionUtils.permission(PermissionConstants.LOCATION).callback(new PermissionUtils.SimpleCallback() {
            @Override
            public void onGranted() {

            }

            @Override
            public void onDenied() {
                finish();
            }
        }).request();
    }

    private void initListener() {
        mRefresh.setOnRefreshListener(() -> scanBleDevices());

        mAdapter.setOnItemClickListener((device, position) -> {
            LogUtils.i(TAG, "deviceMac:" + device.getMac() + ";position:" + position);
            //stop scan device
            mRefresh.setRefreshing(false);
            BleManager.getInstance().cancelScan();
            //start connect
            YoYoBlutoothConnection.getInstance().connect(device.getMac());
            LoadingDialog.showDialog(this, R.string.connectting);
        });
    }

    /**
     * 扫描设备
     * Created by gaohui.you on 2019/12/20 0020
     * Email:839939978@qq.com
     */
    private void scanBleDevices() {
        BleManager.getInstance().scan(new BleScanCallback() {
            @Override
            public void onScanFinished(List<BleDevice> scanResultList) {
                if (mRefresh != null) {
                    mRefresh.setRefreshing(false);
                }
            }

            @Override
            public void onScanStarted(boolean success) {
                if (mRefresh != null && mAdapter != null) {
                    mAdapter.clear();
                    mAdapter.notifyDataSetChanged();
                    mRefresh.setRefreshing(true);
                }
            }

            @Override
            public void onScanning(BleDevice bleDevice) {
                if (mAdapter != null) {
                    mAdapter.addDevice(bleDevice);
                    mAdapter.notifyDataSetChanged();
                }
            }
        });
    }

    @Subscriber(tag = EventBusTags.CONNECT_STATE)
    private void bleConnectStateEvent(BleConnectEvent event) {
        if (event.getState() == BluetoothGatt.STATE_CONNECTED) {
            startActivity(new Intent(ScanBluetoothActivity.this, FunctionActivity.class));
            ToastUtils.showShort(R.string.connect_success);
        } else {
            ToastUtils.showShort(R.string.connect_failed);
        }
        LoadingDialog.hideDialog();
    }

    @Override
    protected void onStop() {
        BleManager.getInstance().cancelScan();
        super.onStop();
    }
}