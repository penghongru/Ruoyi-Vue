package com.subei.tools.SubeiDb.base;

import java.util.ArrayList;
import java.util.List;

public class FieldDto {
    private String fieldName;
    private String fieldValue;

    public FieldDto(String _fieldName, String _fieldJoin, String _fieldValue) {
        if (!_fieldValue.equals("")) {
            fieldName = " and " + _fieldName + _fieldJoin + "? ";
            fieldValue = _fieldValue;
        }
    }

    public static String GetFieldParam(List<FieldDto> fieldDTOS) {
        String param = "";
        for (FieldDto fieldDTO : fieldDTOS) {
            if (fieldDTO.fieldName != null) {
                param += fieldDTO.fieldName;
            }
        }
        return param;
    }

    public static String[] GetFieldValues(List<FieldDto> fieldDTOS) {
        List<String> values = new ArrayList<>();
        for (FieldDto fieldDTO : fieldDTOS) {
            if (fieldDTO.fieldName != null) {
                values.add(fieldDTO.fieldValue);
            }
        }
        return values.toArray(new String[values.size()]);
    }

    public static String GetLimit(int pageIndex, int pageSize) {
        if (pageIndex > 0) pageIndex = (pageIndex - 1) * pageSize;
        pageSize = pageIndex + pageSize;
        return " limit " + pageIndex + "," + pageSize;
    }
}
