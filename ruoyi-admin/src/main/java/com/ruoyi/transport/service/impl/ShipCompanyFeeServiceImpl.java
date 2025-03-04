package com.ruoyi.transport.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.transport.mapper.ShipCompanyFeeMapper;
import com.ruoyi.transport.domain.ShipCompanyFee;
import com.ruoyi.transport.service.IShipCompanyFeeService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 海运公司启运港固定费用Service业务层处理
 *
 * @author hongru
 * @date 2025-03-04
 */
@Service
public class ShipCompanyFeeServiceImpl implements IShipCompanyFeeService {
    @Resource
    private ShipCompanyFeeMapper shipCompanyFeeMapper;

    /**
     * 查询海运公司启运港固定费用
     *
     * @param id 海运公司启运港固定费用主键
     * @return 海运公司启运港固定费用
     */
    @Override
    public ShipCompanyFee selectShipCompanyFeeById(Long id) {
        return shipCompanyFeeMapper.selectShipCompanyFeeById(id);
    }

    /**
     * 查询海运公司启运港固定费用列表
     *
     * @param shipCompanyFee 海运公司启运港固定费用
     * @return 海运公司启运港固定费用
     */
    @Override
    public List<ShipCompanyFee> selectShipCompanyFeeList(ShipCompanyFee shipCompanyFee) {
        return shipCompanyFeeMapper.selectShipCompanyFeeList(shipCompanyFee);
    }

    /**
     * 新增海运公司启运港固定费用
     *
     * @param shipCompanyFee 海运公司启运港固定费用
     * @return 结果
     */
    @Override
    public int insertShipCompanyFee(ShipCompanyFee shipCompanyFee) {
        return shipCompanyFeeMapper.insertShipCompanyFee(shipCompanyFee);
    }

    @Transactional
    @Override
    public int insertShipCompanyFeeBatch(List<ShipCompanyFee> shipCompanyFeeList) {
        return StreamUtil.of(shipCompanyFeeList)
                .mapToInt(this::insertShipCompanyFee)
                .sum();
    }

    /**
     * 修改海运公司启运港固定费用
     *
     * @param shipCompanyFee 海运公司启运港固定费用
     * @return 结果
     */
    @Override
    public int updateShipCompanyFee(ShipCompanyFee shipCompanyFee) {
        return shipCompanyFeeMapper.updateShipCompanyFee(shipCompanyFee);
    }

    @Transactional
    @Override
    public int updateShipCompanyFeeBatch(List<ShipCompanyFee> shipCompanyFeeList) {
        return StreamUtil.of(shipCompanyFeeList)
                .mapToInt(this::updateShipCompanyFee)
                .sum();
    }

    /**
     * 批量删除海运公司启运港固定费用
     *
     * @param ids 需要删除的海运公司启运港固定费用主键
     * @return 结果
     */
    @Override
    public int deleteShipCompanyFeeByIds(Long[] ids) {
        return shipCompanyFeeMapper.deleteShipCompanyFeeByIds(ids);
    }

    /**
     * 删除海运公司启运港固定费用信息
     *
     * @param id 海运公司启运港固定费用主键
     * @return 结果
     */
    @Override
    public int deleteShipCompanyFeeById(Long id) {
        return shipCompanyFeeMapper.deleteShipCompanyFeeById(id);
    }
}
