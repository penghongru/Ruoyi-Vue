package com.ruoyi.system.domain;

import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 测试对象 basic_test
 *
 * @author hongru
 * @date 2024-01-13
 */
public class BasicTest extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    private Long testId;

    /**
     * 文本类型
     */
    @Excel(name = "文本类型")
    private String valueChar;

    /**
     * 父文本类型
     */
    @Excel(name = "父文本类型")
    private String valueBlob;

    /**
     * 数值类型
     */
    @Excel(name = "数值类型")
    private Long valueInt;

    public Long getTestId() {
        return testId;
    }

    public void setTestId(Long testId) {
        this.testId = testId;
    }

    public String getValueChar() {
        return valueChar;
    }

    public void setValueChar(String valueChar) {
        this.valueChar = valueChar;
    }

    public String getValueBlob() {
        return valueBlob;
    }

    public void setValueBlob(String valueBlob) {
        this.valueBlob = valueBlob;
    }

    public Long getValueInt() {
        return valueInt;
    }

    public void setValueInt(Long valueInt) {
        this.valueInt = valueInt;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("testId", getTestId())
                .append("valueChar", getValueChar())
                .append("valueBlob", getValueBlob())
                .append("valueInt", getValueInt())
                .append("remark", getRemark())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .toString();
    }
}
