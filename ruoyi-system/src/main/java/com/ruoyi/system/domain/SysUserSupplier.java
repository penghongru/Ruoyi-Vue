package com.ruoyi.system.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 用户和供应商关联 sys_user_supplier
 *
 * @author ruoyi
 */
public class SysUserSupplier {
    /**
     * 用户ID
     */
    private Long userId;

    /**
     * 供应商ID
     */
    private Long supplierId;

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Long getSupplierId() {
        return supplierId;
    }

    public void setSupplierId(Long supplierId) {
        this.supplierId = supplierId;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("userId", getUserId())
                .append("supplierId", getSupplierId())
                .toString();
    }
}
