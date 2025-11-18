package com.subei.bt.api.entity.Input;

import java.util.ArrayList;
import java.util.List;

public class InputDeviceInfoSetting {

    /// <summary>
    /// 任务明细
    /// </summary>
    public class Item {
        public String ParamCode = "";
        public String ParamValue = "";
    }

    public String SettingName = "";

    public List<Item> SettingItems = new ArrayList<>();


}
