package com.ruoyi.transport.service.impl;

import java.beans.Transient;
import java.util.List;
import java.util.stream.Collectors;

import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.purchase.service.IPurchaseOrderService;
import com.ruoyi.transport.domain.*;
import com.ruoyi.transport.service.IRelPackagePortPoundService;
import com.ruoyi.transport.service.IShipPackageService;
import com.ruoyi.transport.service.ITransportPanelService;
import org.springframework.stereotype.Service;
import com.ruoyi.transport.mapper.PortPoundMapper;
import com.ruoyi.transport.service.IPortPoundService;
import com.ruoyi.common.utils.RequestThreadLocalUtil;

import javax.annotation.Resource;

/**
 * 港口过磅Service业务层处理
 * 
 * @author hongru
 * @date 2023-12-14
 */
@Service
public class PortPoundServiceImpl implements IPortPoundService {
    @Resource
    private PortPoundMapper portPoundMapper;

    @Resource
    private ITransportPanelService transportPanelService;

    @Resource
    private IRelPackagePortPoundService relPackagePortPoundService;

    @Resource
    private IShipPackageService shipPackageService;

    @Override
    public PortPoundWrapper wrapper(PortPound storeOutboundDetail) {
        PortPoundWrapper wrapper = new PortPoundWrapper();
        wrapper.copySource(storeOutboundDetail);
        wrapper.setTransportPanelInfo(transportPanelService.wrapper(transportPanelService.selectTransportPanelById(wrapper.getTransportPanelId())));
        RelPackagePortPound relQuery = new RelPackagePortPound();
        relQuery.setPortPoundId(wrapper.getId());
        wrapper.setShipPackageList(relPackagePortPoundService.selectRelPackagePortPoundList(relQuery)
                .stream()
                .map(RelPackagePortPound::getPackageId)
                .map(shipPackageService::selectShipPackageById)
                .map(shipPackageService::wrapper)
                .collect(Collectors.toList()));
        return wrapper;
    }

    /**
     * 查询港口过磅
     * 
     * @param id 港口过磅主键
     * @return 港口过磅
     */
    @Override
    public PortPound selectPortPoundById(Long id) {
        return portPoundMapper.selectPortPoundById(id);
    }

    /**
     * 查询港口过磅列表
     * 
     * @param portPound 港口过磅
     * @return 港口过磅
     */
    @Override
    public List<PortPound> selectPortPoundList(PortPound portPound) {
        return portPoundMapper.selectPortPoundList(portPound);
    }


    /**
     * 查询港口过磅列表
     *
     * @param  ids
     * @return 港口过磅集合
     */
    @Override
    public List<PortPound> selectPortPoundListByIds(Long[] ids){
        return portPoundMapper.selectPortPoundListByIds(ids);
    }

    /**
     * 新增港口过磅
     * 
     * @param portPound 港口过磅
     * @return 结果
     */
    @Transient
    @Override
    public PortPoundWrapper insertPortPound(PortPoundWrapper portPound) {
        portPound.setCreateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        portPound.setCreateTime(DateUtils.getNowDate());
        portPound.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        portPound.setUpdateTime(DateUtils.getNowDate());
        portPoundMapper.insertPortPound(portPound);
        for (ShipPackageWrapper shipPackage : portPound.getShipPackageList()) {
            relPackagePortPoundService.insertRelPackagePortPound(new RelPackagePortPound(shipPackage.getId(), portPound.getId()));
        }
        return portPound;
    }

    /**
     * 修改港口过磅
     * 
     * @param portPound 港口过磅
     * @return 结果
     */
    @Transient
    @Override
    public PortPoundWrapper updatePortPound(PortPoundWrapper portPound) {
        portPound.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        portPound.setUpdateTime(DateUtils.getNowDate());
        portPoundMapper.updatePortPound(portPound);
        RelPackagePortPound relQuery = new RelPackagePortPound();
        relQuery.setPortPoundId(portPound.getId());
        relPackagePortPoundService.deleteRelPackagePortPoundByPortPoundId(portPound.getId());
        portPound.getShipPackageList().stream().map(ShipPackage::getId).forEach(packageId -> relPackagePortPoundService.insertRelPackagePortPound(new RelPackagePortPound(packageId, portPound.getId())));
        return portPound;
    }

    /**
     * 批量删除港口过磅
     * 
     * @param ids 需要删除的港口过磅主键
     * @return 结果
     */
    @Transient
    @Override
    public int deletePortPoundByIds(Long[] ids) {
        relPackagePortPoundService.deleteRelPackagePortPoundByPortPoundIds(ids);
        return portPoundMapper.deletePortPoundByIds(ids);
    }

    /**
     * 删除港口过磅信息
     * 
     * @param id 港口过磅主键
     * @return 结果
     */
    @Transient
    @Override
    public int deletePortPoundById(Long id) {
        relPackagePortPoundService.deleteRelPackagePortPoundByPortPoundId(id);
        return portPoundMapper.deletePortPoundById(id);
    }
}
