package com.ruoyi.business.basic.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import com.ruoyi.common.utils.IDataBelong;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Pattern;

/**
 * 代理商对象 bs_agent
 *
 * @author hongru
 * @date 2025-05-25
 */
@ApiModel(value = "代理商")
public class BsAgent extends BaseEntity implements IDataBelong {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "编号")
    private Long id;

    @Excel(name = "代理商编码")
    @ApiModelProperty(value = "代理商编码")
    private String code;

    @Excel(name = "代理商名称")
    @ApiModelProperty(value = "代理商名称")
    @NotBlank(message = "代理商名称不能为空")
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

    @Excel(name = "客户数量")
    @ApiModelProperty(value = "客户数量")
    private Long customerCount;

    @Excel(name = "压缩空气数量")
    @ApiModelProperty(value = "压缩空气数量")
    private Long airCompressCount;

    @Excel(name = "干燥机数量")
    @ApiModelProperty(value = "干燥机数量")
    private Long dryCompressCount;

    @Excel(name = "其他件数量")
    @ApiModelProperty(value = "其他件数量")
    private Long extCount;

    @Excel(name = "销售人员编号")
    @ApiModelProperty(value = "销售人员编号")
    private Long salesId;

    @Excel(name = "销售人员名称")
    @ApiModelProperty(value = "销售人员名称")
    private String salesName;

    @Excel(name = "联系电话")
    @ApiModelProperty(value = "联系电话")
    @NotBlank(message = "联系电话不能为空")
    @Pattern(regexp = "^1[3-9]\\d{9}$", message = "请输入正确的手机号码")
    private String phone;

    @Excel(name = "联系地址")
    @ApiModelProperty(value = "联系地址")
    private String address;

    @Excel(name = "描述")
    @ApiModelProperty(value = "描述")
    private String description;

    @Excel(name = "省")
    @ApiModelProperty(value = "省")
    private String province;

    @Excel(name = "市")
    @ApiModelProperty(value = "市")
    private String city;

    @Excel(name = "区")
    @ApiModelProperty(value = "区")
    private String area;

    @Excel(name = "运行数据省市区")
    @ApiModelProperty(value = "运行数据省市区")
    private String areaType;

    @Excel(name = "压缩空气名称")
    @ApiModelProperty(value = "压缩空气名称")
    private String airCompressRatio;

    @Excel(name = "坐标")
    @ApiModelProperty(value = "坐标")
    private String coordinate;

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
    public void setCustomerCount(Long customerCount) {
        this.customerCount = customerCount;
    }

    public Long getCustomerCount() {
        return customerCount;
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
    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getPhone() {
        return phone;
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
    public void setProvince(String province) {
        this.province = province;
    }

    public String getProvince() {
        return province;
    }
    public void setCity(String city) {
        this.city = city;
    }

    public String getCity() {
        return city;
    }
    public void setArea(String area) {
        this.area = area;
    }

    public String getArea() {
        return area;
    }
    public void setAreaType(String areaType) {
        this.areaType = areaType;
    }

    public String getAreaType() {
        return areaType;
    }
    public void setAirCompressRatio(String airCompressRatio) {
        this.airCompressRatio = airCompressRatio;
    }

    public String getAirCompressRatio() {
        return airCompressRatio;
    }
    public void setCoordinate(String coordinate) {
        this.coordinate = coordinate;
    }

    public String getCoordinate() {
        return coordinate;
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
        // 代理商不需要客户ID，留空实现
    }

    @Override
    public Long getCustomerId() {
        // 代理商不需要客户ID，返回null
        return null;
    }

    @Override
    public void setCustomerName(String customerName) {
        // 代理商不需要客户名称，留空实现
    }

    @Override
    public String getCustomerName() {
        // 代理商不需要客户名称，返回null
        return null;
    }

    @Override
    public void setAgentId(Long agentId) {
        // 使用自身的id作为agentId
        this.id = agentId;
    }

    @Override
    public Long getAgentId() {
        // 返回自身的id作为agentId
        return this.id;
    }

    @Override
    public void setAgentName(String agentName) {
        // 使用自身的name作为agentName
        this.name = agentName;
    }

    @Override
    public String getAgentName() {
        // 返回自身的name作为agentName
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
                .append("customerCount", getCustomerCount())
                .append("airCompressCount", getAirCompressCount())
                .append("dryCompressCount", getDryCompressCount())
                .append("extCount", getExtCount())
                .append("salesId", getSalesId())
                .append("salesName", getSalesName())
                .append("phone", getPhone())
                .append("address", getAddress())
                .append("description", getDescription())
                .append("province", getProvince())
                .append("city", getCity())
                .append("area", getArea())
                .append("areaType", getAreaType())
                .append("airCompressRatio", getAirCompressRatio())
                .append("coordinate", getCoordinate())
                .append("delFlag", getDelFlag())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .toString();
    }
}
