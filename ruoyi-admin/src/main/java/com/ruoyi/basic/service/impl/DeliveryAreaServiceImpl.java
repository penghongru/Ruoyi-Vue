package com.ruoyi.basic.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.basic.mapper.DeliveryAreaMapper;
import com.ruoyi.basic.domain.DeliveryArea;
import com.ruoyi.basic.service.IDeliveryAreaService;
import com.ruoyi.common.utils.RequestThreadLocalUtil;

import javax.annotation.Resource;

/**
 * 送货区域Service业务层处理
 * 
 * @author hongru
 * @date 2023-11-30
 */
@Service
public class DeliveryAreaServiceImpl implements IDeliveryAreaService {
    @Resource
    private DeliveryAreaMapper deliveryAreaMapper;

    /**
     * 查询送货区域
     * 
     * @param id 送货区域主键
     * @return 送货区域
     */
    @Override
    public DeliveryArea selectDeliveryAreaById(Long id) {
        return deliveryAreaMapper.selectDeliveryAreaById(id);
    }

    /**
     * 查询送货区域列表
     * 
     * @param deliveryArea 送货区域
     * @return 送货区域
     */
    @Override
    public List<DeliveryArea> selectDeliveryAreaList(DeliveryArea deliveryArea) {
        return deliveryAreaMapper.selectDeliveryAreaList(deliveryArea);
    }

    /**
     * 新增送货区域
     * 
     * @param deliveryArea 送货区域
     * @return 结果
     */
    @Override
    public int insertDeliveryArea(DeliveryArea deliveryArea) {
        deliveryArea.setCreateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        deliveryArea.setCreateTime(DateUtils.getNowDate());
        deliveryArea.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        deliveryArea.setUpdateTime(DateUtils.getNowDate());
        return deliveryAreaMapper.insertDeliveryArea(deliveryArea);
    }

    /**
     * 修改送货区域
     * 
     * @param deliveryArea 送货区域
     * @return 结果
     */
    @Override
    public int updateDeliveryArea(DeliveryArea deliveryArea) {
        deliveryArea.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        deliveryArea.setUpdateTime(DateUtils.getNowDate());
        return deliveryAreaMapper.updateDeliveryArea(deliveryArea);
    }

    /**
     * 批量删除送货区域
     * 
     * @param ids 需要删除的送货区域主键
     * @return 结果
     */
    @Override
    public int deleteDeliveryAreaByIds(Long[] ids) {
        return deliveryAreaMapper.deleteDeliveryAreaByIds(ids);
    }

    /**
     * 删除送货区域信息
     * 
     * @param id 送货区域主键
     * @return 结果
     */
    @Override
    public int deleteDeliveryAreaById(Long id) {
        return deliveryAreaMapper.deleteDeliveryAreaById(id);
    }
}
