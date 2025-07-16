package com.subei.subei_ui.IotUI.UtilsSwitch;

import com.subei.subei_tools.common.SubeiReturnMessage;

public interface CallbackUI {

    void onStart();
    void onStartOk(SubeiReturnMessage ret);

    void onEnd();
    void onEndOk(SubeiReturnMessage ret);

    void onInfo(String info);
    void onErr(String err);

}
