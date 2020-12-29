package me.mvp.demo.ui.widget.dialog;

import android.app.Activity;
import android.content.Context;

import com.afollestad.materialdialogs.MaterialDialog;

import me.mvp.demo.R;

/**
 * Created by gaohui.you on 2019/12/21 0021
 * Email:839939978@qq.com
 */
public class LoadingDialog {
    
    private static MaterialDialog mWaitMaterialDialog;

    public static void showDialog(Context context, int resid,  boolean isCancel) {
        if (context != null) {
            showDialog(context, context.getString(resid), isCancel);
        }
    }

    public static void showDialog(Context context, int resid) {
        if (context != null) {
            showDialog(context, context.getString(resid), false);
        }
    }

    public static void showDialog(Context context, String message) {
        if (context != null) {
            showDialog(context, message,  false);
        }
    }

    public static void showLoadDialog(Context context) {
        if (context != null) {
            showDialog(context, context.getString(R.string.loadding_data), false);
        }
    }

    /**
     * 显示dialog
     *
     * @param context
     * @param message
     */
    public static void showDialog(Context context, String message, boolean isCancel) {
        if ((context instanceof Activity) && !((Activity) context).isDestroyed()) {
            hideDialog();
            mWaitMaterialDialog = new MaterialDialog.Builder(context)
                    .content(message)
                    .progress(true,-1)//等待图标 true=圆形icon false=进度条
                    .canceledOnTouchOutside(isCancel)//点击外部不取消对话框
                    .build();
            mWaitMaterialDialog.show();
        }
    }

    /**
     * 显示状态
     *
     * @return
     */
    public static boolean isShown() {
        if (mWaitMaterialDialog != null && mWaitMaterialDialog.isShowing()) {
            return true;
        }
        return false;
    }

    /**
     * 隐藏dialog
     */
    public static void hideDialog() {
        if (isShown()) {
            mWaitMaterialDialog.dismiss();
            mWaitMaterialDialog = null;
        }
    }
}
