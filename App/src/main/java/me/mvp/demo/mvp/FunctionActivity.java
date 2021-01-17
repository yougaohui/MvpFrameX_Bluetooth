package me.mvp.demo.mvp;


import android.os.Bundle;
import android.view.View;
import android.widget.EditText;

import androidx.annotation.Nullable;

import butterknife.BindView;
import me.mvp.demo.R;
import me.mvp.demo.bluetooth.BluetoothMessage;
import me.mvp.demo.bluetooth.BluetoothMsgSender;
import me.mvp.demo.yoyo.YoYoBluetoothMessageSender;
import me.mvp.demo.yoyo.YoYoBlutoothConnection;
import me.mvp.frame.base.BaseActivity;
import me.mvp.frame.frame.IPresenter;

public class FunctionActivity extends BaseActivity {

    @BindView(R.id.edt_content)
    EditText mEdtContent;

    @Nullable
    @Override
    public IPresenter obtainPresenter() {
        return null;
    }

    @Override
    public int getLayoutId() {
        return R.layout.activity_function;
    }

    @Override
    public void create(@Nullable Bundle savedInstanceState) {

    }

    public void onClickTest1(View view) {
        String content = mEdtContent.getText().toString();
        YoYoBluetoothMessageSender.getInstance().putMessage(new BluetoothMessage(content.getBytes(),"aaaaaaaaaa"));
    }
}