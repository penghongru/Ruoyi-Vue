package com.ruoyi.business.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;

import java.util.ArrayList;

import com.ruoyi.common.utils.StringUtils;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.business.domain.GwFactorySalesLedgerDetail;
import com.ruoyi.business.mapper.GwFactorySalesLedgerMapper;
import com.ruoyi.business.domain.GwFactorySalesLedger;
import com.ruoyi.business.service.IGwFactorySalesLedgerService;

import javax.annotation.Resource;

import org.springframework.transaction.annotation.Transactional;

/**
 * 工厂销售收入台账Service业务层处理
 *
 * @author hongru
 * @date 2025-02-15
 */
@Service
public class GwFactorySalesLedgerServiceImpl implements IGwFactorySalesLedgerService {
    @Resource
    private GwFactorySalesLedgerMapper gwFactorySalesLedgerMapper;

    /**
     * 查询工厂销售收入台账
     *
     * @param id 工厂销售收入台账主键
     * @return 工厂销售收入台账
     */
    @Override
    public GwFactorySalesLedger selectGwFactorySalesLedgerById(Long id) {
        return gwFactorySalesLedgerMapper.selectGwFactorySalesLedgerById(id);
    }

    /**
     * 查询工厂销售收入台账列表
     *
     * @param gwFactorySalesLedger 工厂销售收入台账
     * @return 工厂销售收入台账
     */
    @Override
    public List<GwFactorySalesLedger> selectGwFactorySalesLedgerList(GwFactorySalesLedger gwFactorySalesLedger) {
        return gwFactorySalesLedgerMapper.selectGwFactorySalesLedgerList(gwFactorySalesLedger);
    }

    /**
     * 新增工厂销售收入台账
     *
     * @param gwFactorySalesLedger 工厂销售收入台账
     * @return 结果
     */
    @Transactional
    @Override
    public int insertGwFactorySalesLedger(GwFactorySalesLedger gwFactorySalesLedger) {
        int rows = gwFactorySalesLedgerMapper.insertGwFactorySalesLedger(gwFactorySalesLedger);
        insertGwFactorySalesLedgerDetail(gwFactorySalesLedger);
        return rows;
    }

    @Transactional
    @Override
    public int insertGwFactorySalesLedgerBatch(List<GwFactorySalesLedger> gwFactorySalesLedgerList) {
        return StreamUtil.of(gwFactorySalesLedgerList)
                .mapToInt(this::insertGwFactorySalesLedger)
                .sum();
    }

    /**
     * 修改工厂销售收入台账
     *
     * @param gwFactorySalesLedger 工厂销售收入台账
     * @return 结果
     */
    @Transactional
    @Override
    public int updateGwFactorySalesLedger(GwFactorySalesLedger gwFactorySalesLedger) {
        gwFactorySalesLedgerMapper.deleteGwFactorySalesLedgerDetailByLedgerId(gwFactorySalesLedger.getId());
        insertGwFactorySalesLedgerDetail(gwFactorySalesLedger);
        return gwFactorySalesLedgerMapper.updateGwFactorySalesLedger(gwFactorySalesLedger);
    }

    @Transactional
    @Override
    public int updateGwFactorySalesLedgerBatch(List<GwFactorySalesLedger> gwFactorySalesLedgerList) {
        return StreamUtil.of(gwFactorySalesLedgerList)
                .mapToInt(this::updateGwFactorySalesLedger)
                .sum();
    }

    /**
     * 批量删除工厂销售收入台账
     *
     * @param ids 需要删除的工厂销售收入台账主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteGwFactorySalesLedgerByIds(Long[] ids) {
        gwFactorySalesLedgerMapper.deleteGwFactorySalesLedgerDetailByLedgerIds(ids);
        return gwFactorySalesLedgerMapper.deleteGwFactorySalesLedgerByIds(ids);
    }

    /**
     * 删除工厂销售收入台账信息
     *
     * @param id 工厂销售收入台账主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteGwFactorySalesLedgerById(Long id) {
        gwFactorySalesLedgerMapper.deleteGwFactorySalesLedgerDetailByLedgerId(id);
        return gwFactorySalesLedgerMapper.deleteGwFactorySalesLedgerById(id);
    }

    @Override
    public Double sumSalesCount(GwFactorySalesLedger gwFactorySalesLedger) {
        return gwFactorySalesLedgerMapper.sumSalesCount(gwFactorySalesLedger);
    }

    @Override
    public Double sumSalesAmount(GwFactorySalesLedger gwFactorySalesLedger) {
        return gwFactorySalesLedgerMapper.sumSalesAmount(gwFactorySalesLedger);
    }

    @Override
    public Double sumReceiveAmount(GwFactorySalesLedger gwFactorySalesLedger) {
        return gwFactorySalesLedgerMapper.sumReceiveAmount(gwFactorySalesLedger);
    }

    /**
     * 新增工厂销售收入台账收款明细信息
     *
     * @param gwFactorySalesLedger 工厂销售收入台账对象
     */
    public void insertGwFactorySalesLedgerDetail(GwFactorySalesLedger gwFactorySalesLedger) {
        List<GwFactorySalesLedgerDetail> gwFactorySalesLedgerDetailList = gwFactorySalesLedger.getGwFactorySalesLedgerDetailList();
        Long id = gwFactorySalesLedger.getId();
        if (StringUtils.isNotNull(gwFactorySalesLedgerDetailList)) {
            List<GwFactorySalesLedgerDetail> list = new ArrayList<GwFactorySalesLedgerDetail>();
            for (GwFactorySalesLedgerDetail gwFactorySalesLedgerDetail : gwFactorySalesLedgerDetailList) {
                gwFactorySalesLedgerDetail.setLedgerId(id);
                gwFactorySalesLedgerDetail.setCreateBy(gwFactorySalesLedger.getCreateBy());
                gwFactorySalesLedgerDetail.setCreateTime(gwFactorySalesLedger.getCreateTime());
                gwFactorySalesLedgerDetail.setUpdateBy(gwFactorySalesLedger.getUpdateBy());
                gwFactorySalesLedgerDetail.setUpdateTime(gwFactorySalesLedger.getUpdateTime());
                list.add(gwFactorySalesLedgerDetail);
            }
            if (!list.isEmpty()) {
                gwFactorySalesLedgerMapper.batchGwFactorySalesLedgerDetail(list);
            }
        }
    }
}
