package com.ruoyi.business.basic.service;

import java.util.List;
import com.ruoyi.business.basic.domain.BsEngineerRepair;

/**
 * 维修工程师Service接口
 * 
 * @author hongru
 * @date 2025-02-14
 */
public interface IBsEngineerRepairService {
    /**
     * 查询维修工程师
     * 
     * @param id 维修工程师主键
     * @return 维修工程师
     */
    BsEngineerRepair selectBsEngineerRepairById(Long id);

    /**
     * 查询维修工程师列表
     * 
     * @param bsEngineerRepair 维修工程师
     * @return 维修工程师集合
     */
    List<BsEngineerRepair> selectBsEngineerRepairList(BsEngineerRepair bsEngineerRepair);

    /**
     * 新增维修工程师
     * 
     * @param bsEngineerRepair 维修工程师
     * @return 结果
     */
    int insertBsEngineerRepair(BsEngineerRepair bsEngineerRepair);

    /**
     * 批量新增维修工程师
     *
     * @param bsEngineerRepairList 维修工程师集合
     * @return 结果
     */
    int insertBsEngineerRepairBatch(List<BsEngineerRepair> bsEngineerRepairList);

    /**
     * 修改维修工程师
     * 
     * @param bsEngineerRepair 维修工程师
     * @return 结果
     */
    int updateBsEngineerRepair(BsEngineerRepair bsEngineerRepair);

    /**
     * 批量修改维修工程师
     * 
     * @param bsEngineerRepairList 维修工程师集合
     * @return 结果
     */
    int updateBsEngineerRepairBatch(List<BsEngineerRepair> bsEngineerRepairList);

    /**
     * 批量删除维修工程师
     * 
     * @param ids 需要删除的维修工程师主键集合
     * @return 结果
     */
    int deleteBsEngineerRepairByIds(Long[] ids);

    /**
     * 删除维修工程师信息
     * 
     * @param id 维修工程师主键
     * @return 结果
     */
    int deleteBsEngineerRepairById(Long id);
}
