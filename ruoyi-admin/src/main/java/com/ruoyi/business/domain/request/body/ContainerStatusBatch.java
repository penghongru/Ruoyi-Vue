package com.ruoyi.business.domain.request.body;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.util.List;

@ApiModel("批量修改集装箱")
public class ContainerStatusBatch {
    @ApiModelProperty("集装箱状态")
    private String status;
    @ApiModelProperty("集装箱id集合")
    private List<String> ids;

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public List<String> getIds() {
        return ids;
    }

    public void setIds(List<String> ids) {
        this.ids = ids;
    }
}
