package com.ruoyi.transport.service;

import java.util.List;
import com.ruoyi.transport.domain.NorthLogistics;

/**
 * 北方物流公司Service接口
 * 
 * @author hongru
 * @date 2025-03-04
 */
public interface INorthLogisticsService {
    /**
     * 查询北方物流公司
     * 
     * @param id 北方物流公司主键
     * @return 北方物流公司
     */
    NorthLogistics selectNorthLogisticsById(Long id);

    /**
     * 查询北方物流公司列表
     * 
     * @param northLogistics 北方物流公司
     * @return 北方物流公司集合
     */
    List<NorthLogistics> selectNorthLogisticsList(NorthLogistics northLogistics);

    /**
     * 新增北方物流公司
     * 
     * @param northLogistics 北方物流公司
     * @return 结果
     */
    int insertNorthLogistics(NorthLogistics northLogistics);

    /**
     * 批量新增北方物流公司
     *
     * @param northLogisticsList 北方物流公司集合
     * @return 结果
     */
    int insertNorthLogisticsBatch(List<NorthLogistics> northLogisticsList);

    /**
     * 修改北方物流公司
     * 
     * @param northLogistics 北方物流公司
     * @return 结果
     */
    int updateNorthLogistics(NorthLogistics northLogistics);

    /**
     * 批量修改北方物流公司
     * 
     * @param northLogisticsList 北方物流公司集合
     * @return 结果
     */
    int updateNorthLogisticsBatch(List<NorthLogistics> northLogisticsList);

    /**
     * 批量删除北方物流公司
     * 
     * @param ids 需要删除的北方物流公司主键集合
     * @return 结果
     */
    int deleteNorthLogisticsByIds(Long[] ids);

    /**
     * 删除北方物流公司信息
     * 
     * @param id 北方物流公司主键
     * @return 结果
     */
    int deleteNorthLogisticsById(Long id);
}
