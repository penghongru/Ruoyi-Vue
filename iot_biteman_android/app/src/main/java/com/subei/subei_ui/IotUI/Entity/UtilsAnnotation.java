package com.subei.subei_ui.IotUI.Entity;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class UtilsAnnotation {
    /**
     * 获取本类及其父类的字段属性
     *
     * @param clazz 当前类对象
     * @return 字段数组
     */
    public static Field[] getAllFields(Class<?> clazz) {
        List<Field> fieldList = new ArrayList<>();
        while (clazz != null) {
            fieldList.addAll(0, new ArrayList<>(Arrays.asList(clazz.getDeclaredFields())));
            clazz = clazz.getSuperclass();
        }
        Field[] fields = new Field[fieldList.size()];
        return fieldList.toArray(fields);
    }

    public static List<EntityData> GetFields(Object o) {

        String tapNo = "00";
        String tapName = "主控";

        EntityClass entityClass = (EntityClass) o.getClass().getAnnotation(EntityClass.class);
        if (entityClass != null) {
            tapNo = entityClass.code();
            tapName = entityClass.name();
        }

        List<EntityData> entityFields = new ArrayList<>();
        Field[] fields = UtilsAnnotation.getAllFields(o.getClass());
        for (Field field : fields) {
            try {
                EntityField _field = (EntityField) field.getAnnotation(EntityField.class);
                if (!_field.isShow() || _field.name().equals("") || field.getName().equals("")) {
                    continue;
                }
                EntityData entityField = new EntityData();
                entityField.tapNo = tapNo;
                entityField.tapName = tapName;
                entityField.group = _field.group();
                entityField.code = field.getName();
                entityField.name = _field.name();
                entityField.unit = _field.unit();
                entityField.type = _field.type();
                entityField.value = field.get(o).toString();
                entityFields.add(entityField);
            } catch (Exception ex) {
            }
        }
        return entityFields;
    }

    public static void SetFields(Object o, Object name, Object val) {
        Field[] fields = o.getClass().getDeclaredFields();
        for (Field field : fields) {
            EntityField _field = (EntityField) field.getAnnotation(EntityField.class);
            try {
                field.set(name, val);
            } catch (Exception ex) {
            }
            break;
        }
    }
}
