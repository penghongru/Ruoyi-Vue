package com.subei.bt.ui;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;

import com.subei.bt.ui.deviceBt.MainActivity;
import com.subei.bt.R;
import com.subei.tools.SubeiTask.UtilSubeiTask;
import com.subei.bt.data.SubeiDeviceInfo;
import com.subei.subei_tools.common.SubeiCommon;
import com.subei.subei_tools.common.SubeiReturnMessage;

public class LoginActivity extends AppCompatActivity {

    Button btn_res,btn_login,btn_resGoback,btn_resClick;
    LinearLayout ll_login,ll_register;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.common_activity_login);

        //加载页面
        addView();
    }

    private  void addView(){
        ll_login = findViewById(R.id.ll_login);
        ll_register = findViewById(R.id.ll_register);

        ll_login.setVisibility(View.VISIBLE);
        ll_register.setVisibility(View.GONE);

        btn_resClick = findViewById(R.id.btn_resClick);
        btn_resClick.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                SubeiCommon.Toast(LoginActivity.this, "注册成功");
            }
        });

        btn_res = findViewById(R.id.btn_res);
        btn_res.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ll_login.setVisibility(View.GONE);
                ll_register.setVisibility(View.VISIBLE);
            }
        });

        btn_resGoback = findViewById(R.id.btn_resGoback);
        btn_resGoback.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ll_login.setVisibility(View.VISIBLE);
                ll_register.setVisibility(View.GONE);
            }
        });

        btn_login = findViewById(R.id.btn_login);
        btn_login.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                new UtilSubeiTask("").doTask(new UtilSubeiTask.Task() {
                    @Override
                    public SubeiReturnMessage onTask() {

                        SubeiCommon.Toast(LoginActivity.this, "登录成功");

                        SubeiDeviceInfo.getInstance().isLogin = true;
                        Intent intent = new Intent(LoginActivity.this, MainActivity.class);
                        startActivity(intent);

                        return null;
                    }

                    @Override
                    public void onFinish(SubeiReturnMessage result) {

                    }
                });

            }
        });

    }

}