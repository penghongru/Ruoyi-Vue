package com.subei.tools.common;

public class SubeiReturnMessage_At {

    public String tx = "";
    public String rx = "";
    public String atName = "";
    public double atTime = 0;
    public String atValue = "";

    public static SubeiReturnMessage_At Get(String Tx, String Rx, String AtName, double AtTime) {
        SubeiReturnMessage_At ret = new SubeiReturnMessage_At();
        ret.tx = Tx;
        ret.rx = Rx;
        ret.atName = AtName;
        ret.atTime = AtTime;
        return ret;
    }

}
