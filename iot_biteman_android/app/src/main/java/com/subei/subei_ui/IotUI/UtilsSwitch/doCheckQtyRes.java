package com.subei.subei_ui.IotUI.UtilsSwitch;

public class doCheckQtyRes {
    public boolean Status;
    public double qtyReal=0;
    public String Info;

    public static doCheckQtyRes GetCheckQtyFinish(double qty, String info) {
        doCheckQtyRes doCheckQtyRes = new doCheckQtyRes();
        doCheckQtyRes.Status = true;
        doCheckQtyRes.Info = info;
        doCheckQtyRes.qtyReal = qty;
        return doCheckQtyRes;
    }

    public static doCheckQtyRes GetCheckQtyDoing(double qty,String info) {
        doCheckQtyRes doCheckQtyRes = new doCheckQtyRes();
        doCheckQtyRes.Status = false;
        doCheckQtyRes.Info = info;
        doCheckQtyRes.qtyReal = qty;
        return doCheckQtyRes;
    }
}
