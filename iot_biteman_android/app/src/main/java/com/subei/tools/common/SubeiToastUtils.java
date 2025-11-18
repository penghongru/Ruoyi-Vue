package com.subei.tools.common;

import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.widget.Toast;

import com.subei.IotApplication;

public class SubeiToastUtils {

    private static Toast mToast;
    private static Runnable r = new Runnable() {
        public void run() {
            mToast.cancel();
        }
    };
    private static Handler mHandlerToastCancel = new Handler(IotApplication.mContext.getMainLooper());
    private static Handler mhandlerToastShow = new Handler(IotApplication.mContext.getMainLooper()) {
        @Override
        public void handleMessage(Message message) {

            super.handleMessage(message);
            Bundle bundle = message.getData();
            String msg = bundle.getString("msg");

            if (mToast != null) {
                mToast.setText(msg);
                mToast.setDuration(Toast.LENGTH_LONG);
            } else {
                mToast = Toast.makeText(IotApplication.mContext, msg, Toast.LENGTH_LONG);
            }

            mToast.show();

            mHandlerToastCancel.postDelayed(r, 2000);

        }
    };

    public static void Toast(final String Info) {

        mHandlerToastCancel.removeCallbacks(r);

        new Thread(new Runnable() {
            @Override
            public void run() {

                Message message = new Message();
                Bundle bundle = new Bundle();
                bundle.putString("msg", Info);
                message.setData(bundle);
                mhandlerToastShow.sendMessage(message);

            }
        }).start();

    }

}
