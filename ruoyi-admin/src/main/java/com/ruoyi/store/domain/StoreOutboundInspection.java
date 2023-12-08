package com.ruoyi.store.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 出库质检对象 jiayuhua_store_outbound_inspection
 * 
 * @author hongru
 * @date 2023-12-08
 */
public class StoreOutboundInspection extends BaseEntity{
    private static final long serialVersionUID = 1L;

    /** 主键id */
    private Long id;

    /** 出库单id */
    @Excel(name = "出库单id")
    private Long storeOutboundId;

    /** 仓库id */
    @Excel(name = "仓库id")
    private Long storeUnitId;

    /** 检测日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "检测日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date inspectionDate;

    /** 呕吐毒素检测 */
    @Excel(name = "呕吐毒素检测")
    private String vomit;

    /** 赤霉毒素检测 */
    @Excel(name = "赤霉毒素检测")
    private String gibberella;

    /** 赤霉毒素负责人id */
    @Excel(name = "赤霉毒素负责人id")
    private Long gibberellaPrincipal;

    public void setId(Long id){
        this.id = id;
    }

    public Long getId(){
        return id;
    }
    public void setStoreOutboundId(Long storeOutboundId){
        this.storeOutboundId = storeOutboundId;
    }

    public Long getStoreOutboundId(){
        return storeOutboundId;
    }
    public void setStoreUnitId(Long storeUnitId){
        this.storeUnitId = storeUnitId;
    }

    public Long getStoreUnitId(){
        return storeUnitId;
    }
    public void setInspectionDate(Date inspectionDate){
        this.inspectionDate = inspectionDate;
    }

    public Date getInspectionDate(){
        return inspectionDate;
    }
    public void setVomit(String vomit){
        this.vomit = vomit;
    }

    public String getVomit(){
        return vomit;
    }
    public void setGibberella(String gibberella){
        this.gibberella = gibberella;
    }

    public String getGibberella(){
        return gibberella;
    }
    public void setGibberellaPrincipal(Long gibberellaPrincipal){
        this.gibberellaPrincipal = gibberellaPrincipal;
    }

    public Long getGibberellaPrincipal(){
        return gibberellaPrincipal;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("storeOutboundId", getStoreOutboundId())
            .append("storeUnitId", getStoreUnitId())
            .append("inspectionDate", getInspectionDate())
            .append("vomit", getVomit())
            .append("gibberella", getGibberella())
            .append("gibberellaPrincipal", getGibberellaPrincipal())
            .append("remark", getRemark())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
