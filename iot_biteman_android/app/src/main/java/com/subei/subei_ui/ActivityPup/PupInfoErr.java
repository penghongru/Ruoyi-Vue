package com.subei.subei_ui.ActivityPup;

import android.content.Context;
import android.content.DialogInterface;

import androidx.appcompat.app.AlertDialog;

/**
 * 数字键盘封装类
 */
public class PupInfoErr {


    public PupInfoErr(Context context, String info) {

        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle("错语提示");
        builder.setMessage(info);
        builder.setCancelable(true);            //点击对话框以外的区域是否让对话框消失

        //设置正面按钮
        builder.setPositiveButton("确定", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
            }
        });

        builder.show();

    }


}
