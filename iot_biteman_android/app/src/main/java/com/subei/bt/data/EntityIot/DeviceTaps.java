package com.subei.bt.data.EntityIot;


import android.content.Context;
import android.util.Log;

import com.subei.IotApplication;
import com.subei.subei_tools.common.SubeiCommonJson;
import com.subei.subei_tools.commonDate.SubeiDateUtils;
import com.subei.subei_ui.IotUI.Entity.EntityField;
import com.subei.bt.data.Enum.EnumDeviceStatus;
import com.subei.bt.data.SubeiDeviceInfo;
import com.subei.bt.data.sqlite.SubeiSqliteDeviceTap;
import com.subei.subei_tools.common.SubeiCommon;
import com.subei.subei_tools.common.SubeiConvert;
import com.subei.subei_tools.common.SubeiReturnMessage;

import java.util.ArrayList;
import java.util.List;

public class DeviceTaps implements Cloneable {

    public static class Item {

        //region 属性定义

        @EntityField(code = "", name = "ID", value = "", unit = "")
        public int ID = 0;
        @EntityField(code = "", name = "设备编号", value = "", unit = "")
        public String DeviceID = "";
        @EntityField(code = "", name = "设备编号", value = "", unit = "")
        public String DeviceNo = "";
        @EntityField(code = "", name = "客户编号", value = "", unit = "")
        public String DeviceNoCustom = "";

        @EntityField(code = "", name = "设备名称", value = "", unit = "")
        public String DeviceName = "";
        @EntityField(code = "", name = "关联设备编号", value = "", unit = "")
        public String DeviceNoLink = "";
        @EntityField(code = "", name = "设备序号", value = "", unit = "")
        public int DeviceSeqno = 0;
        @EntityField(code = "", name = "设备分组", value = "", unit = "")
        public String DeviceGroup = "";
        @EntityField(code = "", name = "设备类型编号", value = "", unit = "")
        public String DeviceType = "";
        @EntityField(code = "", name = "设备类型名称", value = "", unit = "")
        public String DeviceTypeName = "";
        @EntityField(code = "", name = "设备网关", value = "", unit = "")
        public String DeviceGatway = "";
        @EntityField(code = "", name = "设备485站号", value = "", unit = "")
        public String DeviceGatway485No = "01";
        @EntityField(code = "", name = "设备Hex", value = "", unit = "")
        public String DeviceHex = "";
        @EntityField(code = "", name = "设备HexRx", value = "", unit = "")
        public String DeviceHexRx = "";
        @EntityField(code = "", name = "设备状态", value = "", unit = "")
        public String DeviceStatus = "";
        @EntityField(code = "", name = "设备状态", value = "", unit = "")
        public String DeviceStatusName = "";
        @EntityField(code = "", name = "设备状态描述", value = "", unit = "")
        public String DeviceStatusErr = "";
        @EntityField(code = "", name = "设备报警描述", value = "", unit = "")
        public String DeviceWarnIntro = "";
        @EntityField(code = "", name = "设备读取时间", value = "", unit = "")
        public String DeviceDateRead = "";

        ////////////////////////////////////////////////////

        @EntityField(code = "", name = "布局的X", value = "", unit = "")
        public int DeviceLayoutX = 0;

        @EntityField(code = "", name = "布局的Y", value = "", unit = "")
        public int DeviceLayoutY = 0;

        @EntityField(code = "", name = "布局参数", value = "", unit = "")
        public String DeviceLayoutParam = "";

        ////////////////////////////////////////////////////

        public List<String> detail_hexs = new ArrayList<>();
        public List<DeviceTapField> detail_Fields = new ArrayList<>();
        public _LayoutParam detail_LayoutParams = new _LayoutParam();

        //endregion

        //region 基本方法

        public Item() {
        }

        public Item(int deviceSeqno, String deviceNo, String deviceNoCustom, String deviceName, String deviceNoLink, String deviceType, String deviceGatwayNo, String deviceGatway485No, String deviceHex, String deviceLayoutParam) {
            if (deviceLayoutParam == null) deviceLayoutParam = "";
            ID = 0;
            DeviceNo = deviceNo;
            DeviceNoCustom = deviceNoCustom;
            DeviceName = deviceName;
            DeviceNoLink = deviceNoLink;
            DeviceSeqno = deviceSeqno;
            DeviceType = deviceType;
            DeviceStatus = EnumDeviceStatus.Status0offLine.getName();
            DeviceLayoutX = 0;
            DeviceLayoutY = 0;
            DeviceGatway = deviceGatwayNo;
            DeviceGatway485No = deviceGatway485No;
            DeviceHex = deviceHex;
            DeviceHexRx = "";
            DeviceLayoutParam = deviceLayoutParam;
            detail_LayoutParams = deviceLayoutParam.equals("") ? new _LayoutParam() : SubeiCommonJson.fromJson(deviceLayoutParam, _LayoutParam.class);
            detail_hexs = GetDeviceHexs(deviceHex);
            detail_Fields = new ArrayList<>();
        }

        public Item(int deviceSeqno, String deviceId, String deviceNo, String deviceNoCustom, String deviceName, String deviceNoLink, String deviceType, String deviceGatwayNo, String deviceGatway485No, String deviceHex, String deviceLayoutParam, int deviceLayoutX, int deviceLayoutY) {
            ID = 0;
            DeviceID = deviceId;
            DeviceNo = deviceNo;
            DeviceNoCustom = deviceNoCustom;
            DeviceName = deviceName;
            DeviceNoLink = deviceNoLink;
            DeviceSeqno = deviceSeqno;
            DeviceType = deviceType;
            DeviceStatus = EnumDeviceStatus.Status0offLine.getName();
            DeviceLayoutX = deviceLayoutX;
            DeviceLayoutY = deviceLayoutY;
            DeviceGatway = deviceGatwayNo;
            DeviceGatway485No = deviceGatway485No;
            DeviceHex = deviceHex;
            DeviceHexRx = "";
            DeviceLayoutParam = deviceLayoutParam;
            detail_LayoutParams = deviceLayoutParam.equals("") ? new _LayoutParam() : SubeiCommonJson.fromJson(deviceLayoutParam, _LayoutParam.class);
            detail_hexs = GetDeviceHexs(deviceHex);
            detail_Fields = new ArrayList<>();
        }

        public Item(int deviceSeqno, String deviceNo, String deviceNoCustom, String deviceName, String deviceNoLink, String deviceType, String deviceGatwayNo, int deviceLayoutX, int deviceLayoutY, String deviceLayoutParam, List<String> deviceHexs, List<DeviceTapField> deviceFields) {
            ID = 0;
            DeviceNo = deviceNo;
            DeviceNoCustom = deviceNoCustom;
            DeviceName = deviceName;
            DeviceNoLink = deviceNoLink;
            DeviceSeqno = deviceSeqno;
            DeviceType = deviceType;
            DeviceStatus = EnumDeviceStatus.Status0offLine.getName();
            DeviceLayoutX = deviceLayoutX;
            DeviceLayoutY = deviceLayoutY;
            DeviceGatway = deviceGatwayNo;
            DeviceHex = String.join(",", deviceHexs);
            DeviceHexRx = "";
            detail_LayoutParams = deviceLayoutParam.equals("") ? new _LayoutParam() : SubeiCommonJson.fromJson(deviceLayoutParam, _LayoutParam.class);
            detail_hexs = deviceHexs;
            detail_Fields = deviceFields;
        }

        public List<String> GetDeviceHexs(String hexs) {
            String[] strs = hexs.replace("|", ",").split(",");
            List<String> hexList = new ArrayList<>();
            for (String str : strs) {
                if (!str.equals("")) hexList.add(str);
            }
            return hexList;
        }

        public _LayoutParam GetLayoutParam(String deviceLayoutParam) {
            try {
                _LayoutParam layoutParam = SubeiCommonJson.fromJson(deviceLayoutParam, _LayoutParam.class);
                if (layoutParam == null) layoutParam = new _LayoutParam();
                return layoutParam;
            } catch (Exception ex) {
                return new _LayoutParam();
            }
        }

        public DeviceTapField getFieldByCode(String code) {
            for (DeviceTapField field : detail_Fields) {
                if (field.Code.equals(code)) {
                    return field;
                }
            }
            return null;
        }

        public DeviceTapField getFieldByName(String fieldName) {
            for (DeviceTapField field : detail_Fields) {
                if (field.Name.equals(fieldName)) {
                    return field;
                }
            }
            return null;
        }

        public List<DeviceTapField> getFieldLinks() {
            List<DeviceTapField> fieldsLink = new ArrayList<>();
            for (DeviceTapField field : detail_Fields) {
                if (field.CodeLink != null && !field.CodeLink.equals("")) {
                    fieldsLink.add(field);
                }
            }
            return fieldsLink;
        }

        public void UpdateField(String hex, List<DeviceTapField> fields) {
            hex = hex.replace("|", ",");
            Log.d("数据差异", DeviceType + "---" + hex + "【" + DeviceHex + "】");
            DeviceHex = hex;
            detail_hexs = GetDeviceHexs(hex);
            detail_Fields = fields;
        }

        public void UpdateHexRx(List<String> hexs) {
            DeviceHexRx = String.join(",", hexs);
        }

        public void UpdateField(int seqno, String hex) {

            //010328B05D40CDDE733EB528724081000484957FBF3D6292A24890B54A41C8A04F3F32000000000E15431DBD8E

            DeviceDateRead = SubeiDateUtils.getStringDate();
            DeviceStatus = EnumDeviceStatus.Status2Run.getName();
            DeviceStatusErr = "正常";
            detail_Fields = _Hex.GetHexFields(seqno, hex, detail_Fields);
        }

        public void UpdateLayout(int deviceLayoutX, int deviceLayoutY, String deviceLayoutParam) {
            DeviceLayoutX = deviceLayoutX;
            DeviceLayoutY = deviceLayoutY;
            DeviceLayoutParam = deviceLayoutParam;
            detail_LayoutParams = SubeiCommonJson.fromJson(deviceLayoutParam, _LayoutParam.class);
        }

        public void UpdateStstus(EnumDeviceStatus status) {
            DeviceStatus = status.getName();
        }

        public void UpdateStstusErr(String err) {
            DeviceStatus = EnumDeviceStatus.Status3Err.getName();
            DeviceStatusErr = err;
        }

        //endregion
    }

    public List<Item> Rows = new ArrayList<>();

    //获得数据
    public DeviceTaps.Item GetRow(String deviceNo) {
        for (DeviceTaps.Item row : Rows) {
            if (row.DeviceNo.equals(deviceNo)) {
                return row;
            }
        }
        return null;
    }

    //region 数据库操作

    //保存设置
    public static SubeiReturnMessage Save(Context context, DeviceTaps.Item row) {
        SubeiSqliteDeviceTap subeiSqliteDeviceTap = new SubeiSqliteDeviceTap(context);
        subeiSqliteDeviceTap.AddOrUpdate(row);
        return SubeiReturnMessage.GetInfoOk("");
    }

    //保存设置
    public static SubeiReturnMessage Save(Context context, List<DeviceTaps.Item> rows) {
        SubeiSqliteDeviceTap subeiSqliteDeviceTap = new SubeiSqliteDeviceTap(context);
        subeiSqliteDeviceTap.AddOrUpdate(rows);
        return SubeiReturnMessage.GetInfoOk("");
    }

    //保存设置
    public static void delete(int id) {
        SubeiSqliteDeviceTap subeiSqliteDeviceTap = new SubeiSqliteDeviceTap(IotApplication.mContext);
        subeiSqliteDeviceTap.delete(id);
    }

    //保存设置
    public static void deleteAll() {
        SubeiSqliteDeviceTap subeiSqliteDeviceTap = new SubeiSqliteDeviceTap(IotApplication.mContext);
        subeiSqliteDeviceTap.deleteAll();
    }

    //获得数据
    public static List<DeviceTaps.Item> GetRows() {

        SubeiDeviceInfo.getInstance().deviceAT.Rows = new ArrayList<>();

        //////////////////////////////////////////////

        SubeiSqliteDeviceTap subeiSqliteDeviceTap = new SubeiSqliteDeviceTap(IotApplication.mContext);
        List<DeviceTaps.Item> rows = subeiSqliteDeviceTap.GetRows(DeviceTaps.Item.class, 100, 0, "  ", " DeviceSeqno ");

        for (DeviceTaps.Item row : rows) {

            ////////////////////////////////////////
            row.detail_hexs = row.GetDeviceHexs(row.DeviceHex);
            row.detail_LayoutParams = row.GetLayoutParam(row.DeviceLayoutParam);
            row.detail_Fields = DeviceTapField.GetRows(row.ID);

            if (row.detail_Fields.size() == 0) {
                row.detail_Fields = RootDevice.GetFields(row.DeviceType);
            }

            for (DeviceTapField rowField : row.detail_Fields) {
                rowField.ValueOptions = _Option.GetOptions(rowField.ValueOption);
            }

            ////////////////////////////////////////
            SubeiDeviceInfo.getInstance().deviceGatways.Add(row.DeviceGatway, row.DeviceGatway);
            for (int j = 0; j < row.detail_hexs.size(); j++) {
                SubeiDeviceInfo.getInstance().deviceAT.Add(row.DeviceGatway, row.DeviceNo, row.DeviceName, row.DeviceType, j + 1, row.detail_hexs.get(j));
            }

        }
        return rows;
    }

    //endregion

    //region 主页的数据

    //空压机
    public String GetLayoutDevice1Status() {
        String status = EnumDeviceStatus.Status1Fee.getName();
        for (DeviceTaps.Item row : Rows) {
            if (row.DeviceType.startsWith("K001")) {
                if (row.DeviceStatus.equals(EnumDeviceStatus.Status2Run.getName())) {
                    status = row.DeviceStatus;
                    break;
                }
            }
        }
        return status;
    }

    //干燥机
    public String GetLayoutDevice2Status() {

        List<String> ss = new ArrayList<>();
        for (DeviceTaps.Item row : Rows) {
            if (row.DeviceType.startsWith("A001")) {
                for (DeviceTapField field : row.detail_Fields) {
                    if (field.Code.equals("A001012")) {
                        if (!ss.contains(field.Value)) ss.add(field.Value);
                        return field.Value;
                    }
                }
                break;
            }
        }

        String info = EnumDeviceStatus.Status2Run.getName();
        if (ss.contains(EnumDeviceStatus.Status2Run.getName())) return info;
        if (ss.contains(EnumDeviceStatus.Status1Fee.getName())) return info;
        return EnumDeviceStatus.Status3Err.getName();
    }

    ///////////////////////////////////////////////////////////////////////

    //获得干燥机平均工作压力
    public double GetDevice2Pressure() {

        int count = 0;
        double qty = 0;

        for (DeviceTaps.Item row : Rows) {
            if (row.DeviceType.startsWith("A001")) {
                DeviceTapField field = row.getFieldByName("工作压力");
                if (field != null) {
                    count++;
                    qty += SubeiConvert.convertStringToDouble(field.Value, 0);
                }
            }
        }

        return count == 0 ? 0 : qty / count;
    }

    //获得干燥机平均工作压力露点
    public double GetDevice2DewPoint() {

        int count = 0;
        double qty = 0;

        for (DeviceTaps.Item row : Rows) {
            if (row.DeviceType.startsWith("A001")) {
                DeviceTapField field = row.getFieldByName("压力露点");
                if (field != null) {
                    count++;
                    qty += SubeiConvert.convertStringToDouble(field.Value, 0);
                }
            }
        }

        return count == 0 ? 0 : qty / count;
    }

    //获得空压机总流量
    public double GetDeviceTotalFlow() {

        int count = 0;
        double qty = 0;

        for (DeviceTaps.Item row : Rows) {
            if (row.DeviceType.startsWith("A001")) {
                DeviceTapField field = row.getFieldByName("累计流量");
                if (field != null) {
                    count++;
                    qty += SubeiConvert.convertStringToDouble(field.Value, 0);
                }
            }
        }

        return count == 0 ? 0 : qty / count;

    }

    //获得空压机总电耗
    public double GetDeviceTotalElec() {

        double qty = 0;

        for (DeviceTaps.Item row : Rows) {
            if (row.DeviceType.startsWith("D003")) {
                DeviceTapField field = row.getFieldByName("当前总有功电能");
                if (field != null) {
                    qty += SubeiConvert.convertStringToDouble(field.Value, 0);
                }
            }
        }

        return qty;

    }

    //获得空压机电压
    public double GetDeviceElecV1() {

        int count = 0;
        double qty = 0;

        for (DeviceTaps.Item row : Rows) {
            if (row.DeviceName.contains("电表") && row.DeviceName.contains("寿力")) {

                DeviceTapField fieldA = row.getFieldByName("A相电压");
                DeviceTapField fieldB = row.getFieldByName("B相电压");
                DeviceTapField fieldC = row.getFieldByName("C相电压");

                if (fieldA != null) {
                    count++;
                    qty += SubeiConvert.convertStringToDouble(fieldA.Value, 0);
                }

                if (fieldB != null) {
                    count++;
                    qty += SubeiConvert.convertStringToDouble(fieldB.Value, 0);
                }

                if (fieldC != null) {
                    count++;
                    qty += SubeiConvert.convertStringToDouble(fieldC.Value, 0);
                }

                break;
            }
        }

        qty = count == 0 ? qty : qty / count;
        return qty;

    }

    //endregion

}
