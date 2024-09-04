package com.ruoyi.business.doc.service;

import java.util.List;
import com.ruoyi.business.doc.domain.HwWaste;

/**
 * 危废Service接口
 * 
 * @author hongru
 * @date 2024-09-05
 */
public interface IHwWasteService {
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
     * 批量新增危废
     *
     * @param hwWasteList 危废集合
     * @return 结果
     */
    int insertHwWasteBatch(List<HwWaste> hwWasteList);

    /**
     * 修改危废
     * 
     * @param hwWaste 危废
     * @return 结果
     */
    int updateHwWaste(HwWaste hwWaste);

    /**
     * 批量修改危废
     * 
     * @param hwWasteList 危废集合
     * @return 结果
     */
    int updateHwWasteBatch(List<HwWaste> hwWasteList);

    /**
     * 批量删除危废
     * 
     * @param ids 需要删除的危废主键集合
     * @return 结果
     */
    int deleteHwWasteByIds(Long[] ids);

    /**
     * 删除危废信息
     * 
     * @param id 危废主键
     * @return 结果
     */
    int deleteHwWasteById(Long id);
}
