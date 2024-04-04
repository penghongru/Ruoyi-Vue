package com.ruoyi.business.utils;

import com.ruoyi.common.utils.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.io.ClassPathResource;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.stream.Collectors;


public class FeeTemplateLoader {
    private static final Logger LOGGER = LoggerFactory.getLogger(FeeTemplateLoader.class);

    private static String financeAgreementTemplate;
    private static String purchaseOrderTemplate;
    private static String storageOrderTemplate;
    private static String storageAgreementTemplate;
    private static String outboundOrderTemplate;
    private static String transportTemplate;
    private static String containerTemplate;
    private static String salesOrderTemplate;
    private static String salesFeeTemplate;

    public static String financeAgreementTemplate() {
        if (StringUtils.isBlank(financeAgreementTemplate)) {
            financeAgreementTemplate = loadTemplate("template/fee-info/finance-agreement/feeInfo.json");
        }
        return financeAgreementTemplate;
    }

    public static String purchaseOrderTemplate() {
        if (StringUtils.isBlank(purchaseOrderTemplate)) {
            purchaseOrderTemplate = loadTemplate("template/fee-info/purchase-order/feeInfo.json");
        }
        return purchaseOrderTemplate;
    }

    public static String storageOrderTemplate() {
        if (StringUtils.isBlank(storageOrderTemplate)) {
            storageOrderTemplate = loadTemplate("template/fee-info/storage-order/feeInfo.json");
        }
        return storageOrderTemplate;
    }

    public static String storageAgreementTemplate() {
        if (StringUtils.isBlank(storageAgreementTemplate)) {
            storageAgreementTemplate = loadTemplate("template/fee-info/storage-agreement/feeInfo.json");
        }
        return storageAgreementTemplate;
    }

    public static String outboundOrderTemplate() {
        if (StringUtils.isBlank(outboundOrderTemplate)) {
            outboundOrderTemplate = loadTemplate("template/fee-info/outbound-order/feeInfo.json");
        }
        return outboundOrderTemplate;
    }

    public static String transportTemplate() {
        if (StringUtils.isBlank(transportTemplate)) {
            transportTemplate = loadTemplate("template/fee-info/transport/feeInfo.json");
        }
        return transportTemplate;
    }

    public static String containerTemplate() {
        if (StringUtils.isBlank(containerTemplate)) {
            containerTemplate = loadTemplate("template/fee-info/container/feeInfo.json");
        }
        return containerTemplate;
    }

    public static String salesOrderTemplate() {
        if (StringUtils.isBlank(salesOrderTemplate)) {
            salesOrderTemplate = loadTemplate("template/fee-info/sales-order/feeInfo.json");
        }
        return salesOrderTemplate;
    }

    public static String salesFeeTemplate() {
        if (StringUtils.isBlank(salesFeeTemplate)) {
            salesFeeTemplate = loadTemplate("template/fee-info/sales-order/salesInfo.json");
        }
        return salesFeeTemplate;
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
