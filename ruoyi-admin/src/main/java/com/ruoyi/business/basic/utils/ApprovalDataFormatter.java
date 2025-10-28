package com.ruoyi.business.basic.utils;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ruoyi.business.basic.domain.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/**
 * 审批数据格式化工具类
 * 
 * @author hongru
 * @date 2025-01-14
 */
public class ApprovalDataFormatter {
    
    private static final Logger log = LoggerFactory.getLogger(ApprovalDataFormatter.class);
    private static final ObjectMapper objectMapper = new ObjectMapper();
    
    /**
     * 格式化产值记录审批数据
     * 格式参考前端：记录编号: ${code}\n客户名称: ${customerName}\n产值: ${productionValue}元\n记录日期: ${recordDay}
     */
    public static String formatProductionRecordData(BsProductionRecord record) {
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("记录编号: ").append(record.getCode()).append("\n");
            sb.append("客户名称: ").append(record.getCustomerName()).append("\n");
            sb.append("产值: ").append(record.getProductionValue()).append("元").append("\n");
            sb.append("记录日期: ").append(formatDate(record.getRecordDay()));

            return sb.toString();
        } catch (Exception e) {
            log.error("格式化产值记录审批数据失败", e);
            return "数据格式化失败";
        }
    }
    
    /**
     * 格式化物料损耗审批数据
     * 格式参考前端：损耗编号: ${code}\n物料名称: ${materialName}\n损耗数量: ${lossQuantity}个\n单价: ${price}元\n损耗原因: ${lossReason}\n记录日期: ${recordDay}
     */
    public static String formatMaterialCostData(BsMaterialCostRecord record) {
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("损耗编号: ").append(record.getCode()).append("\n");
            sb.append("物料名称: ").append(record.getName()).append("\n");
            sb.append("损耗数量: ").append(record.getCount()).append("个").append("\n");
            sb.append("损耗原因: ").append(record.getReason()).append("\n");
            sb.append("记录日期: ").append(formatDate(record.getDay()));

            return sb.toString();
        } catch (Exception e) {
            log.error("格式化物料损耗审批数据失败", e);
            return "数据格式化失败";
        }
    }
    
    /**
     * 格式化设备停机审批数据
     * 格式参考前端：停机编号: ${code}\n设备型号: ${deviceName}\n停机时长: ${downtimeHours}小时\n开始时间: ${startTime}\n结束时间: ${endTime}
     */
    public static String formatDeviceStopData(BsDeviceStopRecord record) {
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("停机编号: ").append(record.getCode()).append("\n");
            sb.append("设备型号: ").append(record.getDeviceName()).append("\n");
            if (record.getStartTime() != null && record.getEndTime() != null) {
                long duration = (record.getEndTime().getTime() - record.getStartTime().getTime()) / (1000 * 60 * 60);
                sb.append("停机时长: ").append(duration).append("小时").append("\n");
            }
            sb.append("开始时间: ").append(formatDateTime(record.getStartTime())).append("\n");
            sb.append("结束时间: ").append(formatDateTime(record.getEndTime()));

            return sb.toString();
        } catch (Exception e) {
            log.error("格式化设备停机审批数据失败", e);
            return "数据格式化失败";
        }
    }
    
    /**
     * 格式化电耗审批数据
     * 格式参考前端：记录编号: ${code}\n客户名称: ${deviceName}\n电耗量: ${powerConsumption}kWh\n记录日期: ${recordDay}
     */
    public static String formatElectricityCostData(BsElectricityCost record) {
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("记录编号: ").append(record.getCode()).append("\n");
            sb.append("客户名称: ").append(record.getCustomerName()).append("\n");
            sb.append("电耗量: ").append(record.getValue()).append("kWh").append("\n");
            sb.append("记录日期: ").append(formatDate(record.getRecordDay()));

            return sb.toString();
        } catch (Exception e) {
            log.error("格式化电耗审批数据失败", e);
            return "数据格式化失败";
        }
    }
    
    /**
     * 格式化水耗审批数据
     * 格式参考前端：记录编号: ${code}\n客户名称: ${deviceName}\n水耗量: ${waterConsumption}m³\n记录日期: ${recordDay}
     */
    public static String formatWaterCostData(BsWaterCost record) {
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("记录编号: ").append(record.getCode()).append("\n");
            sb.append("客户名称: ").append(record.getCustomerName()).append("\n");
            sb.append("水耗量: ").append(record.getValue()).append("m³").append("\n");
            sb.append("记录日期: ").append(formatDate(record.getRecordDay()));

            return sb.toString();
        } catch (Exception e) {
            log.error("格式化水耗审批数据失败", e);
            return "数据格式化失败";
        }
    }
    
    /**
     * 格式化维修单派工审批数据
     * 格式参考：维修单号: ${code}\n故障单号: ${faultBillCode}\n派工对象: ${dispatchTarget}\n维修人员: ${repairEngineerName}\n派工费用: ${repairAmount}元\n派工时间: ${dispatchTime}
     */
    public static String formatRepairBillDispatchData(Object repairBill) {
        try {
            StringBuilder sb = new StringBuilder();

            // 使用反射获取维修单字段值
            Class<?> clazz = repairBill.getClass();

            // 维修单号
            String code = getFieldValue(repairBill, "code", String.class);
            sb.append("维修单号: ").append(code != null ? code : "").append("\n");

            // 故障单号
            String faultBillCode = getFieldValue(repairBill, "faultBillCode", String.class);
            sb.append("故障单号: ").append(faultBillCode != null ? faultBillCode : "").append("\n");

            // 派工对象
            String billType = getFieldValue(repairBill, "billType", String.class);
            String dispatchTarget = "tenant".equals(billType) ? "客户员工" : "贝腾";
            sb.append("派工对象: ").append(dispatchTarget).append("\n");

            // 维修人员
            String repairEngineerName = getFieldValue(repairBill, "repairEngineerName", String.class);
            sb.append("维修人员: ").append(repairEngineerName != null ? repairEngineerName : "").append("\n");

            // 派工费用
            Object repairAmount = getFieldValue(repairBill, "repairAmount", Object.class);
            sb.append("派工费用: ").append(repairAmount != null ? repairAmount : "0").append("元").append("\n");

            // 派工时间
            sb.append("派工时间: ").append(formatDateTime(new Date()));

            return sb.toString();
        } catch (Exception e) {
            log.error("格式化维修单派工审批数据失败", e);
            return "数据格式化失败";
        }
    }

    /**
     * 格式化FQC不良记录审批数据
     * 格式参考：记录编号: ${code}\n客户名称: ${customerName}\n记录日期: ${recordDay}
     */
    public static String formatFqcRecordData(BsFqcRecord record) {
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("记录编号: ").append(record.getCode()).append("\n");
            sb.append("客户名称: ").append(record.getCustomerName()).append("\n");
            sb.append("记录日期: ").append(formatDate(record.getRecordDay()));

            return sb.toString();
        } catch (Exception e) {
            log.error("格式化FQC不良记录审批数据失败", e);
            return "数据格式化失败";
        }
    }

    /**
     * 格式化通用审批数据
     */
    public static String formatGenericData(Object record, String recordType) {
        try {
            Map<String, Object> data = new HashMap<>();
            data.put("recordType", recordType);
            data.put("recordData", record);
            data.put("formatTime", System.currentTimeMillis());

            return objectMapper.writeValueAsString(data);
        } catch (Exception e) {
            log.error("格式化通用审批数据失败", e);
            return "{}";
        }
    }

    /**
     * 通过反射获取字段值
     */
    @SuppressWarnings("unchecked")
    private static <T> T getFieldValue(Object obj, String fieldName, Class<T> returnType) {
        try {
            Class<?> clazz = obj.getClass();

            // 尝试通过getter方法获取
            String getterName = "get" + fieldName.substring(0, 1).toUpperCase() + fieldName.substring(1);
            try {
                java.lang.reflect.Method getter = clazz.getMethod(getterName);
                Object value = getter.invoke(obj);
                return returnType.cast(value);
            } catch (Exception e) {
                // getter方法不存在，尝试直接访问字段
            }

            // 尝试直接访问字段
            try {
                java.lang.reflect.Field field = clazz.getDeclaredField(fieldName);
                field.setAccessible(true);
                Object value = field.get(obj);
                return returnType.cast(value);
            } catch (Exception e) {
                // 字段不存在
            }

            return null;
        } catch (Exception e) {
            log.warn("获取字段值失败: {}.{}", obj.getClass().getSimpleName(), fieldName);
            return null;
        }
    }

    /**
     * 格式化日期 (yyyy-MM-dd)
     */
    private static String formatDate(Date date) {
        if (date == null) {
            return "";
        }
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        return sdf.format(date);
    }

    /**
     * 格式化日期时间 (yyyy-MM-dd HH:mm:ss)
     */
    private static String formatDateTime(Date date) {
        if (date == null) {
            return "";
        }
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        return sdf.format(date);
    }
}
