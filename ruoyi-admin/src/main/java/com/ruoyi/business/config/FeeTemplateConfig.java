package com.ruoyi.business.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.io.ClassPathResource;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.stream.Collectors;


public class FeeTemplateConfig {
    private static final Logger LOGGER = LoggerFactory.getLogger(FeeTemplateConfig.class);

    private static String financeAgreementTemplate;

    public static String financeAgreementTemplate() {
        if (financeAgreementTemplate == null || financeAgreementTemplate.isEmpty()) {
            financeAgreementTemplate = loadTemplate("template/fee-info/finance-agreement/feeInfo.json");
        }
        return financeAgreementTemplate;
    }


    private static String loadTemplate(String path) {
        ClassPathResource classPathResource = new ClassPathResource(path);
        String result = "";
        try (InputStream is = classPathResource.getInputStream()) {
            result = new BufferedReader(new InputStreamReader(is))
                    .lines()
                    .collect(Collectors.joining(System.lineSeparator()));
        } catch (IOException e) {
            LOGGER.error("加载费用模版失败",e);
        }
        return result;
    }


}
