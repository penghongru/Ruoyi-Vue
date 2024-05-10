package com.ruoyi.business.domain.request.body;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.util.List;

@ApiModel("批量修改集装箱")
public class ContainerStatusBatch {
    @ApiModelProperty("集装箱状态")
    private String status;
    @ApiModelProperty("集装箱id集合")
    private List<Long> ids;

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public List<Long> getIds() {
        return ids;
    }

    public void setIds(List<Long> ids) {
        this.ids = ids;
    }
}
