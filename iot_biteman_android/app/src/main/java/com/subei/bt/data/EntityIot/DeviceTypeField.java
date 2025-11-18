package com.subei.bt.data.EntityIot;

import com.subei.subei_ui.IotUI.Entity.EntityField;

import java.util.List;

public class DeviceTypeField implements Cloneable {

    @EntityField(code = "", name = "ID", value = "", unit = "")
    public long id;
    @EntityField(code = "", name = "deviceTypeId", value = "", unit = "")
    public long deviceTypeId;
    @EntityField(code = "", name = "字段id", value = "", unit = "")
    public long deviceTypeFieldId;
    @EntityField(code = "", name = "字段编号", value = "", unit = "")
    public String deviceTypeFieldCode;
    @EntityField(code = "", name = "字段名称", value = "", unit = "")
    public String deviceTypeFieldName;
    @EntityField(code = "", name = "单位", value = "", unit = "")
    public String deviceTypeFieldUnit;
    @EntityField(code = "", name = "读取系数", value = "", unit = "")
    public double deviceTypeFieldRate;
    @EntityField(code = "", name = "读取加数", value = "", unit = "")
    public double deviceTypeFieldRateAdd;
    @EntityField(code = "", name = "读取位置", value = "", unit = "")
    public int deviceTypeFieldStart;
    @EntityField(code = "", name = "读取长度", value = "", unit = "")
    public int deviceTypeFieldLength;
    @EntityField(code = "", name = "读取值方式", value = "", unit = "")
    public boolean deviceTypeFieldValueFlag;
    @EntityField(code = "", name = "读取值类型", value = "", unit = "")
    public String deviceTypeFieldValueType;
    @EntityField(code = "", name = "读取值", value = "", unit = "")
    public String deviceTypeFieldValue = "";
    @EntityField(code = "", name = "读取值序号", value = "", unit = "")
    public int deviceTypeFieldValueSeqno;
    @EntityField(code = "", name = "读取值选项", value = "", unit = "")
    public String deviceTypeFieldValueOption;
    @EntityField(code = "", name = "是否保存", value = "", unit = "")
    public boolean deviceTypeFieldIsHave;
    @EntityField(code = "", name = "是否设置值", value = "", unit = "")
    public boolean deviceTypeFieldIsSetting;
    @EntityField(code = "", name = "读取值类型", value = "", unit = "")
    public boolean deviceTypeFieldFlag;
    @EntityField(code = "", name = "读取值排序", value = "", unit = "")
    public int deviceTypeAtSeqno;
    @EntityField(code = "", name = "读取值序号", value = "", unit = "")
    public int deviceTypeAtReadIndex;
    @EntityField(code = "", name = "报警开关", value = "", unit = "")
    public boolean productFieldWarnFlag;
    @EntityField(code = "", name = "1级报警", value = "", unit = "")
    public String productFieldWarnLevel1;
    @EntityField(code = "", name = "2级报警", value = "", unit = "")
    public String productFieldWarnLevel2;
    @EntityField(code = "", name = "3级报警", value = "", unit = "")
    public String productFieldWarnLevel3;


    ////////////////////////////////////////////////////////////////////////////

    public DeviceTypeField(int seqno, String code, String name, String unit, int hexStart, int hexLength, double hexValueRate, double hexValueRateAdd,String hexValueType) {
        deviceTypeAtSeqno = (seqno);
        deviceTypeFieldCode = (code);
        deviceTypeFieldName = (name);
        deviceTypeFieldStart = (hexStart);
        deviceTypeFieldLength = (hexLength);
        deviceTypeFieldRate = (hexValueRate);
        deviceTypeFieldRateAdd = (hexValueRateAdd);
        deviceTypeFieldUnit = (unit);
        deviceTypeFieldValueType = (hexValueType);
    }

    public DeviceTypeField() {

    }

    public DeviceTypeField clone() {
        try {
            return (DeviceTypeField) super.clone();
        } catch (CloneNotSupportedException e) {
            e.printStackTrace();
            return this;
        }
    }

}
