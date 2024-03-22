package com.ruoyi.business.service;

import com.google.common.collect.ImmutableMap;
import com.ruoyi.business.domain.Policy;
import com.ruoyi.common.utils.StringUtils;
import org.apache.commons.collections.MapUtils;

import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public interface IPdfParseService {

    default void parserEnergyCommercialInsurance(String content, Policy policy) {

    };

    void parseCommercialInsurance(String content, Policy policy);

    void parseAccidentInsurance(String content, Policy policy);

    void parseCompulsoryTrafficInsurance(String content, Policy policy);

    default void setPolicyProperty(String content, String reg, String label, ValueSet valueSet) {
        setPolicyProperty(content,ImmutableMap.of(reg, label),valueSet);
    }

    default void setPolicyProperty(String content, Map<String, String> pat, ValueSet valueSet) {
        for (Map.Entry<String, String> entry : pat.entrySet()) {
            Pattern compile = Pattern.compile(entry.getKey());
            Matcher matcher = compile.matcher(content);
            if (matcher.find()) {
                String value = matcher.group();
                if (StringUtils.isNotBlank(value)) {
                    compile = Pattern.compile(entry.getValue());
                    matcher = compile.matcher(value);
                    valueSet.set(matcher.replaceAll("").trim());
                    break;
                }
            }

        }
    }


    @FunctionalInterface
    interface ValueSet {
        void set(String value);
    }


}
