package com.ruoyi.business.device.service;

import java.util.List;
import com.ruoyi.business.device.domain.BsProductAlarm;

/**
 * 产品报警Service接口
 * 
 * @author hongru
 * @date 2025-02-18
 */
public interface IBsProductAlarmService {
    /**
     * 查询产品报警
     * 
     * @param id 产品报警主键
     * @return 产品报警
     */
    BsProductAlarm selectBsProductAlarmById(Long id);

    /**
     * 查询产品报警列表
     * 
     * @param bsProductAlarm 产品报警
     * @return 产品报警集合
     */
    List<BsProductAlarm> selectBsProductAlarmList(BsProductAlarm bsProductAlarm);

    /**
     * 新增产品报警
     * 
     * @param bsProductAlarm 产品报警
     * @return 结果
     */
    int insertBsProductAlarm(BsProductAlarm bsProductAlarm);

    /**
     * 批量新增产品报警
     *
     * @param bsProductAlarmList 产品报警集合
     * @return 结果
     */
    int insertBsProductAlarmBatch(List<BsProductAlarm> bsProductAlarmList);

    /**
     * 修改产品报警
     * 
     * @param bsProductAlarm 产品报警
     * @return 结果
     */
    int updateBsProductAlarm(BsProductAlarm bsProductAlarm);

    /**
     * 批量修改产品报警
     * 
     * @param bsProductAlarmList 产品报警集合
     * @return 结果
     */
    int updateBsProductAlarmBatch(List<BsProductAlarm> bsProductAlarmList);

    /**
     * 批量删除产品报警
     * 
     * @param ids 需要删除的产品报警主键集合
     * @return 结果
     */
    int deleteBsProductAlarmByIds(Long[] ids);

    /**
     * 删除产品报警信息
     * 
     * @param id 产品报警主键
     * @return 结果
     */
    int deleteBsProductAlarmById(Long id);
}
