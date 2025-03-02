package com.ruoyi.business.storage.service;

import java.util.List;
import com.ruoyi.business.storage.domain.StorehouseContract;

/**
 * 仓库协议Service接口
 * 
 * @author hongru
 * @date 2025-03-02
 */
public interface IStorehouseContractService {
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
     * 批量新增仓库协议
     *
     * @param storehouseContractList 仓库协议集合
     * @return 结果
     */
    int insertStorehouseContractBatch(List<StorehouseContract> storehouseContractList);

    /**
     * 修改仓库协议
     * 
     * @param storehouseContract 仓库协议
     * @return 结果
     */
    int updateStorehouseContract(StorehouseContract storehouseContract);

    /**
     * 批量修改仓库协议
     * 
     * @param storehouseContractList 仓库协议集合
     * @return 结果
     */
    int updateStorehouseContractBatch(List<StorehouseContract> storehouseContractList);

    /**
     * 批量删除仓库协议
     * 
     * @param ids 需要删除的仓库协议主键集合
     * @return 结果
     */
    int deleteStorehouseContractByIds(Long[] ids);

    /**
     * 删除仓库协议信息
     * 
     * @param id 仓库协议主键
     * @return 结果
     */
    int deleteStorehouseContractById(Long id);
}
