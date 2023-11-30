package com.ruoyi.basic.mapper;

import java.util.List;
import com.ruoyi.basic.domain.DeliveryArea;

/**
 * 送货区域Mapper接口
 * 
 * @author hongru
 * @date 2023-11-30
 */
public interface DeliveryAreaMapper {
    /**
     * 查询送货区域
     * 
     * @param id 送货区域主键
     * @return 送货区域
     */
     DeliveryArea selectDeliveryAreaById(Long id);

    /**
     * 查询送货区域列表
     * 
     * @param deliveryArea 送货区域
     * @return 送货区域集合
     */
     List<DeliveryArea> selectDeliveryAreaList(DeliveryArea deliveryArea);

    /**
     * 新增送货区域
     * 
     * @param deliveryArea 送货区域
     * @return 结果
     */
     int insertDeliveryArea(DeliveryArea deliveryArea);

    /**
     * 修改送货区域
     * 
     * @param deliveryArea 送货区域
     * @return 结果
     */
     int updateDeliveryArea(DeliveryArea deliveryArea);

    /**
     * 删除送货区域
     * 
     * @param id 送货区域主键
     * @return 结果
     */
     int deleteDeliveryAreaById(Long id);

    /**
     * 批量删除送货区域
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
     int deleteDeliveryAreaByIds(Long[] ids);
}
