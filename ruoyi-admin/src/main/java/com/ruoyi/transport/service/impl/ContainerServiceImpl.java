package com.ruoyi.transport.service.impl;

import java.util.List;
import java.util.Objects;

import com.ruoyi.basic.service.ICompanyService;
import com.ruoyi.basic.service.IProductService;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.store.service.IStoreOutboundService;
import com.ruoyi.store.service.IStoreStorageService;
import com.ruoyi.system.service.ISysUserService;
import com.ruoyi.transport.domain.ContainerWrapper;
import com.ruoyi.transport.service.ILandTransportService;
import com.ruoyi.transport.service.ISeaTransportService;
import org.springframework.stereotype.Service;
import com.ruoyi.transport.mapper.ContainerMapper;
import com.ruoyi.transport.domain.Container;
import com.ruoyi.transport.service.IContainerService;
import com.ruoyi.common.utils.RequestThreadLocalUtil;

import javax.annotation.Resource;

/**
 * 集装箱Service业务层处理
 * 
 * @author hongru
 * @date 2023-12-21
 */
@Service
public class ContainerServiceImpl implements IContainerService {
    @Resource
    private ContainerMapper containerMapper;

    @Resource
    private ICompanyService companyService;

    @Resource
    private ISysUserService sysUserService;

    @Resource
    private IStoreStorageService storageService;

    @Resource
    private IStoreOutboundService outboundService;

    @Resource
    private IProductService productService;

    @Resource
    private ILandTransportService landTransportService;

    @Resource
    private ISeaTransportService seaTransportService;

    @Override
    public ContainerWrapper wrapper(Container container) {
        ContainerWrapper wrapper = new ContainerWrapper();
        wrapper.copySource(container);
        if (Objects.nonNull(wrapper.getProductId())) {
            wrapper.setProductInfo(productService.selectProductById(wrapper.getProductId()));
        }
        if (Objects.nonNull(wrapper.getOutboundId())) {
            wrapper.setOutboundInfo(outboundService.wrapper(outboundService.selectStoreOutboundById(wrapper.getOutboundId())));
        }
        if (Objects.nonNull(wrapper.getPackagePrincipal())) {
            wrapper.setPackagePrincipalInfo(sysUserService.selectUserById(wrapper.getPackagePrincipal()));
        }
        if (Objects.nonNull(wrapper.getInspectPrincipal())) {
            wrapper.setInspectPrincipalInfo(sysUserService.selectUserById(wrapper.getInspectPrincipal()));
        }
        if (Objects.nonNull(wrapper.getStartStoreId())) {
            wrapper.setStartStoreInfo(companyService.wrapper(companyService.selectCompanyById(wrapper.getStartStoreId())));
        }
        if (Objects.nonNull(wrapper.getStartPortPoundPrincipal())) {
            wrapper.setStartPortPoundPrincipalInfo(sysUserService.selectUserById(wrapper.getStartPortPoundPrincipal()));
        }
        if (Objects.nonNull(wrapper.getStartPortId())) {
            wrapper.setStartPortInfo(companyService.wrapper(companyService.selectCompanyById(wrapper.getStartPortId())));
        }
        if (Objects.nonNull(wrapper.getTargetPortId())) {
            wrapper.setTargetPortInfo(companyService.wrapper(companyService.selectCompanyById(wrapper.getTargetPortId())));
        }
        if (Objects.nonNull(wrapper.getTargetPortPoundPrincipal())) {
            wrapper.setTargetPortPoundPrincipalInfo(sysUserService.selectUserById(wrapper.getTargetPortPoundPrincipal()));
        }
        if (Objects.nonNull(wrapper.getUnloadPrincipal())) {
            wrapper.setUnloadPrincipalInfo(sysUserService.selectUserById(wrapper.getUnloadPrincipal()));
        }
        if (Objects.nonNull(wrapper.getTargetStoreId())) {
            wrapper.setTargetStoreInfo(companyService.wrapper(companyService.selectCompanyById(wrapper.getTargetStoreId())));
        }
        if (Objects.nonNull(wrapper.getStorageId())) {
            wrapper.setStorageInfo(storageService.wrapper(storageService.selectStoreStorageById(wrapper.getStorageId())));
        }
        if (Objects.nonNull(wrapper.getStartLandTransportId())) {
            wrapper.setStartLandTransportInfo(landTransportService.wrapper(landTransportService.selectLandTransportById(wrapper.getStartLandTransportId())));
        }
        if (Objects.nonNull(wrapper.getTargetLandTransportId())) {
            wrapper.setTargetLandTransportInfo(landTransportService.wrapper(landTransportService.selectLandTransportById(wrapper.getTargetLandTransportId())));
        }
        if (Objects.nonNull(wrapper.getSeaTransportId())) {
            wrapper.setSeaTransportInfo(seaTransportService.wrapper(seaTransportService.selectSeaTransportById(wrapper.getSeaTransportId())));
        }
        return wrapper;
    }

    /**
     * 查询集装箱
     * 
     * @param id 集装箱主键
     * @return 集装箱
     */
    @Override
    public Container selectContainerById(Long id) {
        return containerMapper.selectContainerById(id);
    }

    /**
     * 查询集装箱列表
     * 
     * @param container 集装箱
     * @return 集装箱
     */
    @Override
    public List<Container> selectContainerList(Container container) {
        return containerMapper.selectContainerList(container);
    }


    /**
     * 查询集装箱列表
     *
     * @param  ids
     * @return 集装箱集合
     */
    @Override
    public List<Container> selectContainerListByIds(Long[] ids){
        return containerMapper.selectContainerListByIds(ids);
    }

    /**
     * 新增集装箱
     * 
     * @param container 集装箱
     * @return 结果
     */
    @Override
    public Container insertContainer(Container container) {
        container.setCreateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        container.setCreateTime(DateUtils.getNowDate());
        container.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        container.setUpdateTime(DateUtils.getNowDate());
        containerMapper.insertContainer(container);
        return container;
    }

    /**
     * 修改集装箱
     * 
     * @param container 集装箱
     * @return 结果
     */
    @Override
    public Container updateContainer(Container container) {
        container.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        container.setUpdateTime(DateUtils.getNowDate());
        containerMapper.updateContainer(container);
        return container;
    }

    /**
     * 批量删除集装箱
     * 
     * @param ids 需要删除的集装箱主键
     * @return 结果
     */
    @Override
    public int deleteContainerByIds(Long[] ids) {
        return containerMapper.deleteContainerByIds(ids);
    }

    /**
     * 删除集装箱信息
     * 
     * @param id 集装箱主键
     * @return 结果
     */
    @Override
    public int deleteContainerById(Long id) {
        return containerMapper.deleteContainerById(id);
    }
}
