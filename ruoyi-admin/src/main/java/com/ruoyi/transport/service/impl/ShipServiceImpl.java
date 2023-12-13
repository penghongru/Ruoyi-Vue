package com.ruoyi.transport.service.impl;

import java.util.List;

import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.transport.domain.ShipWrapper;
import com.ruoyi.transport.service.IShipCompanyService;
import org.springframework.stereotype.Service;
import com.ruoyi.transport.mapper.ShipMapper;
import com.ruoyi.transport.domain.Ship;
import com.ruoyi.transport.service.IShipService;
import com.ruoyi.common.utils.RequestThreadLocalUtil;

import javax.annotation.Resource;

/**
 * 商船Service业务层处理
 * 
 * @author hongru
 * @date 2023-12-13
 */
@Service
public class ShipServiceImpl implements IShipService {
    @Resource
    private ShipMapper shipMapper;

    @Resource
    private IShipCompanyService shipCompanyService;

    @Override
    public ShipWrapper wrapper(Ship ship) {
        ShipWrapper wrapper = new ShipWrapper();
        wrapper.copySource(ship);
        wrapper.setShipCompanyInfo(shipCompanyService.wrapper(shipCompanyService.selectShipCompanyById(wrapper.getBelongs())));
        return wrapper;
    }

    /**
     * 查询商船
     * 
     * @param id 商船主键
     * @return 商船
     */
    @Override
    public Ship selectShipById(Long id) {
        return shipMapper.selectShipById(id);
    }

    /**
     * 查询商船列表
     * 
     * @param ship 商船
     * @return 商船
     */
    @Override
    public List<Ship> selectShipList(Ship ship) {
        return shipMapper.selectShipList(ship);
    }


    /**
     * 查询商船列表
     *
     * @param  ids
     * @return 商船集合
     */
    @Override
    public List<Ship> selectShipListByIds(Long[] ids){
        return shipMapper.selectShipListByIds(ids);
    }

    /**
     * 新增商船
     * 
     * @param ship 商船
     * @return 结果
     */
    @Override
    public Ship insertShip(Ship ship) {
        ship.setCreateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        ship.setCreateTime(DateUtils.getNowDate());
        ship.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        ship.setUpdateTime(DateUtils.getNowDate());
        shipMapper.insertShip(ship);
        return ship;
    }

    /**
     * 修改商船
     * 
     * @param ship 商船
     * @return 结果
     */
    @Override
    public Ship updateShip(Ship ship) {
        ship.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        ship.setUpdateTime(DateUtils.getNowDate());
        shipMapper.updateShip(ship);
        return ship;
    }

    /**
     * 批量删除商船
     * 
     * @param ids 需要删除的商船主键
     * @return 结果
     */
    @Override
    public int deleteShipByIds(Long[] ids) {
        return shipMapper.deleteShipByIds(ids);
    }

    /**
     * 删除商船信息
     * 
     * @param id 商船主键
     * @return 结果
     */
    @Override
    public int deleteShipById(Long id) {
        return shipMapper.deleteShipById(id);
    }
}
