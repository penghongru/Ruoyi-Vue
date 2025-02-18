package com.ruoyi.business.device.mapper;

import java.util.List;
import com.ruoyi.business.device.domain.BsProductAlarm;
import org.apache.ibatis.annotations.Param;

/**
 * 产品报警Mapper接口
 * 
 * @author hongru
 * @date 2025-02-18
 */
public interface BsProductAlarmMapper {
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
     * 修改产品报警
     * 
     * @param bsProductAlarm 产品报警
     * @return 结果
     */
    int updateBsProductAlarm(BsProductAlarm bsProductAlarm);

    /**
     * 删除产品报警
     * 
     * @param id 产品报警主键
     * @return 结果
     */
    int deleteBsProductAlarmById(Long id);

    /**
     * 批量删除产品报警
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteBsProductAlarmByIds(Long[] ids);

    int deleteAlarmByProductId(@Param("productId") Long productId);
}
