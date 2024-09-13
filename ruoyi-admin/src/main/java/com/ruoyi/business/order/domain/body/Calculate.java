package com.ruoyi.business.order.domain.body;

import io.swagger.annotations.ApiModel;

import java.util.Map;

@ApiModel("产品价格计算")
public class Calculate {
    private String formula;
    private Map<String, Object> params;

    public String getFormula() {
        return formula;
    }

    public void setFormula(String formula) {
        this.formula = formula;
    }

    public Map<String, Object> getParams() {
        return params;
    }

    public void setParams(Map<String, Object> params) {
        this.params = params;
    }
}
