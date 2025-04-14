package com.ruoyi.business.after.service;

import java.util.List;
import com.ruoyi.business.after.domain.BsMaintenanceConsume;

/**
 * 维保耗材Service接口
 * 
 * @author hongru
 * @date 2025-04-15
 */
public interface IBsMaintenanceConsumeService {
    /**
     * 查询维保耗材
     * 
     * @param id 维保耗材主键
     * @return 维保耗材
     */
    BsMaintenanceConsume selectBsMaintenanceConsumeById(Long id);

    /**
     * 查询维保耗材列表
     * 
     * @param bsMaintenanceConsume 维保耗材
     * @return 维保耗材集合
     */
    List<BsMaintenanceConsume> selectBsMaintenanceConsumeList(BsMaintenanceConsume bsMaintenanceConsume);

    /**
     * 新增维保耗材
     * 
     * @param bsMaintenanceConsume 维保耗材
     * @return 结果
     */
    int insertBsMaintenanceConsume(BsMaintenanceConsume bsMaintenanceConsume);

    /**
     * 批量新增维保耗材
     *
     * @param bsMaintenanceConsumeList 维保耗材集合
     * @return 结果
     */
    int insertBsMaintenanceConsumeBatch(List<BsMaintenanceConsume> bsMaintenanceConsumeList);

    /**
     * 修改维保耗材
     * 
     * @param bsMaintenanceConsume 维保耗材
     * @return 结果
     */
    int updateBsMaintenanceConsume(BsMaintenanceConsume bsMaintenanceConsume);

    /**
     * 批量修改维保耗材
     * 
     * @param bsMaintenanceConsumeList 维保耗材集合
     * @return 结果
     */
    int updateBsMaintenanceConsumeBatch(List<BsMaintenanceConsume> bsMaintenanceConsumeList);

    /**
     * 批量删除维保耗材
     * 
     * @param ids 需要删除的维保耗材主键集合
     * @return 结果
     */
    int deleteBsMaintenanceConsumeByIds(Long[] ids);

    /**
     * 删除维保耗材信息
     * 
     * @param id 维保耗材主键
     * @return 结果
     */
    int deleteBsMaintenanceConsumeById(Long id);
}
