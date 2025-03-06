package com.ruoyi.transport.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.transport.mapper.LandTransportOrderMapper;
import com.ruoyi.transport.domain.LandTransportOrder;
import com.ruoyi.transport.service.ILandTransportOrderService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 陆运单Service业务层处理
 *
 * @author hongru
 * @date 2025-03-07
 */
@Service
public class LandTransportOrderServiceImpl implements ILandTransportOrderService {
    @Resource
    private LandTransportOrderMapper landTransportOrderMapper;

    /**
     * 查询陆运单
     *
     * @param id 陆运单主键
     * @return 陆运单
     */
    @Override
    public LandTransportOrder selectLandTransportOrderById(Long id) {
        return landTransportOrderMapper.selectLandTransportOrderById(id);
    }

    /**
     * 查询陆运单列表
     *
     * @param landTransportOrder 陆运单
     * @return 陆运单
     */
    @Override
    public List<LandTransportOrder> selectLandTransportOrderList(LandTransportOrder landTransportOrder) {
        return landTransportOrderMapper.selectLandTransportOrderList(landTransportOrder);
    }

    /**
     * 新增陆运单
     *
     * @param landTransportOrder 陆运单
     * @return 结果
     */
    @Override
    public int insertLandTransportOrder(LandTransportOrder landTransportOrder) {
        return landTransportOrderMapper.insertLandTransportOrder(landTransportOrder);
    }

    @Transactional
    @Override
    public int insertLandTransportOrderBatch(List<LandTransportOrder> landTransportOrderList) {
        return StreamUtil.of(landTransportOrderList)
                .mapToInt(this::insertLandTransportOrder)
                .sum();
    }

    /**
     * 修改陆运单
     *
     * @param landTransportOrder 陆运单
     * @return 结果
     */
    @Override
    public int updateLandTransportOrder(LandTransportOrder landTransportOrder) {
        return landTransportOrderMapper.updateLandTransportOrder(landTransportOrder);
    }

    @Transactional
    @Override
    public int updateLandTransportOrderBatch(List<LandTransportOrder> landTransportOrderList) {
        return StreamUtil.of(landTransportOrderList)
                .mapToInt(this::updateLandTransportOrder)
                .sum();
    }

    /**
     * 批量删除陆运单
     *
     * @param ids 需要删除的陆运单主键
     * @return 结果
     */
    @Override
    public int deleteLandTransportOrderByIds(Long[] ids) {
        return landTransportOrderMapper.deleteLandTransportOrderByIds(ids);
    }

    /**
     * 删除陆运单信息
     *
     * @param id 陆运单主键
     * @return 结果
     */
    @Override
    public int deleteLandTransportOrderById(Long id) {
        return landTransportOrderMapper.deleteLandTransportOrderById(id);
    }
}
