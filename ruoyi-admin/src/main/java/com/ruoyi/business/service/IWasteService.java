package com.ruoyi.business.service;

import java.util.List;
import com.ruoyi.business.domain.Waste;

/**
 * 危废Service接口
 * 
 * @author hongru
 * @date 2024-10-01
 */
public interface IWasteService {
    /**
     * 查询危废
     * 
     * @param id 危废主键
     * @return 危废
     */
    Waste selectWasteById(Long id);

    /**
     * 查询危废列表
     * 
     * @param waste 危废
     * @return 危废集合
     */
    List<Waste> selectWasteList(Waste waste);

    /**
     * 新增危废
     * 
     * @param waste 危废
     * @return 结果
     */
    int insertWaste(Waste waste);

    /**
     * 批量新增危废
     *
     * @param wasteList 危废集合
     * @return 结果
     */
    int insertWasteBatch(List<Waste> wasteList);

    /**
     * 修改危废
     * 
     * @param waste 危废
     * @return 结果
     */
    int updateWaste(Waste waste);

    /**
     * 批量修改危废
     * 
     * @param wasteList 危废集合
     * @return 结果
     */
    int updateWasteBatch(List<Waste> wasteList);

    /**
     * 批量删除危废
     * 
     * @param ids 需要删除的危废主键集合
     * @return 结果
     */
    int deleteWasteByIds(Long[] ids);

    /**
     * 删除危废信息
     * 
     * @param id 危废主键
     * @return 结果
     */
    int deleteWasteById(Long id);
}
