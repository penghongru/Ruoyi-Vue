package com.ruoyi.generator.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 代码生成业务子对象 gen_table_child
 * 
 * @author hongru.super@gmail.com
 * @date 2025-03-22
 */
public class GenTableChild extends BaseEntity {
    private static final long serialVersionUID = 1L;

    private Long id;

    private Long tableId;

    private String subTableName;

    private String subTableFkName;

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }
    public void setTableId(Long tableId) {
        this.tableId = tableId;
    }

    public Long getTableId() {
        return tableId;
    }
    public void setSubTableName(String subTableName) {
        this.subTableName = subTableName;
    }

    public String getSubTableName() {
        return subTableName;
    }
    public void setSubTableFkName(String subTableFkName) {
        this.subTableFkName = subTableFkName;
    }

    public String getSubTableFkName() {
        return subTableFkName;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("tableId", getTableId())
            .append("subTableName", getSubTableName())
            .append("subTableFkName", getSubTableFkName())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("remark", getRemark())
            .toString();
    }
}
