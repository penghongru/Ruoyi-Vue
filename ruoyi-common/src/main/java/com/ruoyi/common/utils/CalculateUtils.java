package com.ruoyi.common.utils;

import com.ruoyi.common.exception.ServiceException;
import org.apache.commons.jexl3.JexlBuilder;
import org.apache.commons.jexl3.JexlEngine;
import org.apache.commons.jexl3.MapContext;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import java.util.Optional;


public class CalculateUtils {


    public static Object calculate(String formula, Map<String, String> params) {
        if (params == null || params.isEmpty()) {
            throw new ServiceException("参数为空");
        }
        if (Optional.of(params).map(Map::values).orElse(new ArrayList<>())
                .stream()
                .anyMatch(StringUtils::isEmpty)) {
            throw new ServiceException("参数不全");
        }
        String expression = formula;
        JexlEngine jexlEngine = new JexlBuilder().create();
        for (Map.Entry<String, String> entry : params.entrySet()) {
            expression = expression.replaceAll(transPattern(entry.getKey()), entry.getValue());
        }
        return jexlEngine.createExpression(expression).evaluate(new MapContext());
    }


    public static String transPattern(String param) {
        return param.replaceAll("\\(", "[(]").replaceAll("\\)", "[)]");
    }

}
