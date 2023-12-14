package com.ruoyi.transport.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.transport.domain.ShipPackageFeeWrapper;
import com.ruoyi.transport.service.IShipPackageService;
import org.springframework.stereotype.Service;
import com.ruoyi.transport.mapper.ShipPackageFeeMapper;
import com.ruoyi.transport.domain.ShipPackageFee;
import com.ruoyi.transport.service.IShipPackageFeeService;
import com.ruoyi.common.utils.RequestThreadLocalUtil;

import javax.annotation.Resource;

/**
 * 集装箱费用Service业务层处理
 * 
 * @author hongru
 * @date 2023-12-15
 */
@Service
public class ShipPackageFeeServiceImpl implements IShipPackageFeeService {
    @Resource
    private ShipPackageFeeMapper shipPackageFeeMapper;

    @Resource
    private IShipPackageService shipPackageService;

    @Override
    public ShipPackageFeeWrapper wrapper(ShipPackageFee ship) {
        ShipPackageFeeWrapper wrapper = new ShipPackageFeeWrapper();
        wrapper.copySource(ship);
        wrapper.setShipPackageInfo(shipPackageService.wrapper(shipPackageService.selectShipPackageById(wrapper.getPackageId())));
        return wrapper;
    }

    /**
     * 查询集装箱费用
     * 
     * @param id 集装箱费用主键
     * @return 集装箱费用
     */
    @Override
    public ShipPackageFee selectShipPackageFeeById(Long id) {
        return shipPackageFeeMapper.selectShipPackageFeeById(id);
    }

    /**
     * 查询集装箱费用列表
     * 
     * @param shipPackageFee 集装箱费用
     * @return 集装箱费用
     */
    @Override
    public List<ShipPackageFee> selectShipPackageFeeList(ShipPackageFee shipPackageFee) {
        return shipPackageFeeMapper.selectShipPackageFeeList(shipPackageFee);
    }


    /**
     * 查询集装箱费用列表
     *
     * @param  ids
     * @return 集装箱费用集合
     */
    @Override
    public List<ShipPackageFee> selectShipPackageFeeListByIds(Long[] ids){
        return shipPackageFeeMapper.selectShipPackageFeeListByIds(ids);
    }

    /**
     * 新增集装箱费用
     * 
     * @param shipPackageFee 集装箱费用
     * @return 结果
     */
    @Override
    public ShipPackageFee insertShipPackageFee(ShipPackageFee shipPackageFee) {
        shipPackageFee.setCreateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        shipPackageFee.setCreateTime(DateUtils.getNowDate());
        shipPackageFee.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        shipPackageFee.setUpdateTime(DateUtils.getNowDate());
        shipPackageFeeMapper.insertShipPackageFee(shipPackageFee);
        return shipPackageFee;
    }

    /**
     * 修改集装箱费用
     * 
     * @param shipPackageFee 集装箱费用
     * @return 结果
     */
    @Override
    public ShipPackageFee updateShipPackageFee(ShipPackageFee shipPackageFee) {
        shipPackageFee.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        shipPackageFee.setUpdateTime(DateUtils.getNowDate());
        shipPackageFeeMapper.updateShipPackageFee(shipPackageFee);
        return shipPackageFee;
    }

    /**
     * 批量删除集装箱费用
     * 
     * @param ids 需要删除的集装箱费用主键
     * @return 结果
     */
    @Override
    public int deleteShipPackageFeeByIds(Long[] ids) {
        return shipPackageFeeMapper.deleteShipPackageFeeByIds(ids);
    }

    /**
     * 删除集装箱费用信息
     * 
     * @param id 集装箱费用主键
     * @return 结果
     */
    @Override
    public int deleteShipPackageFeeById(Long id) {
        return shipPackageFeeMapper.deleteShipPackageFeeById(id);
    }
}
