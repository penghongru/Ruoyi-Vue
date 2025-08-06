package com.ruoyi.framework.config;

import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.JsonUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.MethodParameter;
import org.springframework.http.MediaType;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.server.ServerHttpRequest;
import org.springframework.http.server.ServerHttpResponse;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseBodyAdvice;

import java.util.Map;

/**
 * 首页统计接口响应处理器
 * 专门用于清理首页统计接口返回数据中的类型信息，避免@type字段泄露
 *
 * @author system
 */
@ControllerAdvice
public class JsonResponseAdvice implements ResponseBodyAdvice<Object> {

    private static final Logger log = LoggerFactory.getLogger(JsonResponseAdvice.class);

    @Override
    public boolean supports(MethodParameter returnType, Class<? extends HttpMessageConverter<?>> converterType) {
        // 只处理返回AjaxResult的接口
        if (!AjaxResult.class.isAssignableFrom(returnType.getParameterType())) {
            return false;
        }

        // 只处理首页统计相关的接口
        String className = returnType.getDeclaringClass().getName();
        return className.contains("IndexController") || className.contains("statistic");
    }
    
    @Override
    public Object beforeBodyWrite(Object body, MethodParameter returnType, MediaType selectedContentType,
                                  Class<? extends HttpMessageConverter<?>> selectedConverterType,
                                  ServerHttpRequest request, ServerHttpResponse response) {
        
        if (body instanceof AjaxResult) {
            AjaxResult ajaxResult = (AjaxResult) body;
            
            try {
                // 检查data字段是否包含类型信息
                Object data = ajaxResult.get("data");
                if (data instanceof Map) {
                    @SuppressWarnings("unchecked")
                    Map<String, Object> dataMap = (Map<String, Object>) data;
                    
                    // 检查是否包含@type字段
                    if (containsTypeInfo(dataMap)) {
                        log.debug("检测到返回数据包含类型信息，正在清理: {}", request.getURI());
                        
                        // 清理类型信息
                        Map<String, Object> cleanData = JsonUtils.cleanMapTypeInfo(dataMap);
                        ajaxResult.put("data", cleanData);
                    }
                }
                
            } catch (Exception e) {
                log.warn("清理响应数据类型信息时发生错误: {}", e.getMessage());
                // 发生错误时不影响正常响应
            }
        }
        
        return body;
    }
    
    /**
     * 检查Map是否包含类型信息
     */
    private boolean containsTypeInfo(Map<String, Object> map) {
        if (map == null) {
            return false;
        }
        
        // 检查顶层是否包含@type
        if (map.containsKey("@type")) {
            return true;
        }
        
        // 递归检查嵌套的Map
        for (Object value : map.values()) {
            if (value instanceof Map) {
                @SuppressWarnings("unchecked")
                Map<String, Object> nestedMap = (Map<String, Object>) value;
                if (containsTypeInfo(nestedMap)) {
                    return true;
                }
            }
        }
        
        return false;
    }
}
