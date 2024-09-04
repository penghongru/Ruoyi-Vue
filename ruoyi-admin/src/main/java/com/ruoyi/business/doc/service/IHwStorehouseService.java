package com.ruoyi.business.doc.service;

import java.util.List;
import com.ruoyi.business.doc.domain.HwStorehouse;

/**
 * 贮存点Service接口
 * 
 * @author hongru
 * @date 2024-09-05
 */
public interface IHwStorehouseService {
    /**
     * 查询贮存点
     * 
     * @param id 贮存点主键
     * @return 贮存点
     */
    HwStorehouse selectHwStorehouseById(Long id);

    /**
     * 查询贮存点列表
     * 
     * @param hwStorehouse 贮存点
     * @return 贮存点集合
     */
    List<HwStorehouse> selectHwStorehouseList(HwStorehouse hwStorehouse);

    /**
     * 新增贮存点
     * 
     * @param hwStorehouse 贮存点
     * @return 结果
     */
    int insertHwStorehouse(HwStorehouse hwStorehouse);

    /**
     * 批量新增贮存点
     *
     * @param hwStorehouseList 贮存点集合
     * @return 结果
     */
    int insertHwStorehouseBatch(List<HwStorehouse> hwStorehouseList);

    /**
     * 修改贮存点
     * 
     * @param hwStorehouse 贮存点
     * @return 结果
     */
    int updateHwStorehouse(HwStorehouse hwStorehouse);

    /**
     * 批量修改贮存点
     * 
     * @param hwStorehouseList 贮存点集合
     * @return 结果
     */
    int updateHwStorehouseBatch(List<HwStorehouse> hwStorehouseList);

    /**
     * 批量删除贮存点
     * 
     * @param ids 需要删除的贮存点主键集合
     * @return 结果
     */
    int deleteHwStorehouseByIds(Long[] ids);

    /**
     * 删除贮存点信息
     * 
     * @param id 贮存点主键
     * @return 结果
     */
    int deleteHwStorehouseById(Long id);
}
