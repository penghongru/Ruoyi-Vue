package com.subei.bt.ui.deviceBt.data;

import android.content.Context;

import com.subei.IotApplication;
import com.subei.subei_tools.commonDate.SubeiDateUtils;
import com.subei.subei_ui.IotUI.Entity.EntityBase;
import com.subei.subei_ui.IotUI.Entity.EntityField;
import com.subei.bt.data.sqlite.SubeiSqliteDeviceData;

import java.util.List;

public class SubeiDeviceData extends EntityBase implements Cloneable {


    private volatile static SubeiDeviceData uniqueInstance;

    //采用Double CheckLock(DCL)实现单例
    public static SubeiDeviceData getInstance() {
        if (uniqueInstance == null) {
            synchronized (SubeiDeviceData.class) {
                if (uniqueInstance == null) {
                    uniqueInstance = new SubeiDeviceData();
                    uniqueInstance.Get(IotApplication.mContext);
                }
            }
        }
        return uniqueInstance;
    }

    @EntityField(code = "", name = "ID", value = "", unit = "", type = "")
    public int ID = 0;

    @EntityField(group = "生产周期", code = "", name = "", value = "", unit = "")
    public String DeviceWorkStep = "";

    @EntityField(group = "读取时间", code = "", name = "", value = "", unit = "")
    public String DeviceDateRead = "";

    @EntityField(group = "保存时间", code = "", name = "", value = "", unit = "")
    public String DeviceDateSave = "";


    //////////////////////////////////////////////////////////////////////

    public void Get(Context context) {

        //获取1setting
        SubeiSqliteDeviceData sqliteDeviceData = new SubeiSqliteDeviceData(context, SubeiDeviceData.class);
        List<SubeiDeviceData> rows = sqliteDeviceData.GetRows(SubeiDeviceData.class);
        if (rows.size() > 1) {
            sqliteDeviceData.deleteAll();
        } else if (rows.size() == 1) {
            uniqueInstance = rows.get(0);
        }

        ////////////////////////////////////

    }

    public void Save(Context context) {

        DeviceDateRead = SubeiDateUtils.getStringDate();

        SubeiSqliteDeviceData sqliteDeviceData = new SubeiSqliteDeviceData(context, SubeiDeviceData.class);
        sqliteDeviceData.AddOrUpdate(this);


    }

    //////////////////////////////////////////////////////////////////////


}
