package com.ruoyi.transport.domain.wrapper;

import com.ruoyi.common.utils.bean.BeanUtils;
import com.ruoyi.transport.domain.Container;
import com.ruoyi.transport.domain.ContainerPound;
import com.ruoyi.transport.domain.ContainerQuality;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.util.List;

@ApiModel("集装箱包装类")
public class ContainerWrapper extends Container {

    public ContainerWrapper(Container container) {
        if (container == null) {
            return;
        }
        BeanUtils.copyBeanProp(this, container);
    }

    @ApiModelProperty("集装箱称重")
    private List<ContainerPound> pounds;
    @ApiModelProperty("集装箱质检")
    private List<ContainerQuality> qualities;

    public List<ContainerPound> getPounds() {
        return pounds;
    }

    public void setPounds(List<ContainerPound> pounds) {
        this.pounds = pounds;
    }

    public List<ContainerQuality> getQualities() {
        return qualities;
    }

    public void setQualities(List<ContainerQuality> qualities) {
        this.qualities = qualities;
    }
}
