package com.ruoyi.business.basic.mapper;

import java.util.List;
import com.ruoyi.business.basic.domain.BsEngineerRepair;

/**
 * 维修工程师Mapper接口
 * 
 * @author hongru
 * @date 2025-04-12
 */
public interface BsEngineerRepairMapper {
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
     * 修改维修工程师
     * 
     * @param bsEngineerRepair 维修工程师
     * @return 结果
     */
    int updateBsEngineerRepair(BsEngineerRepair bsEngineerRepair);

    /**
     * 删除维修工程师
     * 
     * @param id 维修工程师主键
     * @return 结果
     */
    int deleteBsEngineerRepairById(Long id);

    /**
     * 批量删除维修工程师
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteBsEngineerRepairByIds(Long[] ids);
}
