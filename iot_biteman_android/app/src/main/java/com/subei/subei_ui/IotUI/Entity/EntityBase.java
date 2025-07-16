package com.subei.subei_ui.IotUI.Entity;

import com.subei.subei_tools.common.SubeiCommon;
import com.subei.subei_tools.common.SubeiCommonJson;

import java.lang.reflect.Field;
import java.util.List;

public class EntityBase {

    public String toJson() {
        return SubeiCommonJson.getJson(this);
    }

    public <T> T forJson(Class<T> tClass, String json) {
        return SubeiCommonJson.fromJson(json, tClass);
    }

    ///////////////////////////////////////////////////////////////////

    public List<EntityData> GetFields() {
        return UtilsAnnotation.GetFields(this);
    }


    public void SetFields(Object name, Object val) {
        UtilsAnnotation.SetFields(this, name, val);
    }

    ///////////////////////////////////////////////////////////////////////

    public EntityData GetFieldSwitch(String code) {
        return GetFieldSwitch(this, code);
    }

    public void SetFieldsSwitch(int no, boolean status) {
        SetFieldsSwitch(this, no, status);
    }

    public static EntityData GetFieldSwitch(Object o, String code) {
        EntityData entityField = new EntityData();
        Field[] fields = o.getClass().getDeclaredFields();
        for (Field field : fields) {
            if (field.getName().equals(code)) {
                EntityField _field = (EntityField) field.getAnnotation(EntityField.class);
                try {
                    entityField.code = field.getName();
                    entityField.name = _field.name();
                    entityField.order = _field.order();
                    entityField.unit = _field.unit();
                    entityField.type = _field.type();
                    entityField.value = field.get(o).toString();
                    //开关
                    entityField.switchNo = _field.switchNo();
                    entityField.switchFlag = _field.switchFlag();
                    entityField.switchType = _field.switchType();
                } catch (Exception ex) {
                }
                break;
            }
        }
        return entityField;
    }

    public static EntityData GetFieldSwitch(Object o, int switchNo) {
        EntityData entityField = new EntityData();
        Field[] fields = o.getClass().getDeclaredFields();
        for (Field field : fields) {
            EntityField _field = (EntityField) field.getAnnotation(EntityField.class);
            try {
                entityField.code = field.getName();
                entityField.name = _field.name();
                entityField.order = _field.order();
                entityField.unit = _field.unit();
                entityField.type = _field.type();
                entityField.value = field.get(o).toString();
                //开关
                entityField.switchNo = _field.switchNo();
                entityField.switchFlag = _field.switchFlag();
                entityField.switchType = _field.switchType();
                //
                if (entityField.switchNo == switchNo) {
                    break;
                }
            } catch (Exception ex) {
            }
        }
        return entityField;
    }

    public static void SetFieldsSwitch(Object o, int no, boolean status) {
        EntityData entityData = GetFieldSwitch(o, no);
        if (entityData != null) {
            UtilsAnnotation.SetFields(o, entityData.code, status ? 1 : 0);
        }
    }
}
