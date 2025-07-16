package com.subei.bt.data.EntityIot;

import android.content.Context;

import com.subei.IotApplication;
import com.subei.subei_ui.IotUI.Entity.EntityField;
import com.subei.bt.data.sqlite.SubeiSqliteDeviceTapField;
import com.subei.subei_tools.common.SubeiReturnMessage;

import java.util.ArrayList;
import java.util.List;

public class DeviceTapField implements Cloneable {

    @EntityField(code = "", name = "ID", value = "", unit = "")
    public long id = 0;
    @EntityField(code = "", name = "TapId", value = "", unit = "")
    public long TapId = 0;
    @EntityField(code = "", name = "deviceTypeId", value = "", unit = "")
    public long TypeId = 0;
    @EntityField(code = "", name = "字段id", value = "", unit = "")
    public long TypeFieldId = 0;
    @EntityField(code = "", name = "字段编号", value = "", unit = "")
    public String Code;
    @EntityField(code = "", name = "关联编号", value = "", unit = "")
    public String CodeLink;
    @EntityField(code = "", name = "字段名称", value = "", unit = "")
    public String Name;
    @EntityField(code = "", name = "单位", value = "", unit = "")
    public String Unit;
    @EntityField(code = "", name = "读取系数", value = "", unit = "")
    public double Rate;
    @EntityField(code = "", name = "读取加数", value = "", unit = "")
    public double RateAdd;
    @EntityField(code = "", name = "读取位置", value = "", unit = "")
    public int Start;
    @EntityField(code = "", name = "读取长度", value = "", unit = "")
    public int Length;
    @EntityField(code = "", name = "读取值方式", value = "", unit = "")
    public boolean ValueFlag;
    @EntityField(code = "", name = "读取值类型", value = "", unit = "")
    public String ValueType;
    @EntityField(code = "", name = "读取值", value = "", unit = "")
    public String Value = "";
    @EntityField(code = "", name = "读取值序号", value = "", unit = "")
    public int ValueSeqno;
    @EntityField(code = "", name = "读取值选项", value = "", unit = "")
    public String ValueOption;
    @EntityField(code = "", name = "是否小端", value = "", unit = "")
    public boolean IsHave;
    @EntityField(code = "", name = "是否设置值", value = "", unit = "")
    public boolean IsSetting;
    @EntityField(code = "", name = "是否图表", value = "", unit = "")
    public boolean IsChart;
    @EntityField(code = "", name = "是否显示", value = "", unit = "")
    public boolean IsShow;
    @EntityField(code = "", name = "是否组态", value = "", unit = "")
    public boolean IsShowMaster;
    @EntityField(code = "", name = "读取值类型", value = "", unit = "")
    public boolean Flag;
    @EntityField(code = "", name = "读取值排序", value = "", unit = "")
    public int AtSeqno;
    @EntityField(code = "", name = "读取值序号", value = "", unit = "")
    public int AtReadIndex;


    @EntityField(code = "", name = "报警开关", value = "", unit = "")
    public int WarnFlag = 0;
    @EntityField(code = "", name = "1级报警", value = "", unit = "")
    public String WarnLevel1 = "";
    @EntityField(code = "", name = "2级报警", value = "", unit = "")
    public String WarnLevel2 = "";
    @EntityField(code = "", name = "3级报警", value = "", unit = "")
    public String WarnLevel3 = "";

    public transient List<_Option> ValueOptions = new ArrayList<>();

    ////////////////////////////////////////////////////////////////////////////

    public DeviceTapField(int seqno, String code, String name, String unit, int hexStart, int hexLength, double hexValueRate, String hexValueType, String hexValueOption, int warnFlag, String warnLevel1, String warnLevel2, String warnLevel3) {
        TapId = 0;
        AtSeqno = (seqno);
        Code = (code);
        Name = (name);
        Start = (hexStart);
        Length = (hexLength);
        Rate = (hexValueRate);
        Unit = (unit);
        ValueType = (hexValueType);
        ValueOption = (hexValueOption);
        ValueOptions = _Option.GetOptions(hexValueOption);
        WarnFlag = warnFlag;
        WarnLevel1 = warnLevel1;
        WarnLevel2 = warnLevel2;
        WarnLevel3 = warnLevel3;
    }


    public DeviceTapField() {

    }

    public DeviceTapField clone() {
        try {
            return (DeviceTapField) super.clone();
        } catch (CloneNotSupportedException e) {
            e.printStackTrace();
            return this;
        }
    }


    ////////////////////////////////////////////////////////////////////////////

    //region 数据库操作

    //保存设置
    public static SubeiReturnMessage Save(Context context, DeviceTapField row) {
        SubeiSqliteDeviceTapField sqliteDeviceTapField = new SubeiSqliteDeviceTapField(IotApplication.mContext);
        sqliteDeviceTapField.AddOrUpdate(row);
        return SubeiReturnMessage.GetInfoOk("");
    }

    //保存设置
    public static SubeiReturnMessage Save(Context context, List<DeviceTapField> rows) {
        SubeiSqliteDeviceTapField sqliteDeviceTapField = new SubeiSqliteDeviceTapField(IotApplication.mContext);
        sqliteDeviceTapField.AddOrUpdate(rows);
        return SubeiReturnMessage.GetInfoOk("");
    }

    //删除
    public static void deleteBatchByTapId(int TapId) {
        SubeiSqliteDeviceTapField sqliteDeviceTapField = new SubeiSqliteDeviceTapField(IotApplication.mContext);
        sqliteDeviceTapField.deleteBatchByWhereStr(" TapId=" + TapId + " ");
    }

    //删除
    public static void deleteAll() {
        SubeiSqliteDeviceTapField sqliteDeviceTapField = new SubeiSqliteDeviceTapField(IotApplication.mContext);
        sqliteDeviceTapField.deleteAll();
    }

    //获得数据
    public static List<DeviceTapField> GetRows() {
        SubeiSqliteDeviceTapField sqliteDeviceTapField = new SubeiSqliteDeviceTapField(IotApplication.mContext);
        List<DeviceTapField> rows = sqliteDeviceTapField.GetRows(DeviceTapField.class);
        for (DeviceTapField row : rows) {
            row.ValueOptions = _Option.GetOptions(row.ValueOption);
        }
        return rows;
    }

    //获得数据
    public static List<DeviceTapField> GetRows(int tapId) {
        SubeiSqliteDeviceTapField sqliteDeviceTapField = new SubeiSqliteDeviceTapField(IotApplication.mContext);
        List<DeviceTapField> rows = sqliteDeviceTapField.GetRows(DeviceTapField.class, 100, 0, " TapId=" + tapId + " ", "");
        for (DeviceTapField row : rows) {
            row.ValueOptions = _Option.GetOptions(row.ValueOption);
        }
        return rows;
    }

    //endregion
}
