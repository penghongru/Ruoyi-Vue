package com.subei.bt.ui.common;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import com.subei.bt.R;
import com.subei.bt.base.BaseActivity;
import com.subei.subei_tools.common.SubeiCommon;
import com.subei.subei_ui.IotUI.SubeiUiUtils;
import com.subei.bt.data.SubeiDeviceInfo;

public class MemberPwdActivity extends BaseActivity {

    EditText et_password;
    Button btnOk;

    @Override
    protected void afterRequestPermission(int requestCode, boolean isAllGranted) {

    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.common_activity_common_pwd);

        formName="密码管理";

        et_password = findViewById(R.id.et_password);
        SubeiUiUtils.SetEditTextKeyword(et_password);

        btnOk = findViewById(R.id.btnOk);
        btnOk.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String memberPwd = et_password.getText().toString().trim();
                if (!memberPwd.equals(SubeiDeviceInfo.getInstance().deviceInfoBase.DevicePwd)) {
                    SubeiCommon.Toast(MemberPwdActivity.this, "密码不正确");
                    return;
                }

                finish();

            }
        });

    }

}
