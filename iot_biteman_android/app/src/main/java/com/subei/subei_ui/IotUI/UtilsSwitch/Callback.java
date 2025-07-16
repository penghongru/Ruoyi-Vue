package com.subei.subei_ui.IotUI.UtilsSwitch;

import com.subei.subei_tools.common.SubeiReturnMessage;

public interface Callback {

    //执行开始
    SubeiReturnMessage onStartInit();

    //执行开始
    void onStart();

    //执行开始成功
    void onStartOk(int settingTime, double settingQty);

    //执行开始到位
    int onStartOkFinish(int settingTime, double settingQty);

    //执行结束
    int onEndInit();

    //执行结束
    void onEnd();

    void onEndOk();

    //检查执行
    doCheckQtyRes onDoCheckQty(double qtyCheck);

    //检查执行
    void onDoStep(long sec);

}
