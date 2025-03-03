package com.ruoyi.storage.service;

import java.util.List;
import com.ruoyi.storage.domain.StorehouseContainer;

/**
 * 在库集装箱Service接口
 * 
 * @author hongru
 * @date 2025-03-04
 */
public interface IStorehouseContainerService {
    /**
     * 查询在库集装箱
     * 
     * @param id 在库集装箱主键
     * @return 在库集装箱
     */
    StorehouseContainer selectStorehouseContainerById(Long id);

    /**
     * 查询在库集装箱列表
     * 
     * @param storehouseContainer 在库集装箱
     * @return 在库集装箱集合
     */
    List<StorehouseContainer> selectStorehouseContainerList(StorehouseContainer storehouseContainer);

    /**
     * 新增在库集装箱
     * 
     * @param storehouseContainer 在库集装箱
     * @return 结果
     */
    int insertStorehouseContainer(StorehouseContainer storehouseContainer);

    /**
     * 批量新增在库集装箱
     *
     * @param storehouseContainerList 在库集装箱集合
     * @return 结果
     */
    int insertStorehouseContainerBatch(List<StorehouseContainer> storehouseContainerList);

    /**
     * 修改在库集装箱
     * 
     * @param storehouseContainer 在库集装箱
     * @return 结果
     */
    int updateStorehouseContainer(StorehouseContainer storehouseContainer);

    /**
     * 批量修改在库集装箱
     * 
     * @param storehouseContainerList 在库集装箱集合
     * @return 结果
     */
    int updateStorehouseContainerBatch(List<StorehouseContainer> storehouseContainerList);

    /**
     * 批量删除在库集装箱
     * 
     * @param ids 需要删除的在库集装箱主键集合
     * @return 结果
     */
    int deleteStorehouseContainerByIds(Long[] ids);

    /**
     * 删除在库集装箱信息
     * 
     * @param id 在库集装箱主键
     * @return 结果
     */
    int deleteStorehouseContainerById(Long id);
}
