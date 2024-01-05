package com.ruoyi.business.service;

import com.ruoyi.business.domain.Policy;
import com.ruoyi.common.utils.StringUtils;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public interface IPdfParseService {

    void parseCommercialInsurance(String content, Policy policy);

    void parseAccidentInsurance(String content, Policy policy);

    void parseCompulsoryTrafficInsurance(String content, Policy policy);

    default void setPolicyProperty(String content, String reg, String label, ValueSet valueSet) {
        Pattern compile = Pattern.compile(reg);
        Matcher matcher = compile.matcher(content);
        if (matcher.find()) {
            String value = matcher.group();
            if (StringUtils.isNotBlank(value)) {
                compile = Pattern.compile(label);
                matcher = compile.matcher(value);
                valueSet.set(matcher.replaceAll("").trim());
            }
        }
    }


    @FunctionalInterface
    interface ValueSet {
        void set(String value);
    }


}
