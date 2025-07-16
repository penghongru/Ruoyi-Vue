package com.subei.bt.ui.deviceBt.data.DeviceUtils;

import com.subei.bt.ui.deviceBt.MainActivity;
import com.subei.bt.ui.deviceBt.fragment.FragmentHome2Data;
import com.subei.bt.ui.deviceBt.fragment.FragmentMenu;
import com.subei.subei_tools.commonDate.SubeiDateUtils;

import java.util.Date;

public class TaskDeviceAuto {

    static String TAG = "自动任务";

    MainActivity mainActivity;
    FragmentMenu fragmentMenu;
    FragmentHome2Data fragmentHome2Hand;

    public Date taskDate = SubeiDateUtils.getNow();

    public int errCount = 0;

    public TaskDeviceAuto(MainActivity MainActivity, FragmentMenu FragmentMenu, FragmentHome2Data FragmentHome2Hand) {
        mainActivity = MainActivity;
        fragmentMenu = FragmentMenu;
        fragmentHome2Hand = FragmentHome2Hand;
    }


}
