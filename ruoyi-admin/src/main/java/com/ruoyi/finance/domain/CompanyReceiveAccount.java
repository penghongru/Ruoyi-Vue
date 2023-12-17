package com.ruoyi.finance.domain;

import com.ruoyi.basic.service.impl.AppendixSource;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 我司收款账户对象 jiayuhua_company_receive_account
 * 
 * @author hongru
 * @date 2023-12-18
 */
public class CompanyReceiveAccount extends BaseEntity implements AppendixSource {
    private static final long serialVersionUID = 1L;

    /** 主键id */
    private Long id;

    /** 名称 */
    @Excel(name = "名称")
    private String name;

    /** 全称 */
    @Excel(name = "全称")
    private String totalName;

    /** 账户 */
    @Excel(name = "账户")
    private String account;

    /** 开户行 */
    @Excel(name = "开户行")
    private String openBank;

    public void setId(Long id){
        this.id = id;
    }

    public Long getId(){
        return id;
    }
    public void setName(String name){
        this.name = name;
    }

    public String getName(){
        return name;
    }
    public void setTotalName(String totalName){
        this.totalName = totalName;
    }

    public String getTotalName(){
        return totalName;
    }
    public void setAccount(String account){
        this.account = account;
    }

    public String getAccount(){
        return account;
    }
    public void setOpenBank(String openBank){
        this.openBank = openBank;
    }

    public String getOpenBank(){
        return openBank;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("name", getName())
            .append("totalName", getTotalName())
            .append("account", getAccount())
            .append("openBank", getOpenBank())
            .append("remark", getRemark())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
