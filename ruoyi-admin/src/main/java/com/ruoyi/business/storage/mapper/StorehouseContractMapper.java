package com.ruoyi.business.storage.mapper;

import java.util.List;
import com.ruoyi.business.storage.domain.StorehouseContract;

/**
 * 仓库协议Mapper接口
 * 
 * @author hongru
 * @date 2025-03-02
 */
public interface StorehouseContractMapper {
    /**
     * 查询仓库协议
     * 
     * @param id 仓库协议主键
     * @return 仓库协议
     */
    StorehouseContract selectStorehouseContractById(Long id);

    /**
     * 查询仓库协议列表
     * 
     * @param storehouseContract 仓库协议
     * @return 仓库协议集合
     */
    List<StorehouseContract> selectStorehouseContractList(StorehouseContract storehouseContract);

    /**
     * 新增仓库协议
     * 
     * @param storehouseContract 仓库协议
     * @return 结果
     */
    int insertStorehouseContract(StorehouseContract storehouseContract);

    /**
     * 修改仓库协议
     * 
     * @param storehouseContract 仓库协议
     * @return 结果
     */
    int updateStorehouseContract(StorehouseContract storehouseContract);

    /**
     * 删除仓库协议
     * 
     * @param id 仓库协议主键
     * @return 结果
     */
    int deleteStorehouseContractById(Long id);

    /**
     * 批量删除仓库协议
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteStorehouseContractByIds(Long[] ids);
}
