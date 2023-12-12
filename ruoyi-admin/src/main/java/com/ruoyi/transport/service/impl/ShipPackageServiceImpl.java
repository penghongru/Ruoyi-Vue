package com.ruoyi.transport.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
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
     * @param  ids
     * @return 集装箱集合
     */
    @Override
    public List<ShipPackage> selectShipPackageListByIds(Long[] ids){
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
