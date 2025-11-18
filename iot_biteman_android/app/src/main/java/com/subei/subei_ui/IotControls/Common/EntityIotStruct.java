package com.subei.subei_ui.IotControls.Common;

import com.subei.subei_ui.IotUI.Entity.EntityData;
import com.subei.subei_ui.IotUI.UtilsSwitch.Callback;
import com.subei.subei_ui.IotUI.UtilsSwitch.Enum.EnumControlsAlign;
import com.subei.subei_ui.IotUI.UtilsSwitch.Enum.EnumControlsType;
import com.subei.subei_ui.IotUI.UtilsSwitch.Enum.EnumSwitchFlag;
import com.subei.subei_ui.IotUI.UtilsSwitch.Enum.EnumSwitchType;

public class EntityIotStruct {
    public Integer Id;
    public String ElemName;
    public String ElemUnit;
    public int ElemLocationX;
    public int ElemLocationY;
    public int ElemWidth;
    public int ElemHeight;
    public int ElemIconSize = 0;
    public EnumControlsAlign ElemAlign = EnumControlsAlign.Center;
    public EnumControlsType ElemType;
    public EnumSwitchFlag ElemSwitchFlag = EnumSwitchFlag.Flag1; //1单继电器 2双继电器
    public EnumSwitchType ElemSwitchType = EnumSwitchType.Normal; //任务名称
    public int ElemSwitchNo;

    public Callback ElemCallback;

    public EntityIotStruct(Integer id, String name, EnumControlsType type,String unit) {
        Id = id;
        ElemName = name;
        ElemUnit = unit;
        ElemType = type;
        ElemLocationX = -1;
        ElemLocationY = -1;
        ElemWidth = -2;
        ElemHeight = -2;
    }

    public EntityIotStruct(Integer id, int width, int height, String name, EnumControlsType type) {
        Id = id;
        ElemName = name;
        ElemType = type;
        ElemLocationX = -1;
        ElemLocationY = -1;
        ElemWidth = width;
        ElemHeight = height;
    }

    public EntityIotStruct(Integer id, String name, EnumControlsType type, int x, int y, int width, int height) {
        Id = id;
        ElemName = name;
        ElemType = type;
        ElemLocationX = x;
        ElemLocationY = y;
        ElemWidth = width;
        ElemHeight = height;
    }

    public EntityIotStruct(Integer id, String name, EnumControlsType type, EnumControlsAlign align, int x, int y, int width, int height) {
        Id = id;
        ElemName = name;
        ElemType = type;
        ElemAlign = align;
        ElemLocationX = x;
        ElemLocationY = y;
        ElemWidth = width;
        ElemHeight = height;
    }

    ////////////////////////////////////////////////////////////////////////////////////

    public EntityIotStruct(Integer id, String name, EnumControlsType type, int x, int y, int width, int height, int switchNo, EnumSwitchFlag switchFlag, EnumSwitchType switchType, Callback callback) {
        Id = id;
        ElemName = name;
        ElemType = type;
        ElemLocationX = x;
        ElemLocationY = y;
        ElemWidth = width;
        ElemHeight = height;
        ElemSwitchFlag = switchFlag;
        ElemSwitchNo = switchNo;
        ElemSwitchType = switchType;
        ElemCallback = callback;
    }

    public EntityIotStruct(Integer id, int iconSize, EntityData entityField, Callback callback) {

        if (entityField == null) return;

        //
        Id = id;
        ElemName = entityField.name;
        ElemType = EnumControlsType.ButtonSwitch;
        ElemLocationX = -1;
        ElemLocationY = -1;
        ElemWidth = -2;
        ElemHeight = -2;
        ElemIconSize = iconSize;
        //
        ElemSwitchNo = entityField.switchNo;
        ElemSwitchFlag = entityField.switchFlag;
        ElemSwitchType = entityField.switchType;
        ElemCallback = callback;
    }

    public EntityIotStruct(Integer id, int width, int height, int iconSize, EntityData entityField, Callback callback) {

        if (entityField == null) return;

        //
        Id = id;
        ElemName = entityField.name;
        ElemType = EnumControlsType.ButtonSwitch;
        ElemLocationX = -1;
        ElemLocationY = -1;
        ElemWidth = width;
        ElemHeight = height;
        ElemIconSize = iconSize;
        //
        ElemSwitchNo = entityField.switchNo;
        ElemSwitchFlag = entityField.switchFlag;
        ElemSwitchType = entityField.switchType;
        ElemCallback = callback;
    }

    public EntityIotStruct(Integer id, int x, int y, int width, int height, int iconSize, EntityData entityField, Callback callback) {

        if (entityField == null) return;

        //
        Id = id;
        ElemName = entityField.name;
        ElemType = EnumControlsType.ButtonSwitch;
        ElemLocationX = x;
        ElemLocationY = y;
        ElemWidth = width;
        ElemIconSize = iconSize;
        ElemHeight = height;
        //
        ElemSwitchNo = entityField.switchNo;
        ElemSwitchFlag = entityField.switchFlag;
        ElemSwitchType = entityField.switchType;
        ElemCallback = callback;
    }

    public EntityIotStruct(Integer id, int x, int y, int width, int height, int iconSize, EnumControlsType type, EntityData entityField, Callback callback) {

        if (entityField == null) return;

        //
        Id = id;
        ElemName = entityField.name;
        ElemType = type;
        ElemLocationX = x;
        ElemLocationY = y;
        ElemIconSize = iconSize;
        ElemWidth = width;
        ElemHeight = height;
        //
        ElemSwitchNo = entityField.switchNo;
        ElemSwitchFlag = entityField.switchFlag;
        ElemSwitchType = entityField.switchType;
        ElemCallback = callback;
    }
}
