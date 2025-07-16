package com.subei.tools.SubeiAjax;


import com.subei.subei_tools.common.SubeiReturnMessage;

public interface SubeiAjaxCallback {

    void onSuccess(SubeiReturnMessage result);

    void onFail(SubeiReturnMessage result);
}
