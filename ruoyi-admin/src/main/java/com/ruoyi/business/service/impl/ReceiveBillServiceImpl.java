package com.ruoyi.business.service.impl;

import com.ruoyi.business.domain.ReceiveBill;
import com.ruoyi.business.mapper.ReceiveBillMapper;
import com.ruoyi.business.service.IReceiveBillService;
import com.ruoyi.common.utils.StreamUtil;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;

/**
 * 收款单Service业务层处理
 * 
 * @author hongru
 * @date 2024-03-01
 */
@Service
public class ReceiveBillServiceImpl implements IReceiveBillService {
    @Resource
    private ReceiveBillMapper receiveBillMapper;

    /**
     * 查询收款单
     * 
     * @param receiveBillId 收款单主键
     * @return 收款单
     */
    @Override
    public ReceiveBill selectReceiveBillByReceiveBillId(Long receiveBillId) {
        return receiveBillMapper.selectReceiveBillByReceiveBillId(receiveBillId);
    }

    /**
     * 查询收款单列表
     * 
     * @param receiveBill 收款单
     * @return 收款单
     */
    @Override
    public List<ReceiveBill> selectReceiveBillList(ReceiveBill receiveBill) {
        return receiveBillMapper.selectReceiveBillList(receiveBill);
    }

    /**
     * 新增收款单
     * 
     * @param receiveBill 收款单
     * @return 结果
     */
    @Override
    public int insertReceiveBill(ReceiveBill receiveBill) {
        return receiveBillMapper.insertReceiveBill(receiveBill);
    }

    @Transactional
    @Override
    public int insertReceiveBillBatch(List<ReceiveBill> receiveBillList) {
        return StreamUtil.of(receiveBillList)
                .mapToInt(this::insertReceiveBill)
                .sum();
    }

    /**
     * 修改收款单
     * 
     * @param receiveBill 收款单
     * @return 结果
     */
    @Override
    public int updateReceiveBill(ReceiveBill receiveBill) {
        return receiveBillMapper.updateReceiveBill(receiveBill);
    }

    @Transactional
    @Override
    public int updateReceiveBillBatch(List<ReceiveBill> receiveBillList) {
        return StreamUtil.of(receiveBillList)
                .mapToInt(this::updateReceiveBill)
                .sum();
    }

    /**
     * 批量删除收款单
     * 
     * @param receiveBillIds 需要删除的收款单主键
     * @return 结果
     */
    @Override
    public int deleteReceiveBillByReceiveBillIds(Long[] receiveBillIds) {
        return receiveBillMapper.deleteReceiveBillByReceiveBillIds(receiveBillIds);
    }

    /**
     * 删除收款单信息
     * 
     * @param receiveBillId 收款单主键
     * @return 结果
     */
    @Override
    public int deleteReceiveBillByReceiveBillId(Long receiveBillId) {
        return receiveBillMapper.deleteReceiveBillByReceiveBillId(receiveBillId);
    }
}
