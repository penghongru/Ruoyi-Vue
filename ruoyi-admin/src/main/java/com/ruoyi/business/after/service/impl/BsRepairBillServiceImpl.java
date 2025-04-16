package com.ruoyi.business.after.service.impl;

import com.ruoyi.business.after.domain.BsRepairBill;
import com.ruoyi.business.after.mapper.BsRepairBillMapper;
import com.ruoyi.business.after.service.IBsRepairBillService;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.utils.uuid.Seq;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;

/**
 * 维修单Service业务层处理
 *
 * @author hongru
 * @date 2025-04-15
 */
@Service
public class BsRepairBillServiceImpl implements IBsRepairBillService {
    @Resource
    private BsRepairBillMapper bsRepairBillMapper;

    /**
     * 查询维修单
     *
     * @param id 维修单主键
     * @return 维修单
     */
    @Override
    public BsRepairBill selectBsRepairBillById(Long id) {
        return bsRepairBillMapper.selectBsRepairBillById(id);
    }

    /**
     * 查询维修单列表
     *
     * @param bsRepairBill 维修单
     * @return 维修单
     */
    @Override
    public List<BsRepairBill> selectBsRepairBillList(BsRepairBill bsRepairBill) {
        return bsRepairBillMapper.selectBsRepairBillList(bsRepairBill);
    }

    /**
     * 新增维修单
     *
     * @param bsRepairBill 维修单
     * @return 结果
     */
    @Override
    public int insertBsRepairBill(BsRepairBill bsRepairBill) {
        bsRepairBill.setCode(Seq.getId());
        return bsRepairBillMapper.insertBsRepairBill(bsRepairBill);
    }

    @Transactional
    @Override
    public int insertBsRepairBillBatch(List<BsRepairBill> bsRepairBillList) {
        return StreamUtil.of(bsRepairBillList)
                .mapToInt(this::insertBsRepairBill)
                .sum();
    }

    /**
     * 修改维修单
     *
     * @param bsRepairBill 维修单
     * @return 结果
     */
    @Override
    public int updateBsRepairBill(BsRepairBill bsRepairBill) {
        return bsRepairBillMapper.updateBsRepairBill(bsRepairBill);
    }

    @Transactional
    @Override
    public int updateBsRepairBillBatch(List<BsRepairBill> bsRepairBillList) {
        return StreamUtil.of(bsRepairBillList)
                .mapToInt(this::updateBsRepairBill)
                .sum();
    }

    /**
     * 批量删除维修单
     *
     * @param ids 需要删除的维修单主键
     * @return 结果
     */
    @Override
    public int deleteBsRepairBillByIds(Long[] ids) {
        return bsRepairBillMapper.deleteBsRepairBillByIds(ids);
    }

    /**
     * 删除维修单信息
     *
     * @param id 维修单主键
     * @return 结果
     */
    @Override
    public int deleteBsRepairBillById(Long id) {
        return bsRepairBillMapper.deleteBsRepairBillById(id);
    }
}
