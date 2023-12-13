package com.ruoyi.transport.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.transport.domain.ShipPackageInspectionWrapper;
import com.ruoyi.transport.service.IFleetService;
import com.ruoyi.transport.service.IShipCompanyService;
import com.ruoyi.transport.service.IShipPackageService;
import org.springframework.stereotype.Service;
import com.ruoyi.transport.mapper.ShipPackageInspectionMapper;
import com.ruoyi.transport.domain.ShipPackageInspection;
import com.ruoyi.transport.service.IShipPackageInspectionService;
import com.ruoyi.common.utils.RequestThreadLocalUtil;

import javax.annotation.Resource;

/**
 * 装箱质检Service业务层处理
 * 
 * @author hongru
 * @date 2023-12-13
 */
@Service
public class ShipPackageInspectionServiceImpl implements IShipPackageInspectionService {
    @Resource
    private ShipPackageInspectionMapper shipPackageInspectionMapper;

    @Resource
    private IShipCompanyService shipCompanyService;

    @Resource
    private IFleetService fleetService;

    @Resource
    private IShipPackageService shipPackageService;

    @Override
    public ShipPackageInspectionWrapper wrapper(ShipPackageInspection shipPackageInspection) {
        ShipPackageInspectionWrapper wrapper = new ShipPackageInspectionWrapper();
        wrapper.copySource(shipPackageInspection);
        wrapper.setShipPackageInfo(shipPackageService.wrapper(shipPackageService.selectShipPackageById(wrapper.getPackageId())));
        wrapper.setShipCompanyInfo(shipCompanyService.wrapper(shipCompanyService.selectShipCompanyById(wrapper.getShipCompanyId())));
        wrapper.setFleetInfo(fleetService.wrapper(fleetService.selectFleetById(wrapper.getFleetId())));
        return wrapper;
    }

    /**
     * 查询装箱质检
     * 
     * @param id 装箱质检主键
     * @return 装箱质检
     */
    @Override
    public ShipPackageInspection selectShipPackageInspectionById(Long id) {
        return shipPackageInspectionMapper.selectShipPackageInspectionById(id);
    }

    /**
     * 查询装箱质检列表
     * 
     * @param shipPackageInspection 装箱质检
     * @return 装箱质检
     */
    @Override
    public List<ShipPackageInspection> selectShipPackageInspectionList(ShipPackageInspection shipPackageInspection) {
        return shipPackageInspectionMapper.selectShipPackageInspectionList(shipPackageInspection);
    }


    /**
     * 查询装箱质检列表
     *
     * @param  ids
     * @return 装箱质检集合
     */
    @Override
    public List<ShipPackageInspection> selectShipPackageInspectionListByIds(Long[] ids){
        return shipPackageInspectionMapper.selectShipPackageInspectionListByIds(ids);
    }

    /**
     * 新增装箱质检
     * 
     * @param shipPackageInspection 装箱质检
     * @return 结果
     */
    @Override
    public ShipPackageInspection insertShipPackageInspection(ShipPackageInspection shipPackageInspection) {
        shipPackageInspection.setCreateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        shipPackageInspection.setCreateTime(DateUtils.getNowDate());
        shipPackageInspection.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        shipPackageInspection.setUpdateTime(DateUtils.getNowDate());
        shipPackageInspectionMapper.insertShipPackageInspection(shipPackageInspection);
        return shipPackageInspection;
    }

    /**
     * 修改装箱质检
     * 
     * @param shipPackageInspection 装箱质检
     * @return 结果
     */
    @Override
    public ShipPackageInspection updateShipPackageInspection(ShipPackageInspection shipPackageInspection) {
        shipPackageInspection.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        shipPackageInspection.setUpdateTime(DateUtils.getNowDate());
        shipPackageInspectionMapper.updateShipPackageInspection(shipPackageInspection);
        return shipPackageInspection;
    }

    /**
     * 批量删除装箱质检
     * 
     * @param ids 需要删除的装箱质检主键
     * @return 结果
     */
    @Override
    public int deleteShipPackageInspectionByIds(Long[] ids) {
        return shipPackageInspectionMapper.deleteShipPackageInspectionByIds(ids);
    }

    /**
     * 删除装箱质检信息
     * 
     * @param id 装箱质检主键
     * @return 结果
     */
    @Override
    public int deleteShipPackageInspectionById(Long id) {
        return shipPackageInspectionMapper.deleteShipPackageInspectionById(id);
    }
}
