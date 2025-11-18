package com.subei.subei_ui.Fragment;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;

import androidx.annotation.Nullable;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import com.subei.bt.R;
import com.subei.bt.base.BaseFragment;
import com.subei.bt.data.SubeiDeviceInfo;
import com.subei.tools.SubeiQr.QRCodeUtil;
import com.subei.tools.common.SubeiCommon;

import java.text.SimpleDateFormat;

/**
 * 头部FragmentHeader
 */

public class FragmentQrCode extends BaseFragment {

    //region 初始化
    String BaseUrl_Base = SubeiCommon.HOST + "/?deviceNo=";

    ImageView iv_qrcode;

    String qr_content = "";//二维码内容
    int qr_width;//二维码宽度，高度
    int qr_height;//二维码宽度，高度
    Bitmap qr_bitmap;//生成的二维码

    //endregion

    //region handler

    Handler handler = new Handler() {
        @Override
        public void handleMessage(Message msg) {
            super.handleMessage(msg);

        }
    };

    Handler mMainHandler = new Handler(); //每隔1s循环执行run方法

    //检查任务-每秒
    Runnable r = new Runnable() {
        @Override
        public void run() {

            //获取系统时间
            UpdateUI_Time();

            //每隔1s循环执行run方法
            mMainHandler.post(r);

        }
    };

    public void UpdateUI_Time() {

        SimpleDateFormat format;

    }

    //endregion

    //region 常用操作

    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.common_fragment_qrcode, container, false);
        return view;
    }

    @Override
    public void onAttach(Context context) {
        super.onAttach(context);
    }

    @Override
    public void onViewCreated(View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        iv_qrcode = view.findViewById(R.id.iv_qrcode);

        addQrcode();

        mMainHandler.post(r);//延时1000毫秒

    }

    @Override
    protected int getRootViewResId() {
        return 0;
    }

    //endregion

    //region 二维码信息

    //生成二维码并显示
    private void addQrcode() {

        qr_content = BaseUrl_Base + ""+ SubeiDeviceInfo.getInstance().DeviceImei;
        qr_width = 650;
        qr_height = 650;
        qr_bitmap = QRCodeUtil.createQRCodeBitmap(qr_content, qr_width, qr_height, "UTF-8", "H", "1", Color.BLACK, Color.WHITE, null, 0.2F, null);

        iv_qrcode.setImageBitmap(qr_bitmap);
        Log.d("二维码信息", qr_content);

    }

    //endregion

}
