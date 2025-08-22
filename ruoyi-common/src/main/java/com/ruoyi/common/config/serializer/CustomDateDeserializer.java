package com.ruoyi.common.config.serializer;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.ruoyi.common.utils.DateUtils;
import org.apache.commons.lang3.StringUtils;

import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * 自定义日期反序列化器
 * 支持多种日期格式的反序列化
 * 
 * @author ruoyi
 */
public class CustomDateDeserializer extends JsonDeserializer<Date> {
    
    private static final String[] DATE_PATTERNS = {
        "yyyy-MM-dd HH:mm:ss",
        "yyyy-MM-dd",
        "yyyy/MM/dd HH:mm:ss",
        "yyyy/MM/dd",
        "yyyy.MM.dd HH:mm:ss",
        "yyyy.MM.dd",
        "yyyyMMddHHmmss",
        "yyyyMMdd"
    };

    @Override
    public Date deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        String dateString = jsonParser.getText();
        
        if (StringUtils.isBlank(dateString)) {
            return null;
        }
        
        // 首先尝试使用DateUtils.parseDate方法
        Date date = DateUtils.parseDate(dateString);
        if (date != null) {
            return date;
        }
        
        // 如果DateUtils.parseDate失败，尝试使用预定义的格式
        for (String pattern : DATE_PATTERNS) {
            try {
                SimpleDateFormat sdf = new SimpleDateFormat(pattern);
                return sdf.parse(dateString);
            } catch (ParseException e) {
                // 继续尝试下一个格式
            }
        }
        
        // 如果所有格式都失败，尝试解析为时间戳
        try {
            long timestamp = Long.parseLong(dateString);
            return new Date(timestamp);
        } catch (NumberFormatException e) {
            // 忽略
        }
        
        throw new IOException("无法解析日期字符串: " + dateString);
    }
}
