package com.ruoyi.business.after.service;

import java.util.List;
import com.ruoyi.business.after.domain.BsMaintenanceConsumePart;

/**
 * 维保耗材配件明细Service接口
 * 
 * @author hongru
 * @date 2025-11-10
 */
public interface IBsMaintenanceConsumePartService {
    /**
     * 查询维保耗材配件明细
     * 
     * @param id 维保耗材配件明细主键
     * @return 维保耗材配件明细
     */
    BsMaintenanceConsumePart selectBsMaintenanceConsumePartById(Long id);

    /**
     * 查询维保耗材配件明细列表
     * 
     * @param bsMaintenanceConsumePart 维保耗材配件明细
     * @return 维保耗材配件明细集合
     */
    List<BsMaintenanceConsumePart> selectBsMaintenanceConsumePartList(BsMaintenanceConsumePart bsMaintenanceConsumePart);

    /**
     * 根据维保耗材ID查询配件明细列表
     * 
     * @param maintenanceConsumeId 维保耗材ID
     * @return 配件明细集合
     */
    List<BsMaintenanceConsumePart> selectByMaintenanceConsumeId(Long maintenanceConsumeId);

    /**
     * 新增维保耗材配件明细
     * 
     * @param bsMaintenanceConsumePart 维保耗材配件明细
     * @return 结果
     */
    int insertBsMaintenanceConsumePart(BsMaintenanceConsumePart bsMaintenanceConsumePart);

    /**
     * 批量新增维保耗材配件明细
     * 
     * @param bsMaintenanceConsumePartList 维保耗材配件明细集合
     * @return 结果
     */
    int insertBsMaintenanceConsumePartBatch(List<BsMaintenanceConsumePart> bsMaintenanceConsumePartList);

    /**
     * 修改维保耗材配件明细
     * 
     * @param bsMaintenanceConsumePart 维保耗材配件明细
     * @return 结果
     */
    int updateBsMaintenanceConsumePart(BsMaintenanceConsumePart bsMaintenanceConsumePart);

    /**
     * 批量修改维保耗材配件明细
     * 
     * @param bsMaintenanceConsumePartList 维保耗材配件明细集合
     * @return 结果
     */
    int updateBsMaintenanceConsumePartBatch(List<BsMaintenanceConsumePart> bsMaintenanceConsumePartList);

    /**
     * 批量删除维保耗材配件明细
     * 
     * @param ids 需要删除的维保耗材配件明细主键集合
     * @return 结果
     */
    int deleteBsMaintenanceConsumePartByIds(Long[] ids);

    /**
     * 删除维保耗材配件明细信息
     * 
     * @param id 维保耗材配件明细主键
     * @return 结果
     */
    int deleteBsMaintenanceConsumePartById(Long id);

    /**
     * 根据维保耗材ID删除所有配件明细
     * 
     * @param maintenanceConsumeId 维保耗材ID
     * @return 结果
     */
    int deleteByMaintenanceConsumeId(Long maintenanceConsumeId);
}

