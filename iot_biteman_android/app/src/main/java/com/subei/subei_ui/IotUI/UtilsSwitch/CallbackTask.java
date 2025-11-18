package com.subei.subei_ui.IotUI.UtilsSwitch;

import com.subei.tools.common.SubeiReturnMessage;

public interface CallbackTask {
    void onStep(double qty);

    void onEndOk(SubeiReturnMessage ret);
}
