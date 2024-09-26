package com.ruoyi.business.order.domain.body;

import io.swagger.annotations.ApiModel;

import java.util.Map;

@ApiModel("产品价格计算")
public class Calculate {
    private String formula;
    private Map<String, String> params;

    public String getFormula() {
        return formula;
    }

    public void setFormula(String formula) {
        this.formula = formula;
    }

    public Map<String, String> getParams() {
        return params;
    }

    public void setParams(Map<String, String> params) {
        this.params = params;
    }
}
