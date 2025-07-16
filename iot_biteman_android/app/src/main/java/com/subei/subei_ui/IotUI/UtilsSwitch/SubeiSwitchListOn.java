package com.subei.subei_ui.IotUI.UtilsSwitch;

import com.subei.subei_tools.common.SubeiCommon;
import com.subei.subei_tools.common.SubeiCommonJson;
import com.subei.subei_tools.commonDate.SubeiDateUtils;
import com.subei.subei_tools.commonDate.UtilsSubeiDate;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class SubeiSwitchListOn {

    public static class SwitchInfo {
        public String SwitchNo = "";
        public String SwitchName = "";
        public String SwitchType = "";
        public boolean SwitchStatus = false;
        public String SwitchDate = SubeiDateUtils.getStringDate();
        public double SwitchTimePlan = 0;
        public double SwitchTimeReal = 0;
        public double SwitchQtyPlan = 0;
        public double SwitchQtyReal = 0;

    }

    //获得开关列表-当前开启的开关
    public List<SwitchInfo> ListSwitchs_On = new ArrayList<>();

    //开关列表添加
    public void SwitchOn(String switchNo, String switchName, String switchType, int time, double qty) {

        for (SwitchInfo switchInfo : ListSwitchs_On) {
            if (switchInfo.SwitchNo.equals(switchNo)) {
                return;
            }
        }

        SwitchInfo switchInfo = new SwitchInfo();
        switchInfo.SwitchNo = switchNo;
        switchInfo.SwitchName = switchName;
        switchInfo.SwitchType = switchType;
        switchInfo.SwitchStatus = true;
        switchInfo.SwitchDate = SubeiDateUtils.getStringDate();
        switchInfo.SwitchQtyPlan = qty;
        switchInfo.SwitchQtyReal = 0;
        switchInfo.SwitchTimePlan = time;
        switchInfo.SwitchTimeReal = 0;
        ListSwitchs_On.add(switchInfo);
    }

    //开关列表更新
    public void SwitchStep(String switchNo, int timePlan, double qtyPlan, double qtyReal) {
        for (SwitchInfo switchInfo : ListSwitchs_On) {
            if (switchInfo.SwitchNo.equals(switchNo)) {
                Date dStart = SubeiDateUtils.strToDateLong(switchInfo.SwitchDate);
                switchInfo.SwitchTimePlan = timePlan;
                switchInfo.SwitchTimeReal = UtilsSubeiDate.GetDateDiff_BySec(dStart, UtilsSubeiDate.getNow());
                switchInfo.SwitchQtyPlan = qtyPlan;
                switchInfo.SwitchQtyReal = qtyReal;
                break;
            }
        }
    }

    //开关列表删除
    public void SwitchOff(String switchNo) {
        for (SwitchInfo switchInfo : ListSwitchs_On) {
            if (switchInfo.SwitchNo.equals(switchNo)) {
                ListSwitchs_On.remove(switchInfo);
                break;
            }
        }
    }

    //开关列表获取
    public String SiwtchGet() {
        return SubeiCommonJson.getJson(ListSwitchs_On);
    }

    //是否有开关运行中
    public boolean SwitchIsRun() {
        return ListSwitchs_On.size() > 0;
    }


}
