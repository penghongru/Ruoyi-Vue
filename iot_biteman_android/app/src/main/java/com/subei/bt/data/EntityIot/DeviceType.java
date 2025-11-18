package com.subei.bt.data.EntityIot;

import com.subei.subei_ui.IotUI.Entity.EntityField;
import com.subei.bt.data.SubeiDeviceInfo;

import java.util.List;

public class DeviceType implements Cloneable {

    @EntityField(code = "", name = "ID", value = "", unit = "")
    public long id;
    @EntityField(code = "", name = "产品id", value = "", unit = "")
    public long productId;
    @EntityField(code = "", name = "产品名称", value = "", unit = "")
    public String productName;
    @EntityField(code = "", name = "设备分类编号", value = "", unit = "")
    public String deviceTypeNo;
    @EntityField(code = "", name = "设备分类名称", value = "", unit = "")
    public String deviceTypeName;
    @EntityField(code = "", name = "命令内容", value = "", unit = "")
    public String deviceTypeHexRead;
    @EntityField(code = "", name = "命令方式", value = "", unit = "")
    public String deviceTypeHexModbus;
    public List<DeviceTypeField> detail_Fields;

    /////////////////////////////////////////////////////

    public static DeviceType GetDeviceType(String deviceTypeNo) {
        for (DeviceType deviceType : SubeiDeviceInfo.getInstance().deviceTypes) {
            if (deviceType.deviceTypeNo.equals(deviceTypeNo)) {
                return deviceType;
            }
        }
        return null;
    }

}
