package com.ruoyi.business.approval.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import java.util.ArrayList;
import com.ruoyi.common.utils.StringUtils;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.business.approval.domain.BsApprovalOrderProcess;
import com.ruoyi.business.approval.mapper.BsApprovalOrderMapper;
import com.ruoyi.business.approval.domain.BsApprovalOrder;
import com.ruoyi.business.approval.service.IBsApprovalOrderService;

import javax.annotation.Resource;

/**
 * 审批单Service业务层处理
 *
 * @author hongru
 * @date 2025-04-04
 */
@Service
public class BsApprovalOrderServiceImpl implements IBsApprovalOrderService {
    @Resource
    private BsApprovalOrderMapper bsApprovalOrderMapper;

    /**
     * 查询审批单
     *
     * @param id 审批单主键
     * @return 审批单
     */
    @Override
    public BsApprovalOrder selectBsApprovalOrderById(Long id) {
        return bsApprovalOrderMapper.selectBsApprovalOrderById(id);
    }

    /**
     * 查询审批单列表
     *
     * @param bsApprovalOrder 审批单
     * @return 审批单
     */
    @Override
    public List<BsApprovalOrder> selectBsApprovalOrderList(BsApprovalOrder bsApprovalOrder) {
        return bsApprovalOrderMapper.selectBsApprovalOrderList(bsApprovalOrder);
    }

    /**
     * 新增审批单
     *
     * @param bsApprovalOrder 审批单
     * @return 结果
     */
    @Transactional
    @Override
    public int insertBsApprovalOrder(BsApprovalOrder bsApprovalOrder) {
        int rows = bsApprovalOrderMapper.insertBsApprovalOrder(bsApprovalOrder);
        insertBsApprovalOrderProcess(bsApprovalOrder);
        return rows;
    }

    @Transactional
    @Override
    public int insertBsApprovalOrderBatch(List<BsApprovalOrder> bsApprovalOrderList) {
        return StreamUtil.of(bsApprovalOrderList)
                .mapToInt(this::insertBsApprovalOrder)
                .sum();
    }

    /**
     * 修改审批单
     *
     * @param bsApprovalOrder 审批单
     * @return 结果
     */
    @Transactional
    @Override
    public int updateBsApprovalOrder(BsApprovalOrder bsApprovalOrder) {
        bsApprovalOrderMapper.deleteBsApprovalOrderProcessByApprovalOrderId(bsApprovalOrder.getId());
        insertBsApprovalOrderProcess(bsApprovalOrder);
        return bsApprovalOrderMapper.updateBsApprovalOrder(bsApprovalOrder);
    }

    @Transactional
    @Override
    public int updateBsApprovalOrderBatch(List<BsApprovalOrder> bsApprovalOrderList) {
        return StreamUtil.of(bsApprovalOrderList)
                .mapToInt(this::updateBsApprovalOrder)
                .sum();
    }

    /**
     * 批量删除审批单
     *
     * @param ids 需要删除的审批单主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteBsApprovalOrderByIds(Long[] ids) {
        bsApprovalOrderMapper.deleteBsApprovalOrderProcessByApprovalOrderIds(ids);
        return bsApprovalOrderMapper.deleteBsApprovalOrderByIds(ids);
    }

    /**
     * 删除审批单信息
     *
     * @param id 审批单主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteBsApprovalOrderById(Long id) {
        bsApprovalOrderMapper.deleteBsApprovalOrderProcessByApprovalOrderId(id);
        return bsApprovalOrderMapper.deleteBsApprovalOrderById(id);
    }

    /**
     * 新增审批单流程信息
     *
     * @param bsApprovalOrder 审批单对象
     */
    public void insertBsApprovalOrderProcess(BsApprovalOrder bsApprovalOrder) {
        List<BsApprovalOrderProcess> bsApprovalOrderProcessList = bsApprovalOrder.getBsApprovalOrderProcessList();
        Long id = bsApprovalOrder.getId();
        if (StringUtils.isNotNull(bsApprovalOrderProcessList)) {
            List<BsApprovalOrderProcess> list = new ArrayList<BsApprovalOrderProcess>();
            for (BsApprovalOrderProcess bsApprovalOrderProcess : bsApprovalOrderProcessList) {
                bsApprovalOrderProcess.setApprovalOrderId(id);
                bsApprovalOrderProcess.setCreateBy(bsApprovalOrder.getCreateBy());
                bsApprovalOrderProcess.setCreateTime(bsApprovalOrder.getCreateTime());
                bsApprovalOrderProcess.setUpdateBy(bsApprovalOrder.getUpdateBy());
                bsApprovalOrderProcess.setUpdateTime(bsApprovalOrder.getUpdateTime());
                list.add(bsApprovalOrderProcess);
            }
            if (!list.isEmpty()) {
                bsApprovalOrderMapper.batchBsApprovalOrderProcess(list);
            }
        }
    }
}
