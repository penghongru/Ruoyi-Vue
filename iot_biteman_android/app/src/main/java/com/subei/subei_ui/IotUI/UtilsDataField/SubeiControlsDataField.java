package com.subei.subei_ui.IotUI.UtilsDataField;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.subei.bt.R;
import com.subei.subei_ui.IotControls.Common.EntityIotStruct;

public class SubeiControlsDataField extends LinearLayout {

    public static String TAG = "数据控件";
    private Context mContext;
    private View mView;
    private TextView txtFieldName, txtFieldValue, txtFieldUnit;
    //布局配置
    EntityIotStruct _struct;

    ///////////////////////////////////

    public SubeiControlsDataField(@NonNull Context context) {
        super(context);
        init(context, null);
    }

    public SubeiControlsDataField(@NonNull Context context, EntityIotStruct struct) {
        super(context);

        _struct = struct;
        init(context, null);
    }

    private void init(Context context, AttributeSet attrs) {

        mContext = context;
        LayoutInflater inflater = (LayoutInflater) mContext.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        mView = inflater.inflate(R.layout.common_controls_field, this, true);

        txtFieldName = mView.findViewById(R.id.txtFieldName);
        txtFieldUnit = mView.findViewById(R.id.txtFieldUnit);
        txtFieldValue = mView.findViewById(R.id.txtFieldValue);

        txtFieldName.setText(_struct.ElemName);
        txtFieldUnit.setText(_struct.ElemUnit);
        txtFieldValue.setText("-");
    }

    /////////////////////////////////////////////

    /**
     * 设置属性
     *
     */
    public void setValue(String fieldValue) {
        txtFieldValue.setText(fieldValue);
    }


}
