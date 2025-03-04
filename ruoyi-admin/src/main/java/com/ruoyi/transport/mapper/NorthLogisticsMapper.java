package com.ruoyi.transport.mapper;

import java.util.List;
import com.ruoyi.transport.domain.NorthLogistics;

/**
 * 北方物流公司Mapper接口
 * 
 * @author hongru
 * @date 2025-03-04
 */
public interface NorthLogisticsMapper {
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
     * 修改北方物流公司
     * 
     * @param northLogistics 北方物流公司
     * @return 结果
     */
    int updateNorthLogistics(NorthLogistics northLogistics);

    /**
     * 删除北方物流公司
     * 
     * @param id 北方物流公司主键
     * @return 结果
     */
    int deleteNorthLogisticsById(Long id);

    /**
     * 批量删除北方物流公司
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteNorthLogisticsByIds(Long[] ids);
}
