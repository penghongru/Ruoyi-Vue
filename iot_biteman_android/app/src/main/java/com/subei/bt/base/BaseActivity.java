package com.subei.bt.base;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import com.subei.bt.ui.common.MemberPwdActivity;
import com.subei.subei_ui.Activity.ActivityLauncher;

import java.io.FileInputStream;


public abstract class BaseActivity extends AppCompatActivity {


    protected String formName = "";

    //region 权限检查

    /**
     * 权限检查
     *
     * @param neededPermissions 需要的权限
     * @return 是否全部被允许
     */
    protected boolean checkPermissions(String[] neededPermissions) {
        if (neededPermissions == null || neededPermissions.length == 0) {
            return true;
        }
        boolean allGranted = true;
        for (String neededPermission : neededPermissions) {
            allGranted &= ContextCompat.checkSelfPermission(this, neededPermission) == PackageManager.PERMISSION_GRANTED;
        }
        return allGranted;
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        boolean isAllGranted = true;
        for (int grantResult : grantResults) {
            isAllGranted &= (grantResult == PackageManager.PERMISSION_GRANTED);
        }
        afterRequestPermission(requestCode, isAllGranted);
    }

    /**
     * 请求权限的回调
     *
     * @param requestCode  请求码
     * @param isAllGranted 是否全部被同意
     */
    protected abstract void afterRequestPermission(int requestCode, boolean isAllGranted);

    //隐藏虚拟按键void
    private void getNavigationInit() {

        Window window = getWindow();
        window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);

        WindowManager.LayoutParams params = getWindow().getAttributes();
        params.systemUiVisibility = View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION | View.SYSTEM_UI_FLAG_IMMERSIVE;
        window.setAttributes(params);

        View rootView = getWindow().getDecorView().getRootView();
        rootView.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public boolean onTouch(View v, MotionEvent event) {
                if (event.getAction() == MotionEvent.ACTION_DOWN) {
                    View focusedView = getCurrentFocus();
                    if (focusedView instanceof EditText) {
                        InputMethodManager imm = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
                        imm.hideSoftInputFromWindow(focusedView.getWindowToken(), 0);
                    }
                }
                return false;
            }
        });
    }

    protected BitmapDrawable GetPhotoBitmap(String Path) {
        try {
            FileInputStream fs = new FileInputStream(Path);
            Bitmap bitmap = BitmapFactory.decodeStream(fs);
            return new BitmapDrawable(bitmap);
        } catch (Exception ex) {
            return null;
        }
    }

    //endregion

    //region 页面操作

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        getNavigationInit();

        handler = new Handler(Looper.getMainLooper());
        maxLight = GetLightness(this);

    }

    @Override
    protected void onPause() {
        super.onPause();
        stopSleepTask();
    }

    @Override
    protected void onResume() {
        super.onResume();
        startSleepTask();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
    }

    @Override

    public boolean dispatchTouchEvent(MotionEvent ev) {
        if (currentLight == 1) {
            startSleepTask();
        }
        return super.dispatchTouchEvent(ev);
    }

    @Override
    public boolean onTouchEvent(MotionEvent event) {

        if (event.getPointerCount() >= 2) {
            Log.i("两个按钮同时按", "获得两点的坐标，此时禁止点击事件传递");
            return true;
        }
        return false;
    }

    //endregion

    //region 休眠任务


    //最大的屏幕亮度
    float maxLight;

    //当前的亮度
    float currentLight;

    //用来控制屏幕亮度
    Handler handler;

    //延时时间
    long DenyTime = 30 * 60 * 1000L;

    //设置亮度
    void SetLight(Activity context, int light) {

        currentLight = light;
        WindowManager.LayoutParams localLayoutParams = context.getWindow().getAttributes();
        localLayoutParams.screenBrightness = (light / 255.0F);
        context.getWindow().setAttributes(localLayoutParams);
    }

    //获取亮度
    float GetLightness(Activity context) {
        WindowManager.LayoutParams localLayoutParams = context.getWindow().getAttributes();
        float light = localLayoutParams.screenBrightness;
        return light;
    }

    //休眠任务开启
    void startSleepTask() {
//        SetLight(this, (int) maxLight);
//        handler.removeCallbacks(sleepWindowTask);
//        handler.postDelayed(sleepWindowTask, DenyTime);
    }

    //休眠任务结束
    void stopSleepTask() {
        handler.removeCallbacks(sleepWindowTask);
    }

    //休眠任务
    Runnable sleepWindowTask = new Runnable() {
        @Override
        public void run() {

            SetLight(BaseActivity.this, 1);
            if (!formName.equals("密码管理")) {
                ActivityLauncher.init(BaseActivity.this).startActivityForResult(MemberPwdActivity.class, new ActivityLauncher.Callback() {
                    @Override
                    public void onActivityResult(int resultCode, Intent data) {
                    }
                });
            }
        }

    };

    //endregion

}
