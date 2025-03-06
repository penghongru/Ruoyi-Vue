package com.ruoyi.transport.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.transport.mapper.SeaTransportOrderMapper;
import com.ruoyi.transport.domain.SeaTransportOrder;
import com.ruoyi.transport.service.ISeaTransportOrderService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 海运单Service业务层处理
 *
 * @author hongru
 * @date 2025-03-07
 */
@Service
public class SeaTransportOrderServiceImpl implements ISeaTransportOrderService {
    @Resource
    private SeaTransportOrderMapper seaTransportOrderMapper;

    /**
     * 查询海运单
     *
     * @param id 海运单主键
     * @return 海运单
     */
    @Override
    public SeaTransportOrder selectSeaTransportOrderById(Long id) {
        return seaTransportOrderMapper.selectSeaTransportOrderById(id);
    }

    /**
     * 查询海运单列表
     *
     * @param seaTransportOrder 海运单
     * @return 海运单
     */
    @Override
    public List<SeaTransportOrder> selectSeaTransportOrderList(SeaTransportOrder seaTransportOrder) {
        return seaTransportOrderMapper.selectSeaTransportOrderList(seaTransportOrder);
    }

    /**
     * 新增海运单
     *
     * @param seaTransportOrder 海运单
     * @return 结果
     */
    @Override
    public int insertSeaTransportOrder(SeaTransportOrder seaTransportOrder) {
        return seaTransportOrderMapper.insertSeaTransportOrder(seaTransportOrder);
    }

    @Transactional
    @Override
    public int insertSeaTransportOrderBatch(List<SeaTransportOrder> seaTransportOrderList) {
        return StreamUtil.of(seaTransportOrderList)
                .mapToInt(this::insertSeaTransportOrder)
                .sum();
    }

    /**
     * 修改海运单
     *
     * @param seaTransportOrder 海运单
     * @return 结果
     */
    @Override
    public int updateSeaTransportOrder(SeaTransportOrder seaTransportOrder) {
        return seaTransportOrderMapper.updateSeaTransportOrder(seaTransportOrder);
    }

    @Transactional
    @Override
    public int updateSeaTransportOrderBatch(List<SeaTransportOrder> seaTransportOrderList) {
        return StreamUtil.of(seaTransportOrderList)
                .mapToInt(this::updateSeaTransportOrder)
                .sum();
    }

    /**
     * 批量删除海运单
     *
     * @param ids 需要删除的海运单主键
     * @return 结果
     */
    @Override
    public int deleteSeaTransportOrderByIds(Long[] ids) {
        return seaTransportOrderMapper.deleteSeaTransportOrderByIds(ids);
    }

    /**
     * 删除海运单信息
     *
     * @param id 海运单主键
     * @return 结果
     */
    @Override
    public int deleteSeaTransportOrderById(Long id) {
        return seaTransportOrderMapper.deleteSeaTransportOrderById(id);
    }
}
