package com.ruoyi.business.doc.mapper;

import java.util.List;
import com.ruoyi.business.doc.domain.HwWaste;

/**
 * 危废Mapper接口
 * 
 * @author hongru
 * @date 2024-09-05
 */
public interface HwWasteMapper {
    /**
     * 查询危废
     * 
     * @param id 危废主键
     * @return 危废
     */
    HwWaste selectHwWasteById(Long id);

    /**
     * 查询危废列表
     * 
     * @param hwWaste 危废
     * @return 危废集合
     */
    List<HwWaste> selectHwWasteList(HwWaste hwWaste);

    /**
     * 新增危废
     * 
     * @param hwWaste 危废
     * @return 结果
     */
    int insertHwWaste(HwWaste hwWaste);

    /**
     * 修改危废
     * 
     * @param hwWaste 危废
     * @return 结果
     */
    int updateHwWaste(HwWaste hwWaste);

    /**
     * 删除危废
     * 
     * @param id 危废主键
     * @return 结果
     */
    int deleteHwWasteById(Long id);

    /**
     * 批量删除危废
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteHwWasteByIds(Long[] ids);
}
