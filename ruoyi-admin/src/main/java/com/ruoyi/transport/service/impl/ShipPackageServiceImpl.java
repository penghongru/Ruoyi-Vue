package com.ruoyi.transport.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import com.ruoyi.basic.service.IPortService;
import com.ruoyi.basic.service.IProductService;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.store.service.IStoreUnitService;
import com.ruoyi.system.service.ISysUserService;
import com.ruoyi.transport.domain.ShipPackageWrapper;
import com.ruoyi.transport.service.IFleetService;
import com.ruoyi.transport.service.IShipOrderService;
import org.springframework.stereotype.Service;
import com.ruoyi.transport.mapper.ShipPackageMapper;
import com.ruoyi.transport.domain.ShipPackage;
import com.ruoyi.transport.service.IShipPackageService;
import com.ruoyi.common.utils.RequestThreadLocalUtil;

import javax.annotation.Resource;

/**
 * 集装箱Service业务层处理
 *
 * @author hongru
 * @date 2023-12-13
 */
@Service
public class ShipPackageServiceImpl implements IShipPackageService {
    @Resource
    private ShipPackageMapper shipPackageMapper;

    @Resource
    private ISysUserService userService;

    @Resource
    private IPortService portService;

    @Resource
    private IStoreUnitService storeUnitService;

    @Resource
    private IProductService productService;

    @Resource
    private IShipOrderService shipOrderService;

    @Resource
    private IFleetService fleetService;

    @Override
    public ShipPackageWrapper wrapper(ShipPackage shipPackage) {
        ShipPackageWrapper wrapper = new ShipPackageWrapper();
        wrapper.copySource(shipPackage);
        if (wrapper.getParentPackageId() != null) {
            wrapper.setParentPackageInfo(selectShipPackageById(wrapper.getParentPackageId()));
        }
        ShipPackage childQuery = new ShipPackage();
        childQuery.setParentPackageId(wrapper.getId());
        wrapper.setChildPackageList(selectShipPackageList(childQuery));
        wrapper.setProductInfo(productService.selectProductById(wrapper.getProductId()));
        wrapper.setShipOrderInfo(shipOrderService.wrapper(shipOrderService.selectShipOrderById(wrapper.getShipOrderId())));
        wrapper.setFleetInfo(fleetService.wrapper(fleetService.selectFleetById(wrapper.getFleetId())));
        if ("仓库".equals(wrapper.getPackagePlaceType())) {
            wrapper.setPackageStoreUnitInfo(storeUnitService.wrapper(storeUnitService.selectStoreUnitById(wrapper.getPackageStorageId())));
        } else if ("码头".equals(wrapper.getPackagePlaceType())) {
            wrapper.setPackagePortInfo(portService.wrapper(portService.selectPortById(wrapper.getPackagePortId())));
        }
        wrapper.setPortPoundPrincipalInfo(userService.selectUserById(wrapper.getPortPoundPrincipal()));
        wrapper.setStorePoundPrincipalInfo(userService.selectUserById(wrapper.getStorePoundPrincipal()));
        wrapper.setUnLoadPrincipalInfo(userService.selectUserById(wrapper.getUnloadPrincipal()));
        wrapper.setPackagePrincipalInfo(userService.selectUserById(wrapper.getPackagePrincipal()));
        return wrapper;
    }

    /**
     * 查询集装箱
     *
     * @param id 集装箱主键
     * @return 集装箱
     */
    @Override
    public ShipPackage selectShipPackageById(Long id) {
        return shipPackageMapper.selectShipPackageById(id);
    }

    /**
     * 查询集装箱列表
     *
     * @param shipPackage 集装箱
     * @return 集装箱
     */
    @Override
    public List<ShipPackage> selectShipPackageList(ShipPackage shipPackage) {
        return shipPackageMapper.selectShipPackageList(shipPackage);
    }


    /**
     * 查询集装箱列表
     *
     * @param ids
     * @return 集装箱集合
     */
    @Override
    public List<ShipPackage> selectShipPackageListByIds(Long[] ids) {
        return shipPackageMapper.selectShipPackageListByIds(ids);
    }

    /**
     * 新增集装箱
     *
     * @param shipPackage 集装箱
     * @return 结果
     */
    @Override
    public ShipPackage insertShipPackage(ShipPackage shipPackage) {
        shipPackage.setCreateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        shipPackage.setCreateTime(DateUtils.getNowDate());
        shipPackage.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        shipPackage.setUpdateTime(DateUtils.getNowDate());
        shipPackageMapper.insertShipPackage(shipPackage);
        return shipPackage;
    }

    /**
     * 修改集装箱
     *
     * @param shipPackage 集装箱
     * @return 结果
     */
    @Override
    public ShipPackage updateShipPackage(ShipPackage shipPackage) {
        shipPackage.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        shipPackage.setUpdateTime(DateUtils.getNowDate());
        shipPackageMapper.updateShipPackage(shipPackage);
        return shipPackage;
    }

    /**
     * 批量删除集装箱
     *
     * @param ids 需要删除的集装箱主键
     * @return 结果
     */
    @Override
    public int deleteShipPackageByIds(Long[] ids) {
        return shipPackageMapper.deleteShipPackageByIds(ids);
    }

    /**
     * 删除集装箱信息
     *
     * @param id 集装箱主键
     * @return 结果
     */
    @Override
    public int deleteShipPackageById(Long id) {
        return shipPackageMapper.deleteShipPackageById(id);
    }
}
