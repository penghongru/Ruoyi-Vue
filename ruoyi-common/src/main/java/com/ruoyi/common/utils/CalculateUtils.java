package com.ruoyi.common.utils;

import org.apache.commons.jexl3.JexlBuilder;
import org.apache.commons.jexl3.JexlEngine;

import java.util.Map;


public class CalculateUtils {


    public static Object calculate(String formula, Map<String,Object> params) {
        String expression = formula;
        JexlEngine jexlEngine = new JexlBuilder().create();
        for (Map.Entry<String, Object> entry : params.entrySet()) {
            expression = expression.replaceAll(entry.getKey(), String.valueOf(entry.getValue()));
        }
        return jexlEngine.createExpression(expression).evaluate(null);
    }

}
