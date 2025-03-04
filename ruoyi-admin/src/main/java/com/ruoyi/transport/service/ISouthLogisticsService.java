package com.ruoyi.transport.service;

import java.util.List;
import com.ruoyi.transport.domain.SouthLogistics;

/**
 * 南方物流公司Service接口
 * 
 * @author hongru
 * @date 2025-03-04
 */
public interface ISouthLogisticsService {
    /**
     * 查询南方物流公司
     * 
     * @param id 南方物流公司主键
     * @return 南方物流公司
     */
    SouthLogistics selectSouthLogisticsById(Long id);

    /**
     * 查询南方物流公司列表
     * 
     * @param southLogistics 南方物流公司
     * @return 南方物流公司集合
     */
    List<SouthLogistics> selectSouthLogisticsList(SouthLogistics southLogistics);

    /**
     * 新增南方物流公司
     * 
     * @param southLogistics 南方物流公司
     * @return 结果
     */
    int insertSouthLogistics(SouthLogistics southLogistics);

    /**
     * 批量新增南方物流公司
     *
     * @param southLogisticsList 南方物流公司集合
     * @return 结果
     */
    int insertSouthLogisticsBatch(List<SouthLogistics> southLogisticsList);

    /**
     * 修改南方物流公司
     * 
     * @param southLogistics 南方物流公司
     * @return 结果
     */
    int updateSouthLogistics(SouthLogistics southLogistics);

    /**
     * 批量修改南方物流公司
     * 
     * @param southLogisticsList 南方物流公司集合
     * @return 结果
     */
    int updateSouthLogisticsBatch(List<SouthLogistics> southLogisticsList);

    /**
     * 批量删除南方物流公司
     * 
     * @param ids 需要删除的南方物流公司主键集合
     * @return 结果
     */
    int deleteSouthLogisticsByIds(Long[] ids);

    /**
     * 删除南方物流公司信息
     * 
     * @param id 南方物流公司主键
     * @return 结果
     */
    int deleteSouthLogisticsById(Long id);
}
