package com.ruoyi.basic.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 公司附件关联对象 jiayuhua_rel_company_appendix
 * 
 * @author hongru
 * @date 2023-12-06
 */
public class RelCompanyAppendix extends BaseEntity{
    private static final long serialVersionUID = 1L;

    public RelCompanyAppendix() {
    }

    public RelCompanyAppendix(Long companyId, Long appendixId) {
        this.companyId = companyId;
        this.appendixId = appendixId;
    }

    /** 公司ID */
    @Excel(name = "公司ID")
    private Long companyId;

    /** 附件ID */
    @Excel(name = "附件ID")
    private Long appendixId;

    public void setCompanyId(Long companyId){
        this.companyId = companyId;
    }

    public Long getCompanyId(){
        return companyId;
    }
    public void setAppendixId(Long appendixId){
        this.appendixId = appendixId;
    }

    public Long getAppendixId(){
        return appendixId;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("companyId", getCompanyId())
            .append("appendixId", getAppendixId())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
