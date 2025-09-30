package com.ruoyi.constants;

/**
 * 通用审批状态常量
 * 使用英文值以便与前端字典保持一致
 */
public interface CommonApprovalStatus {
    /** 待审批 */
    String PENDING = "pending";

    /** 审批中 */
    String PROCESSING = "processing";

    /** 审批通过 */
    String APPROVAL_PASS = "approved";

    /** 审批拒绝 */
    String APPROVAL_REJECT = "rejected";

    /** 已撤销 */
    String CANCELLED = "cancelled";
}
