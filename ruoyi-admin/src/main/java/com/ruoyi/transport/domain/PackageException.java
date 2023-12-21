package com.ruoyi.transport.domain;

import com.ruoyi.basic.service.impl.AppendixSource;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 集装箱异常对象 jiayuhua_package_exception
 *
 * @author hongru
 * @date 2023-12-21
 */
public class PackageException extends BaseEntity implements AppendixSource {
    private static final long serialVersionUID = 1L;

    /** 主键id */
    private Long id;

    /** 集装箱id */
    @Excel(name = "集装箱id")
    private Long packageId;

    /** 异常类型 */
    @Excel(name = "异常类型")
    private String exceptionType;

    /** 异常标题 */
    @Excel(name = "异常标题")
    private String title;

    /** 异常说明 */
    @Excel(name = "异常说明")
    private String des;

    /** 状态 */
    @Excel(name = "状态")
    private String status;

    /** 处理结果 */
    @Excel(name = "处理结果")
    private String result;

    /** 异常处理费用 */
    @Excel(name = "异常处理费用")
    private String dealFee;

    public void setId(Long id){
        this.id = id;
    }

    public Long getId(){
        return id;
    }
    public void setPackageId(Long packageId){
        this.packageId = packageId;
    }

    public Long getPackageId(){
        return packageId;
    }
    public void setExceptionType(String exceptionType){
        this.exceptionType = exceptionType;
    }

    public String getExceptionType(){
        return exceptionType;
    }
    public void setTitle(String title){
        this.title = title;
    }

    public String getTitle(){
        return title;
    }
    public void setDes(String des){
        this.des = des;
    }

    public String getDes(){
        return des;
    }
    public void setStatus(String status){
        this.status = status;
    }

    public String getStatus(){
        return status;
    }
    public void setResult(String result){
        this.result = result;
    }

    public String getResult(){
        return result;
    }
    public void setDealFee(String dealFee){
        this.dealFee = dealFee;
    }

    public String getDealFee(){
        return dealFee;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("packageId", getPackageId())
                .append("exceptionType", getExceptionType())
                .append("title", getTitle())
                .append("des", getDes())
                .append("status", getStatus())
                .append("result", getResult())
                .append("dealFee", getDealFee())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .toString();
    }
}
