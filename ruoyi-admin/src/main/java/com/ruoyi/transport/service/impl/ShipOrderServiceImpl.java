package com.ruoyi.transport.service.impl;

import java.util.List;

import com.ruoyi.basic.service.IPortService;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.system.service.ISysUserService;
import com.ruoyi.transport.domain.ShipOrderWrapper;
import com.ruoyi.transport.service.IShipCompanyService;
import com.ruoyi.transport.service.ITransportPanelService;
import org.springframework.stereotype.Service;
import com.ruoyi.transport.mapper.ShipOrderMapper;
import com.ruoyi.transport.domain.ShipOrder;
import com.ruoyi.transport.service.IShipOrderService;
import com.ruoyi.common.utils.RequestThreadLocalUtil;

import javax.annotation.Resource;

/**
 * 商船预定Service业务层处理
 * 
 * @author hongru
 * @date 2023-12-14
 */
@Service
public class ShipOrderServiceImpl implements IShipOrderService {
    @Resource
    private ShipOrderMapper shipOrderMapper;

    @Resource
    private ISysUserService userService;

    @Resource
    private IShipCompanyService shipCompanyService;

    @Resource
    private ITransportPanelService transportPanelService;

    @Resource
    private IPortService portService;

    @Override
    public ShipOrderWrapper wrapper(ShipOrder storeOutboundDetail) {
        ShipOrderWrapper wrapper = new ShipOrderWrapper();
        wrapper.copySource(storeOutboundDetail);
        wrapper.setPrincipalInfo(userService.selectUserById(wrapper.getPrincipal()));
        wrapper.setShipCompanyInfo(shipCompanyService.wrapper(shipCompanyService.selectShipCompanyById(wrapper.getCompanyId())));
        wrapper.setStartPortInfo(portService.wrapper(portService.selectPortById(wrapper.getStartPortId())));
        wrapper.setTargetPortInfo(portService.wrapper(portService.selectPortById(wrapper.getTargetPortId())));
        wrapper.setTransportPanelInfo(transportPanelService.wrapper(transportPanelService.selectTransportPanelById(wrapper.getTransportPanelId())));
        return wrapper;
    }
    /**
     * 查询商船预定
     * 
     * @param id 商船预定主键
     * @return 商船预定
     */
    @Override
    public ShipOrder selectShipOrderById(Long id) {
        return shipOrderMapper.selectShipOrderById(id);
    }

    /**
     * 查询商船预定列表
     * 
     * @param shipOrder 商船预定
     * @return 商船预定
     */
    @Override
    public List<ShipOrder> selectShipOrderList(ShipOrder shipOrder) {
        return shipOrderMapper.selectShipOrderList(shipOrder);
    }


    /**
     * 查询商船预定列表
     *
     * @param  ids
     * @return 商船预定集合
     */
    @Override
    public List<ShipOrder> selectShipOrderListByIds(Long[] ids){
        return shipOrderMapper.selectShipOrderListByIds(ids);
    }

    /**
     * 新增商船预定
     * 
     * @param shipOrder 商船预定
     * @return 结果
     */
    @Override
    public ShipOrder insertShipOrder(ShipOrder shipOrder) {
        shipOrder.setCreateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        shipOrder.setCreateTime(DateUtils.getNowDate());
        shipOrder.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        shipOrder.setUpdateTime(DateUtils.getNowDate());
        shipOrderMapper.insertShipOrder(shipOrder);
        return shipOrder;
    }

    /**
     * 修改商船预定
     * 
     * @param shipOrder 商船预定
     * @return 结果
     */
    @Override
    public ShipOrder updateShipOrder(ShipOrder shipOrder) {
        shipOrder.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        shipOrder.setUpdateTime(DateUtils.getNowDate());
        shipOrderMapper.updateShipOrder(shipOrder);
        return shipOrder;
    }

    /**
     * 批量删除商船预定
     * 
     * @param ids 需要删除的商船预定主键
     * @return 结果
     */
    @Override
    public int deleteShipOrderByIds(Long[] ids) {
        return shipOrderMapper.deleteShipOrderByIds(ids);
    }

    /**
     * 删除商船预定信息
     * 
     * @param id 商船预定主键
     * @return 结果
     */
    @Override
    public int deleteShipOrderById(Long id) {
        return shipOrderMapper.deleteShipOrderById(id);
    }
}
