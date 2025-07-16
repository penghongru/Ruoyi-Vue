package com.subei.bt.ui.common;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import com.subei.tools.SubeiAjax.SubeiAjaxCallback;
import com.subei.bt.api.SubeiAjaxMember;
import com.subei.subei_tools.common.SubeiReturnMessage;
import com.subei.bt.base.BaseActivity;
import com.subei.bt.R;
import com.subei.subei_tools.common.SubeiCommon;

public class MemberLoginActivity extends BaseActivity {

    EditText et_account, et_password;
    Button btn_login,btn_close;

    @Override
    protected void afterRequestPermission(int requestCode, boolean isAllGranted) {

    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.common_activity_common_login);

        et_account = findViewById(R.id.et_account);
        et_password = findViewById(R.id.et_password);

        btn_login = findViewById(R.id.btn_login);
        btn_login.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String memberTel = et_account.getText().toString().trim();
                String memberPwd = et_password.getText().toString().trim();

                if (memberTel.equals("") || memberTel.length() != 11) {
                    SubeiCommon.Toast(MemberLoginActivity.this, "请输入11位手机号");
                    return;
                }

                if (memberPwd.equals("") || memberPwd.length() < 6) {
                    SubeiCommon.Toast(MemberLoginActivity.this, "请输入至少6位的密码");
                    return;
                }

                SubeiAjaxMember.MemberLogin(memberTel, memberPwd, new SubeiAjaxCallback() {
                    @Override
                    public void onSuccess(SubeiReturnMessage result) {

                        SubeiCommon.Toast(MemberLoginActivity.this, "登录成功");

                        Intent intent = new Intent();
                        Bundle bundle = new Bundle();
                        bundle.putString("status", "ok");
                        bundle.putString("memberId", result.Info);
                        intent.putExtras(bundle);
                        setResult(RESULT_OK, intent);
                        finish();

                    }

                    @Override
                    public void onFail(SubeiReturnMessage result) {
                        SubeiCommon.Toast(MemberLoginActivity.this, result.Info);
                    }
                });


            }
        });

        btn_close = findViewById(R.id.btn_close);
        btn_close.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });


    }

}
