package com.ruoyi.business.after.service.impl;

import java.util.List;

import com.ruoyi.common.utils.uuid.Seq;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.business.after.mapper.BsRevisitBillMapper;
import com.ruoyi.business.after.domain.BsRevisitBill;
import com.ruoyi.business.after.service.IBsRevisitBillService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 回访巡检保养Service业务层处理
 *
 * @author hongru
 * @date 2025-04-15
 */
@Service
public class BsRevisitBillServiceImpl implements IBsRevisitBillService {
    @Resource
    private BsRevisitBillMapper bsRevisitBillMapper;

    /**
     * 查询回访巡检保养
     *
     * @param id 回访巡检保养主键
     * @return 回访巡检保养
     */
    @Override
    public BsRevisitBill selectBsRevisitBillById(Long id) {
        return bsRevisitBillMapper.selectBsRevisitBillById(id);
    }

    /**
     * 查询回访巡检保养列表
     *
     * @param bsRevisitBill 回访巡检保养
     * @return 回访巡检保养
     */
    @Override
    public List<BsRevisitBill> selectBsRevisitBillList(BsRevisitBill bsRevisitBill) {
        return bsRevisitBillMapper.selectBsRevisitBillList(bsRevisitBill);
    }

    /**
     * 新增回访巡检保养
     *
     * @param bsRevisitBill 回访巡检保养
     * @return 结果
     */
    @Override
    public int insertBsRevisitBill(BsRevisitBill bsRevisitBill) {
        bsRevisitBill.setCode(Seq.getId());
        return bsRevisitBillMapper.insertBsRevisitBill(bsRevisitBill);
    }

    @Transactional
    @Override
    public int insertBsRevisitBillBatch(List<BsRevisitBill> bsRevisitBillList) {
        return StreamUtil.of(bsRevisitBillList)
                .mapToInt(this::insertBsRevisitBill)
                .sum();
    }

    /**
     * 修改回访巡检保养
     *
     * @param bsRevisitBill 回访巡检保养
     * @return 结果
     */
    @Override
    public int updateBsRevisitBill(BsRevisitBill bsRevisitBill) {
        return bsRevisitBillMapper.updateBsRevisitBill(bsRevisitBill);
    }

    @Transactional
    @Override
    public int updateBsRevisitBillBatch(List<BsRevisitBill> bsRevisitBillList) {
        return StreamUtil.of(bsRevisitBillList)
                .mapToInt(this::updateBsRevisitBill)
                .sum();
    }

    /**
     * 批量删除回访巡检保养
     *
     * @param ids 需要删除的回访巡检保养主键
     * @return 结果
     */
    @Override
    public int deleteBsRevisitBillByIds(Long[] ids) {
        return bsRevisitBillMapper.deleteBsRevisitBillByIds(ids);
    }

    /**
     * 删除回访巡检保养信息
     *
     * @param id 回访巡检保养主键
     * @return 结果
     */
    @Override
    public int deleteBsRevisitBillById(Long id) {
        return bsRevisitBillMapper.deleteBsRevisitBillById(id);
    }
}
