package com.ruoyi.business.after.service.impl;

import java.util.List;

import com.ruoyi.common.utils.uuid.Seq;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.business.after.mapper.BsPartRequestBillMapper;
import com.ruoyi.business.after.domain.BsPartRequestBill;
import com.ruoyi.business.after.service.IBsPartRequestBillService;
import com.ruoyi.business.after.service.IApprovalPermissionService;
import com.ruoyi.common.utils.StringUtils;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 配件申请Service业务层处理
 *
 * @author hongru
 * @date 2025-04-15
 */
@Service
public class BsPartRequestBillServiceImpl implements IBsPartRequestBillService {
    @Resource
    private BsPartRequestBillMapper bsPartRequestBillMapper;

    @Resource
    private IApprovalPermissionService approvalPermissionService;

    /**
     * 查询配件申请
     *
     * @param id 配件申请主键
     * @return 配件申请
     */
    @Override
    public BsPartRequestBill selectBsPartRequestBillById(Long id) {
        return bsPartRequestBillMapper.selectBsPartRequestBillById(id);
    }

    /**
     * 查询配件申请列表
     *
     * @param bsPartRequestBill 配件申请
     * @return 配件申请
     */
    @Override
    public List<BsPartRequestBill> selectBsPartRequestBillList(BsPartRequestBill bsPartRequestBill) {
        List<BsPartRequestBill> list = bsPartRequestBillMapper.selectBsPartRequestBillList(bsPartRequestBill);

        // 为每个配件申请单设置当前用户是否可审批
        if (list != null && !list.isEmpty()) {
            for (BsPartRequestBill partRequestBill : list) {
                boolean canApprove = false;

                // 只有在有审批阶段时才判断权限
                if (StringUtils.isNotEmpty(partRequestBill.getApprovalStage())) {
                    canApprove = approvalPermissionService.canApprovePartRequestBill(
                        partRequestBill.getId(), partRequestBill.getApprovalStage());
                }

                partRequestBill.setCanApprove(canApprove);
            }
        }

        return list;
    }

    /**
     * 新增配件申请
     *
     * @param bsPartRequestBill 配件申请
     * @return 结果
     */
    @Override
    public int insertBsPartRequestBill(BsPartRequestBill bsPartRequestBill) {
        bsPartRequestBill.setCode(Seq.getId());
        return bsPartRequestBillMapper.insertBsPartRequestBill(bsPartRequestBill);
    }

    @Transactional
    @Override
    public int insertBsPartRequestBillBatch(List<BsPartRequestBill> bsPartRequestBillList) {
        return StreamUtil.of(bsPartRequestBillList)
                .mapToInt(this::insertBsPartRequestBill)
                .sum();
    }

    /**
     * 修改配件申请
     *
     * @param bsPartRequestBill 配件申请
     * @return 结果
     */
    @Override
    public int updateBsPartRequestBill(BsPartRequestBill bsPartRequestBill) {
        return bsPartRequestBillMapper.updateBsPartRequestBill(bsPartRequestBill);
    }

    @Transactional
    @Override
    public int updateBsPartRequestBillBatch(List<BsPartRequestBill> bsPartRequestBillList) {
        return StreamUtil.of(bsPartRequestBillList)
                .mapToInt(this::updateBsPartRequestBill)
                .sum();
    }

    /**
     * 批量删除配件申请
     *
     * @param ids 需要删除的配件申请主键
     * @return 结果
     */
    @Override
    public int deleteBsPartRequestBillByIds(Long[] ids) {
        return bsPartRequestBillMapper.deleteBsPartRequestBillByIds(ids);
    }

    /**
     * 删除配件申请信息
     *
     * @param id 配件申请主键
     * @return 结果
     */
    @Override
    public int deleteBsPartRequestBillById(Long id) {
        return bsPartRequestBillMapper.deleteBsPartRequestBillById(id);
    }
}
