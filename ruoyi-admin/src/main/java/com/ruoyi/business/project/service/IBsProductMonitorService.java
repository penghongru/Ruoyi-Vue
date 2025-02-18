package com.ruoyi.business.project.service;

import java.util.List;
import com.ruoyi.business.project.domain.BsProductMonitor;

/**
 * 生产管理Service接口
 * 
 * @author hongru
 * @date 2025-02-18
 */
public interface IBsProductMonitorService {
    /**
     * 查询生产管理
     * 
     * @param id 生产管理主键
     * @return 生产管理
     */
    BsProductMonitor selectBsProductMonitorById(Long id);

    /**
     * 查询生产管理列表
     * 
     * @param bsProductMonitor 生产管理
     * @return 生产管理集合
     */
    List<BsProductMonitor> selectBsProductMonitorList(BsProductMonitor bsProductMonitor);

    /**
     * 新增生产管理
     * 
     * @param bsProductMonitor 生产管理
     * @return 结果
     */
    int insertBsProductMonitor(BsProductMonitor bsProductMonitor);

    /**
     * 批量新增生产管理
     *
     * @param bsProductMonitorList 生产管理集合
     * @return 结果
     */
    int insertBsProductMonitorBatch(List<BsProductMonitor> bsProductMonitorList);

    /**
     * 修改生产管理
     * 
     * @param bsProductMonitor 生产管理
     * @return 结果
     */
    int updateBsProductMonitor(BsProductMonitor bsProductMonitor);

    /**
     * 批量修改生产管理
     * 
     * @param bsProductMonitorList 生产管理集合
     * @return 结果
     */
    int updateBsProductMonitorBatch(List<BsProductMonitor> bsProductMonitorList);

    /**
     * 批量删除生产管理
     * 
     * @param ids 需要删除的生产管理主键集合
     * @return 结果
     */
    int deleteBsProductMonitorByIds(Long[] ids);

    /**
     * 删除生产管理信息
     * 
     * @param id 生产管理主键
     * @return 结果
     */
    int deleteBsProductMonitorById(Long id);
}
