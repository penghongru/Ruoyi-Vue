package com.ruoyi.common.utils;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONWriter;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Map;

/**
 * JSON工具类
 * 提供统一的JSON序列化和反序列化方法，确保不包含类型信息
 * 
 * @author system
 */
public class JsonUtils {
    
    private static final Logger log = LoggerFactory.getLogger(JsonUtils.class);
    
    private static final ObjectMapper objectMapper = new ObjectMapper();
    
    /**
     * 对象转JSON字符串（使用Jackson，推荐用于API返回）
     * 
     * @param object 对象
     * @return JSON字符串
     */
    public static String toJsonString(Object object) {
        if (object == null) {
            return null;
        }
        
        try {
            return objectMapper.writeValueAsString(object);
        } catch (JsonProcessingException e) {
            log.error("对象转JSON字符串失败: {}", e.getMessage(), e);
            return null;
        }
    }
    
    /**
     * 对象转JSON字符串（使用Fastjson，不包含类型信息）
     * 
     * @param object 对象
     * @return JSON字符串
     */
    public static String toJsonStringByFastjson(Object object) {
        if (object == null) {
            return null;
        }
        
        try {
            // 确保不包含类型信息
            return JSON.toJSONString(object, 
                JSONWriter.Feature.WriteMapNullValue,
                JSONWriter.Feature.WriteNullListAsEmpty,
                JSONWriter.Feature.WriteNullStringAsEmpty);
        } catch (Exception e) {
            log.error("对象转JSON字符串失败: {}", e.getMessage(), e);
            return null;
        }
    }
    
    /**
     * JSON字符串转对象（使用Jackson）
     * 
     * @param jsonString JSON字符串
     * @param clazz 目标类型
     * @param <T> 泛型
     * @return 对象
     */
    public static <T> T parseObject(String jsonString, Class<T> clazz) {
        if (StringUtils.isEmpty(jsonString)) {
            return null;
        }
        
        try {
            return objectMapper.readValue(jsonString, clazz);
        } catch (JsonProcessingException e) {
            log.error("JSON字符串转对象失败: {}", e.getMessage(), e);
            return null;
        }
    }
    
    /**
     * JSON字符串转对象（使用Fastjson）
     * 
     * @param jsonString JSON字符串
     * @param clazz 目标类型
     * @param <T> 泛型
     * @return 对象
     */
    public static <T> T parseObjectByFastjson(String jsonString, Class<T> clazz) {
        if (StringUtils.isEmpty(jsonString)) {
            return null;
        }
        
        try {
            return JSON.parseObject(jsonString, clazz);
        } catch (Exception e) {
            log.error("JSON字符串转对象失败: {}", e.getMessage(), e);
            return null;
        }
    }
    
    /**
     * 清理JSON字符串中的类型信息
     * 
     * @param jsonString 包含类型信息的JSON字符串
     * @return 清理后的JSON字符串
     */
    public static String cleanTypeInfo(String jsonString) {
        if (StringUtils.isEmpty(jsonString)) {
            return jsonString;
        }
        
        try {
            // 先解析为Object，再重新序列化，去除类型信息
            Object obj = JSON.parseObject(jsonString);
            return JSON.toJSONString(obj);
        } catch (Exception e) {
            log.warn("清理JSON类型信息失败，返回原字符串: {}", e.getMessage());
            return jsonString;
        }
    }
    
    /**
     * 清理Map中的类型信息
     * 
     * @param map 可能包含类型信息的Map
     * @return 清理后的Map
     */
    @SuppressWarnings("unchecked")
    public static Map<String, Object> cleanMapTypeInfo(Map<String, Object> map) {
        if (map == null) {
            return null;
        }
        
        try {
            // 通过JSON序列化和反序列化来清理类型信息
            String jsonString = JSON.toJSONString(map);
            return JSON.parseObject(jsonString, Map.class);
        } catch (Exception e) {
            log.warn("清理Map类型信息失败，返回原Map: {}", e.getMessage());
            return map;
        }
    }
    
    /**
     * 检查JSON字符串是否包含类型信息
     * 
     * @param jsonString JSON字符串
     * @return 是否包含类型信息
     */
    public static boolean containsTypeInfo(String jsonString) {
        return StringUtils.isNotEmpty(jsonString) && 
               (jsonString.contains("\"@type\"") || jsonString.contains("'@type'"));
    }
}
