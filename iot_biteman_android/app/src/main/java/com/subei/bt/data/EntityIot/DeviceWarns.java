package com.subei.bt.data.EntityIot;

import android.content.Context;

import com.subei.IotApplication;
import com.subei.subei_tools.commonDate.SubeiDateUtils;
import com.subei.subei_ui.IotUI.Entity.EntityField;
import com.subei.bt.data.Enum.EnumDeviceWarnStatus;
import com.subei.bt.data.sqlite.SubeiSqliteDeviceWarn;

import java.util.ArrayList;
import java.util.List;


//设备定位
public class DeviceWarns {


    public class Item {
        @EntityField(code = "", name = "ID", value = "", unit = "")
        public int ID = 0;
        @EntityField(code = "", name = "报警时间", value = "", unit = "")
        public String WarnDate = "";
        @EntityField(code = "", name = "报警开始时间", value = "", unit = "")
        public String WarnDateStart = "";
        @EntityField(code = "", name = "报警结束时间", value = "", unit = "")
        public String WarnDateEnd = "";
        @EntityField(code = "", name = "报警状态", value = "", unit = "")
        public int WarnStatus = 1;
        @EntityField(code = "", name = "报警设备类型编号", value = "", unit = "")
        public String WarnDeviceTypeNo = "";
        @EntityField(code = "", name = "报警设备类型名称", value = "", unit = "")
        public String WarnDeviceTypeName = "";
        @EntityField(code = "", name = "报警设备id", value = "", unit = "")
        public int WarnDeviceId = 0;
        @EntityField(code = "", name = "报警设备编号", value = "", unit = "")
        public String WarnDeviceNo = "";
        @EntityField(code = "", name = "报警设备名称", value = "", unit = "")
        public String WarnDeviceName = "";
        @EntityField(code = "", name = "报警编号", value = "", unit = "")
        public String WarnFieldCode = "";
        @EntityField(code = "", name = "报警内容", value = "", unit = "")
        public String WarnFieldName = "";
        @EntityField(code = "", name = "报警值", value = "", unit = "")
        public String WarnFieldValue = "";
        @EntityField(code = "", name = "报警描述", value = "", unit = "")
        public String WarnFieldIntro = "";
    }

    public List<Item> Rows = new ArrayList<>();

    //region 数据库操作

    //添加
    public void Add(Context mContext, DeviceTaps.Item device, DeviceTapField field, String intro) {

        Item o = new Item();
        o.WarnDate = SubeiDateUtils.getStringDate();
        o.WarnDateStart = SubeiDateUtils.getStringDate();
        o.WarnDateEnd = "";
        o.WarnDeviceTypeNo = device.DeviceType;
        o.WarnDeviceTypeName = device.DeviceTypeName;
        o.WarnDeviceId = device.ID;
        o.WarnDeviceNo = device.DeviceNo;
        o.WarnDeviceName = device.DeviceName;
        o.WarnFieldCode = field.Code;
        o.WarnFieldName = field.Name;
        o.WarnFieldValue = field.Value;
        o.WarnFieldIntro = intro;
        o.WarnStatus = EnumDeviceWarnStatus.Status1Start.getIndex();
        Rows.add(o);

        SubeiSqliteDeviceWarn dbHelper = new SubeiSqliteDeviceWarn(mContext);
        dbHelper.AddOrUpdate(o);
    }

    //添加
    public void UpdateEnd(Context mContext, Item o) {
        if (o != null) {
            o.WarnDateEnd = SubeiDateUtils.getStringDate();
            o.WarnStatus = EnumDeviceWarnStatus.Status2End.getIndex();
            SubeiSqliteDeviceWarn dbHelper = new SubeiSqliteDeviceWarn(mContext);
            dbHelper.AddOrUpdate(o);
        }
    }

    //添加
    public void DeleteAll(Context mContext) {
        SubeiSqliteDeviceWarn dbHelper = new SubeiSqliteDeviceWarn(mContext);
        dbHelper.deleteAll();
    }

    //获得数据
    public Item GetWarning(int deviceId, String fieldCode) {
        for (Item item : Rows) {
            if (item.WarnDeviceId == deviceId && item.WarnFieldCode.equals(fieldCode) && item.WarnStatus == EnumDeviceWarnStatus.Status1Start.getIndex()) {
                return item;
            }
        }
        return null;
    }

    //获得数据
    public static List<Item> GetRows() {
        SubeiSqliteDeviceWarn dbHelper = new SubeiSqliteDeviceWarn(IotApplication.mContext);
        List<Item> rows = dbHelper.GetRows(Item.class, 100, 0, "  ", " Id desc ");
        return rows;
    }

    //endregion

}
