package com.ruoyi.transport.service.impl;

import java.util.List;

import com.ruoyi.basic.service.IPortService;
import com.ruoyi.basic.service.IProductService;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.purchase.service.IPurchaseOrderService;
import com.ruoyi.store.service.IStoreUnitService;
import com.ruoyi.transport.domain.TransportPanelWrapper;
import org.springframework.stereotype.Service;
import com.ruoyi.transport.mapper.TransportPanelMapper;
import com.ruoyi.transport.domain.TransportPanel;
import com.ruoyi.transport.service.ITransportPanelService;
import com.ruoyi.common.utils.RequestThreadLocalUtil;

import javax.annotation.Resource;

/**
 * 运输面板Service业务层处理
 * 
 * @author hongru
 * @date 2023-12-10
 */
@Service
public class TransportPanelServiceImpl implements ITransportPanelService {
    @Resource
    private TransportPanelMapper transportPanelMapper;

    @Resource
    private IPurchaseOrderService purchaseOrderService;

    @Resource
    private IProductService productService;

    @Resource
    private IStoreUnitService storeUnitService;

    @Resource
    private IPortService portService;


    @Override
    public TransportPanelWrapper wrapper(TransportPanel transportPanel) {
        TransportPanelWrapper wrapper = new TransportPanelWrapper();
        wrapper.copySource(transportPanel);
        wrapper.setPurchaseOrderInfo(purchaseOrderService.wrapper(purchaseOrderService.selectPurchaseOrderById(wrapper.getPurchaseOrderId())));
        wrapper.setProductInfo(productService.selectProductById(wrapper.getProductId()));
        wrapper.setOutsetStoreUnitInfo(storeUnitService.wrapper(storeUnitService.selectStoreUnitById(wrapper.getOutsetId())));
        if ("仓库".equals(wrapper.getDestinationType())) {
            wrapper.setDestinationStoreUnitInfo(storeUnitService.wrapper(storeUnitService.selectStoreUnitById(wrapper.getDestinationId())));
        } else if ("码头".equals(wrapper.getDestinationType())){
            wrapper.setDestinationPortInfo(portService.wrapper(portService.selectPortById(wrapper.getDestinationId())));
        }
        return wrapper;
    }

    /**
     * 查询运输面板
     * 
     * @param id 运输面板主键
     * @return 运输面板
     */
    @Override
    public TransportPanel selectTransportPanelById(Long id) {
        return transportPanelMapper.selectTransportPanelById(id);
    }

    /**
     * 查询运输面板列表
     * 
     * @param transportPanel 运输面板
     * @return 运输面板
     */
    @Override
    public List<TransportPanel> selectTransportPanelList(TransportPanel transportPanel) {
        return transportPanelMapper.selectTransportPanelList(transportPanel);
    }

    /**
     * 新增运输面板
     * 
     * @param transportPanel 运输面板
     * @return 结果
     */
    @Override
    public TransportPanel insertTransportPanel(TransportPanel transportPanel) {
        transportPanel.setCreateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        transportPanel.setCreateTime(DateUtils.getNowDate());
        transportPanel.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        transportPanel.setUpdateTime(DateUtils.getNowDate());
        transportPanelMapper.insertTransportPanel(transportPanel);
        return transportPanel;
    }

    /**
     * 修改运输面板
     * 
     * @param transportPanel 运输面板
     * @return 结果
     */
    @Override
    public TransportPanel updateTransportPanel(TransportPanel transportPanel) {
        transportPanel.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        transportPanel.setUpdateTime(DateUtils.getNowDate());
        transportPanelMapper.updateTransportPanel(transportPanel);
        return transportPanel;
    }

    /**
     * 批量删除运输面板
     * 
     * @param ids 需要删除的运输面板主键
     * @return 结果
     */
    @Override
    public int deleteTransportPanelByIds(Long[] ids) {
        return transportPanelMapper.deleteTransportPanelByIds(ids);
    }

    /**
     * 删除运输面板信息
     * 
     * @param id 运输面板主键
     * @return 结果
     */
    @Override
    public int deleteTransportPanelById(Long id) {
        return transportPanelMapper.deleteTransportPanelById(id);
    }
}
