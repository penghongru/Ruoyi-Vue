package com.ruoyi.transport.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.system.service.ISysUserService;
import com.ruoyi.transport.domain.ShipUnloadWrapper;
import com.ruoyi.transport.service.IShipPackageService;
import org.springframework.stereotype.Service;
import com.ruoyi.transport.mapper.ShipUnloadMapper;
import com.ruoyi.transport.domain.ShipUnload;
import com.ruoyi.transport.service.IShipUnloadService;
import com.ruoyi.common.utils.RequestThreadLocalUtil;

import javax.annotation.Resource;

/**
 * 卸船Service业务层处理
 * 
 * @author hongru
 * @date 2023-12-13
 */
@Service
public class ShipUnloadServiceImpl implements IShipUnloadService {
    @Resource
    private ShipUnloadMapper shipUnloadMapper;

    @Resource
    private ISysUserService sysUserService;

    @Resource
    private IShipPackageService shipPackageService;

    @Override
    public ShipUnloadWrapper wrapper(ShipUnload ship) {
        ShipUnloadWrapper wrapper = new ShipUnloadWrapper();
        wrapper.copySource(ship);
        wrapper.setPrincipalInfo(sysUserService.selectUserById(wrapper.getPrincipal()));
        wrapper.setShipPackageInfo(shipPackageService.wrapper(shipPackageService.selectShipPackageById(wrapper.getPackageId())));
        return wrapper;
    }

    /**
     * 查询卸船
     * 
     * @param id 卸船主键
     * @return 卸船
     */
    @Override
    public ShipUnload selectShipUnloadById(Long id) {
        return shipUnloadMapper.selectShipUnloadById(id);
    }

    /**
     * 查询卸船列表
     * 
     * @param shipUnload 卸船
     * @return 卸船
     */
    @Override
    public List<ShipUnload> selectShipUnloadList(ShipUnload shipUnload) {
        return shipUnloadMapper.selectShipUnloadList(shipUnload);
    }


    /**
     * 查询卸船列表
     *
     * @param  ids
     * @return 卸船集合
     */
    @Override
    public List<ShipUnload> selectShipUnloadListByIds(Long[] ids){
        return shipUnloadMapper.selectShipUnloadListByIds(ids);
    }

    /**
     * 新增卸船
     * 
     * @param shipUnload 卸船
     * @return 结果
     */
    @Override
    public ShipUnload insertShipUnload(ShipUnload shipUnload) {
        shipUnload.setCreateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        shipUnload.setCreateTime(DateUtils.getNowDate());
        shipUnload.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        shipUnload.setUpdateTime(DateUtils.getNowDate());
        shipUnloadMapper.insertShipUnload(shipUnload);
        return shipUnload;
    }

    /**
     * 修改卸船
     * 
     * @param shipUnload 卸船
     * @return 结果
     */
    @Override
    public ShipUnload updateShipUnload(ShipUnload shipUnload) {
        shipUnload.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        shipUnload.setUpdateTime(DateUtils.getNowDate());
        shipUnloadMapper.updateShipUnload(shipUnload);
        return shipUnload;
    }

    /**
     * 批量删除卸船
     * 
     * @param ids 需要删除的卸船主键
     * @return 结果
     */
    @Override
    public int deleteShipUnloadByIds(Long[] ids) {
        return shipUnloadMapper.deleteShipUnloadByIds(ids);
    }

    /**
     * 删除卸船信息
     * 
     * @param id 卸船主键
     * @return 结果
     */
    @Override
    public int deleteShipUnloadById(Long id) {
        return shipUnloadMapper.deleteShipUnloadById(id);
    }
}
