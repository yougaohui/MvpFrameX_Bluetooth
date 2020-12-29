package me.mvp.demo.ui.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.blankj.utilcode.util.StringUtils;
import com.clj.fastble.data.BleDevice;

import java.util.Collections;
import java.util.List;

import me.mvp.demo.R;

/**
 * Created by gaohui.you on 2019/12/20 0020
 * Email:839939978@qq.com
 */
public class BleDeviceListAdapter extends RecyclerView.Adapter<BleDeviceListAdapter.BleListListHolder> {

    private Context mContext;

    private List<BleDevice> mBleDeviceList;

    public BleDeviceListAdapter(Context context, List<BleDevice> bleDeviceList) {
        mContext = context;
        mBleDeviceList = bleDeviceList;
    }

    @NonNull
    @Override
    public BleListListHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new BleListListHolder(LayoutInflater.from(mContext).inflate(R.layout.item_ble_device, null));
    }

    @Override
    public void onBindViewHolder(@NonNull BleListListHolder holder, int position) {
        BleDevice bleDevice = mBleDeviceList.get(position);
        holder.tvDevicename.setText(StringUtils.isEmpty(bleDevice.getName()) ? "N/A" : bleDevice.getName());
        holder.tvMac.setText(bleDevice.getMac());
        holder.tvRrsi.setText(bleDevice.getRssi() + "");
        holder.itemView.setOnClickListener(v -> {
            if (mOnItemClickListener != null) {
                mOnItemClickListener.onItemClick(bleDevice, position);
            }
        });
    }

    @Override
    public int getItemCount() {
        return mBleDeviceList == null ? 0 : mBleDeviceList.size();
    }

    public class BleListListHolder extends RecyclerView.ViewHolder {

        private TextView tvDevicename;
        private TextView tvMac;
        private TextView tvRrsi;

        public BleListListHolder(@NonNull View itemView) {
            super(itemView);
            tvDevicename = itemView.findViewById(R.id.tv_devicename);
            tvMac = itemView.findViewById(R.id.tv_mac);
            tvRrsi = itemView.findViewById(R.id.tv_rrsi);
        }
    }

    public List<BleDevice> getBleDeviceList() {
        return mBleDeviceList;
    }

    public void addAllDevices(List<BleDevice> devices) {
        mBleDeviceList.clear();
        mBleDeviceList.addAll(devices);
        notifyDataSetChanged();
    }

    public interface OnItemClickListener{
        void onItemClick(BleDevice device,int position);
    }

    OnItemClickListener mOnItemClickListener;

    public void setOnItemClickListener(OnItemClickListener listener){
        mOnItemClickListener = listener;
    }

    public void addDevice(BleDevice bleDevice) {
        removeDevice(bleDevice);
        mBleDeviceList.add(bleDevice);
        Collections.sort(mBleDeviceList, (o1, o2) -> o1.getRssi() <= o2.getRssi() ? 1 : -1);
    }

    public void removeDevice(BleDevice bleDevice) {
        for (int i = 0; i < mBleDeviceList.size(); i++) {
            BleDevice device = mBleDeviceList.get(i);
            if (bleDevice.getKey().equals(device.getKey())) {
                mBleDeviceList.remove(i);
            }
        }
    }

    public void clear() {
        mBleDeviceList.clear();
    }
}
