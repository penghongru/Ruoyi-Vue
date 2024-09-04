package com.ruoyi.business.doc.mapper;

import java.util.List;
import com.ruoyi.business.doc.domain.HwStorehouse;

/**
 * 贮存点Mapper接口
 * 
 * @author hongru
 * @date 2024-09-05
 */
public interface HwStorehouseMapper {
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
     * 修改贮存点
     * 
     * @param hwStorehouse 贮存点
     * @return 结果
     */
    int updateHwStorehouse(HwStorehouse hwStorehouse);

    /**
     * 删除贮存点
     * 
     * @param id 贮存点主键
     * @return 结果
     */
    int deleteHwStorehouseById(Long id);

    /**
     * 批量删除贮存点
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteHwStorehouseByIds(Long[] ids);
}
