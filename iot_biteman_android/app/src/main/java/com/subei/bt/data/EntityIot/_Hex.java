package com.subei.bt.data.EntityIot;

import com.subei.subei_tools.common.SubeiByteUtil;
import com.subei.subei_tools.common.SubeiConvert;

import java.util.List;

public class _Hex {


    public static List<DeviceTapField> GetHexFields(int seqno, String hex, List<DeviceTapField> fields) {

        //
        for (DeviceTapField field : fields) {
            //
            if (field.AtReadIndex != seqno) {
                continue;
            }
            //
            if (field.Length <= 0) {
                continue;
            }
            //
            if (hex.length() < field.Start + field.Length) {
                continue;
            }
            //
            String hexData = SubeiByteUtil.GetHex(hex, field.Start, field.Length);
            String hexValue = "";
            //
            String valueType = field.ValueType;
            if (valueType == null) continue;
            //
            double valueRate = field.Rate;
            if (valueRate == 0) valueRate = 1;
            if (field.IsHave) hexData = SubeiByteUtil.ConverToLB(hexData, 4);
            //
            if (valueType.equals("int")) {
                int val = SubeiByteUtil.hexStr2int(hexData);
                hexValue = valueRate >= 1 ? (val * valueRate) + "" : SubeiConvert.toQty(val * valueRate, (valueRate + "").length() - 2);
            }
            //
            else if (valueType.equals("int1")) {
                int val = SubeiByteUtil.hexStr2int_Signed(hexData);
                hexValue = valueRate >= 1 ? (val * valueRate) + "" : SubeiConvert.toQty(val * valueRate, (valueRate + "").length() - 2);
            }
            //
            else if (valueType.equals("str2")) {
                hexValue = SubeiByteUtil.hexStrToStr2(hexData) + "";
                if (field.ValueSeqno >= -1) {
                    hexValue = SubeiByteUtil.GetHex(hexValue, hexValue.length() - field.ValueSeqno - 1, 1);
                }
            }
            //
            else if (valueType.equals("text")) {
                hexValue = hexData;
            }
            //
            else if (valueType.equals("float")) {
                hexValue = SubeiConvert.toQty(SubeiByteUtil.hexStr2float(hexData), 3);
            }

            //
            if (field.ValueOptions.size() > 0) {
                hexValue = _Option.GetOptionLabel(field.ValueOptions, hexValue, true);
            }

            field.Value = hexValue;
        }

        return fields;
    }

}
