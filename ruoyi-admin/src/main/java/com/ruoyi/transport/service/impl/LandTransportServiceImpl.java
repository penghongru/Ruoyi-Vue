package com.ruoyi.transport.service.impl;

import java.util.List;
import java.util.Objects;

import com.ruoyi.basic.service.ICompanyService;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.purchase.service.IPurchaseOrderService;
import com.ruoyi.sell.service.ISalesOrderService;
import com.ruoyi.system.service.ISysUserService;
import com.ruoyi.transport.domain.LandTransportWrapper;
import com.ruoyi.transport.service.IContainerService;
import org.springframework.stereotype.Service;
import com.ruoyi.transport.mapper.LandTransportMapper;
import com.ruoyi.transport.domain.LandTransport;
import com.ruoyi.transport.service.ILandTransportService;
import com.ruoyi.common.utils.RequestThreadLocalUtil;

import javax.annotation.Resource;

/**
 * 陆运Service业务层处理
 * 
 * @author hongru
 * @date 2023-12-21
 */
@Service
public class LandTransportServiceImpl implements ILandTransportService {
    @Resource
    private LandTransportMapper landTransportMapper;

    @Resource
    private IPurchaseOrderService purchaseOrderService;

    @Resource
    private ISalesOrderService salesOrderService;

    @Resource
    private ICompanyService companyService;

    @Resource
    private ISysUserService sysUserService;

    @Resource
    private IContainerService containerService;

    @Override
    public LandTransportWrapper wrapper(LandTransport landTransport) {
        LandTransportWrapper wrapper = new LandTransportWrapper();
        wrapper.copySource(landTransport);
        if (Objects.nonNull(wrapper.getPurchaseOrderId())) {
            wrapper.setPurchaseOrderInfo(purchaseOrderService.wrapper(purchaseOrderService.selectPurchaseOrderById(wrapper.getPurchaseOrderId())));
        }
        if (Objects.nonNull(wrapper.getSalesOrderId())) {
            wrapper.setSalesOrderInfo(salesOrderService.wrapper(salesOrderService.selectSalesOrderById(wrapper.getSalesOrderId())));
        }
        if (Objects.nonNull(wrapper.getFleetId())) {
            wrapper.setFleetInfo(companyService.wrapper(companyService.selectCompanyById(wrapper.getFleetId())));
        }
        if (Objects.nonNull(wrapper.getContainerId())) {
            wrapper.setContainerInfo(containerService.selectContainerById(wrapper.getContainerId()));
        }
        if (Objects.nonNull(wrapper.getPrincipal())) {
            wrapper.setPrincipalInfo(sysUserService.selectUserById(wrapper.getPrincipal()));
        }
        if (Objects.nonNull(wrapper.getStartStoreId())) {
            wrapper.setStartStoreInfo(companyService.wrapper(companyService.selectCompanyById(wrapper.getStartStoreId())));
        }
        if (Objects.nonNull(wrapper.getStartPortId())) {
            wrapper.setStartPortInfo(companyService.wrapper(companyService.selectCompanyById(wrapper.getStartPortId())));
        }
        if (Objects.nonNull(wrapper.getTargetStoreId())) {
            wrapper.setTargetStoreInfo(companyService.wrapper(companyService.selectCompanyById(wrapper.getTargetStoreId())));
        }
        if (Objects.nonNull(wrapper.getTargetPortId())) {
            wrapper.setTargetPortInfo(companyService.wrapper(companyService.selectCompanyById(wrapper.getTargetPortId())));
        }
        return wrapper;
    }

    /**
     * 查询陆运
     * 
     * @param id 陆运主键
     * @return 陆运
     */
    @Override
    public LandTransport selectLandTransportById(Long id) {
        return landTransportMapper.selectLandTransportById(id);
    }

    /**
     * 查询陆运列表
     * 
     * @param landTransport 陆运
     * @return 陆运
     */
    @Override
    public List<LandTransport> selectLandTransportList(LandTransport landTransport) {
        return landTransportMapper.selectLandTransportList(landTransport);
    }


    /**
     * 查询陆运列表
     *
     * @param  ids
     * @return 陆运集合
     */
    @Override
    public List<LandTransport> selectLandTransportListByIds(Long[] ids){
        return landTransportMapper.selectLandTransportListByIds(ids);
    }

    /**
     * 新增陆运
     * 
     * @param landTransport 陆运
     * @return 结果
     */
    @Override
    public LandTransport insertLandTransport(LandTransport landTransport) {
        landTransport.setCreateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        landTransport.setCreateTime(DateUtils.getNowDate());
        landTransport.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        landTransport.setUpdateTime(DateUtils.getNowDate());
        landTransportMapper.insertLandTransport(landTransport);
        return landTransport;
    }

    /**
     * 修改陆运
     * 
     * @param landTransport 陆运
     * @return 结果
     */
    @Override
    public LandTransport updateLandTransport(LandTransport landTransport) {
        landTransport.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        landTransport.setUpdateTime(DateUtils.getNowDate());
        landTransportMapper.updateLandTransport(landTransport);
        return landTransport;
    }

    /**
     * 批量删除陆运
     * 
     * @param ids 需要删除的陆运主键
     * @return 结果
     */
    @Override
    public int deleteLandTransportByIds(Long[] ids) {
        return landTransportMapper.deleteLandTransportByIds(ids);
    }

    /**
     * 删除陆运信息
     * 
     * @param id 陆运主键
     * @return 结果
     */
    @Override
    public int deleteLandTransportById(Long id) {
        return landTransportMapper.deleteLandTransportById(id);
    }
}
