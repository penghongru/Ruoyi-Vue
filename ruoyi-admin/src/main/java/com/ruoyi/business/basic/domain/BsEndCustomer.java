package com.ruoyi.business.basic.domain;

import com.ruoyi.common.utils.StringUtils;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import com.ruoyi.common.utils.IDataBelong;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Pattern;
import java.util.Optional;

/**
 * 终端客户对象 bs_end_customer
 *
 * @author hongru
 * @date 2025-06-16
 */
@ApiModel(value = "终端客户")
public class BsEndCustomer extends BaseEntity implements IDataBelong {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "编号")
    private Long id;

    @Excel(name = "终端客户编码")
    @ApiModelProperty(value = "终端客户编码")
    private String code;

    @Excel(name = "终端客户名称")
    @ApiModelProperty(value = "终端客户名称")
    @NotBlank(message = "终端客户名称不能为空")
    private String name;

    @Excel(name = "部门编号")
    @ApiModelProperty(value = "部门编号")
    private Long deptId;

    @Excel(name = "部门名称")
    @ApiModelProperty(value = "部门名称")
    private String deptName;

    @Excel(name = "用户编号")
    @ApiModelProperty(value = "用户编号")
    private Long userId;

    @Excel(name = "用户名称")
    @ApiModelProperty(value = "用户名称")
    private String userName;

    @Excel(name = "负责人编号")
    @ApiModelProperty(value = "负责人编号")
    private Long chargerId;

    @Excel(name = "负责人名称")
    @ApiModelProperty(value = "负责人名称")
    private String chargerName;

    @Excel(name = "联系电话")
    @ApiModelProperty(value = "联系电话")
    @NotBlank(message = "联系电话不能为空")
    @Pattern(regexp = "^1[3-9]\\d{9}$", message = "请输入正确的手机号码")
    private String phone;

    @Excel(name = "空压机数量")
    @ApiModelProperty(value = "空压机数量")
    private Long airCompressCount;

    @Excel(name = "干燥机数量")
    @ApiModelProperty(value = "干燥机数量")
    private Long dryCompressCount;

    @Excel(name = "其他件数量")
    @ApiModelProperty(value = "其他件数量")
    private Long extCount;

    @Excel(name = "代理商编号")
    @ApiModelProperty(value = "代理商编号")
    private Long agentId;

    @Excel(name = "代理商名称")
    @ApiModelProperty(value = "代理商名称")
    private String agentName;

    @Excel(name = "销售人员编号")
    @ApiModelProperty(value = "销售人员编号")
    private Long salesId;

    @Excel(name = "销售人员名称")
    @ApiModelProperty(value = "销售人员名称")
    private String salesName;

    @Excel(name = "行业")
    @ApiModelProperty(value = "行业")
    private String industry;

    @Excel(name = "联系地址")
    @ApiModelProperty(value = "联系地址")
    private String address;

    @Excel(name = "描述")
    @ApiModelProperty(value = "描述")
    private String description;

    @Excel(name = "级别")
    @ApiModelProperty(value = "级别")
    private String level;

    @Excel(name = "客户标识")
    @ApiModelProperty(value = "客户标识")
    private String flag;

    @Excel(name = "组态图片")
    @ApiModelProperty(value = "组态图片")
    private String materialImg;

    @Excel(name = "组态链接")
    @ApiModelProperty(value = "组态链接")
    private String materialLink;

    @Excel(name = "坐标")
    @ApiModelProperty(value = "坐标")
    private String coordinate;

    @Excel(name = "是否纳入BI采集: 0-否 1-是")
    @ApiModelProperty(value = "是否纳入BI采集: 0-否 1-是")
    private String isBi;

    @ApiModelProperty(value = "删除标志（0代表存在 2代表删除）")
    private String delFlag;

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }
    public void setCode(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
    }
    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
    public void setDeptId(Long deptId) {
        this.deptId = deptId;
    }

    public Long getDeptId() {
        return deptId;
    }
    public void setDeptName(String deptName) {
        this.deptName = deptName;
    }

    public String getDeptName() {
        return deptName;
    }
    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Long getUserId() {
        return userId;
    }
    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getUserName() {
        return userName;
    }
    public void setChargerId(Long chargerId) {
        this.chargerId = chargerId;
    }

    public Long getChargerId() {
        return chargerId;
    }
    public void setChargerName(String chargerName) {
        this.chargerName = chargerName;
    }

    public String getChargerName() {
        return chargerName;
    }
    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getPhone() {
        return phone;
    }
    public void setAirCompressCount(Long airCompressCount) {
        this.airCompressCount = airCompressCount;
    }

    public Long getAirCompressCount() {
        return airCompressCount;
    }
    public void setDryCompressCount(Long dryCompressCount) {
        this.dryCompressCount = dryCompressCount;
    }

    public Long getDryCompressCount() {
        return dryCompressCount;
    }
    public void setExtCount(Long extCount) {
        this.extCount = extCount;
    }

    public Long getExtCount() {
        return extCount;
    }
    @Override
    public void setAgentId(Long agentId) {
        this.agentId = agentId;
    }

    @Override
    public Long getAgentId() {
        return agentId;
    }

    @Override
    public void setAgentName(String agentName) {
        this.agentName = agentName;
    }

    @Override
    public String getAgentName() {
        return agentName;
    }
    public void setSalesId(Long salesId) {
        this.salesId = salesId;
    }

    public Long getSalesId() {
        return salesId;
    }
    public void setSalesName(String salesName) {
        this.salesName = salesName;
    }

    public String getSalesName() {
        return salesName;
    }
    public void setIndustry(String industry) {
        this.industry = industry;
    }

    public String getIndustry() {
        return industry;
    }
    public void setAddress(String address) {
        this.address = address;
    }

    public String getAddress() {
        return address;
    }
    public void setDescription(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
    public void setLevel(String level) {
        this.level = level;
    }

    public String getLevel() {
        return level;
    }
    public void setFlag(String flag) {
        this.flag = flag;
    }

    public String getFlag() {
        return flag;
    }
    public void setMaterialImg(String materialImg) {
        this.materialImg = materialImg;
    }

    public String getMaterialImg() {
        return materialImg;
    }
    public void setMaterialLink(String materialLink) {
        this.materialLink = materialLink;
    }

    public String getMaterialLink() {
        return materialLink;
    }
    public void setCoordinate(String coordinate) {
        this.coordinate = coordinate;
    }

    public String getCoordinate() {
        return coordinate;
    }
    public void setIsBi(String isBi) {
        this.isBi = isBi;
    }

    public String getIsBi() {
        return isBi;
    }
    public void setDelFlag(String delFlag) {
        this.delFlag = delFlag;
    }

    public String getDelFlag() {
        return delFlag;
    }

    // 实现IDataBelong接口方法
    @Override
    public void setCustomerId(Long customerId) {
        // 终端客户的 customerId 就是自身的 id，不需要额外设置
        // 避免覆盖前端提交的 id 值
        // this.id = customerId;
        if (id == null) {
            this.id = customerId;
        }
    }

    @Override
    public Long getCustomerId() {
        // 返回自身的id作为customerId
        return this.id;
    }

    @Override
    public void setCustomerName(String customerName) {
        // 终端客户的 customerName 就是自身的 name，不需要额外设置
        // 避免覆盖前端提交的 name 值
        // this.name = customerName;
        if (StringUtils.isEmpty(this.name)) {
            this.name = customerName;
        }
        
    }

    @Override
    public String getCustomerName() {
        // 返回自身的name作为customerName
        return this.name;
    }

    /** 销售人员用户ID（查询参数，不持久化到数据库） */
    private Long salesUserId;

    @Override
    public void setSalesUserId(Long salesUserId) {
        this.salesUserId = salesUserId;
    }

    @Override
    public Long getSalesUserId() {
        return salesUserId;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("code", getCode())
                .append("name", getName())
                .append("deptId", getDeptId())
                .append("deptName", getDeptName())
                .append("userId", getUserId())
                .append("userName", getUserName())
                .append("chargerId", getChargerId())
                .append("chargerName", getChargerName())
                .append("phone", getPhone())
                .append("airCompressCount", getAirCompressCount())
                .append("dryCompressCount", getDryCompressCount())
                .append("extCount", getExtCount())
                .append("agentId", getAgentId())
                .append("agentName", getAgentName())
                .append("salesId", getSalesId())
                .append("salesName", getSalesName())
                .append("industry", getIndustry())
                .append("address", getAddress())
                .append("description", getDescription())
                .append("level", getLevel())
                .append("flag", getFlag())
                .append("materialImg", getMaterialImg())
                .append("materialLink", getMaterialLink())
                .append("coordinate", getCoordinate())
                .append("isBi", getIsBi())
                .append("delFlag", getDelFlag())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .toString();
    }
}
