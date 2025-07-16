package com.ruoyi.storage.domain;

import com.ruoyi.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.util.List;

/**
 * 仓库库存更新DTO
 *
 * @author system
 */
@ApiModel("仓库库存更新DTO")
public class StorehouseStockUpdate extends BaseEntity {

    @ApiModelProperty("仓库ID")
    private Long storehouseId;

    @ApiModelProperty("新增的库存记录")
    private List<StorehouseStock> addList;

    @ApiModelProperty("修改的库存记录")
    private List<StorehouseStock> updateList;

    @ApiModelProperty("删除的库存记录ID列表")
    private List<Long> deleteIds;

    public Long getStorehouseId() {
        return storehouseId;
    }

    public void setStorehouseId(Long storehouseId) {
        this.storehouseId = storehouseId;
    }

    public List<StorehouseStock> getAddList() {
        return addList;
    }

    public void setAddList(List<StorehouseStock> addList) {
        this.addList = addList;
    }

    public List<StorehouseStock> getUpdateList() {
        return updateList;
    }

    public void setUpdateList(List<StorehouseStock> updateList) {
        this.updateList = updateList;
    }

    public List<Long> getDeleteIds() {
        return deleteIds;
    }

    public void setDeleteIds(List<Long> deleteIds) {
        this.deleteIds = deleteIds;
    }
} 