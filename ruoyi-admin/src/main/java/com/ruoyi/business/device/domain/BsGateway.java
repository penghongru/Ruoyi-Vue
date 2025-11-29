package com.ruoyi.business.device.domain;

import java.util.Date;
import java.util.List;

import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.fastjson.serializer.SerializerFeature;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.utils.IDataBelong;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 网关管理对象 bs_gateway
 *
 * @author hongru
 * @date 2025-05-16
 */
@ApiModel(value = "网关管理")
public class BsGateway extends BaseEntity implements IDataBelong {
    private static final long serialVersionUID = 1L;

    @JSONField(serialzeFeatures = SerializerFeature.WriteNonStringValueAsString)
    @ApiModelProperty(value = "编号")
    private String id;

    @Excel(name = "网关编号")
    @ApiModelProperty(value = "网关编号")
    private String code;

    @Excel(name = "网关名称")
    @ApiModelProperty(value = "网关名称")
    private String name;

    @Excel(name = "客户编号")
    @ApiModelProperty(value = "客户编号")
    private Long customerId;

    @Excel(name = "客户名称")
    @ApiModelProperty(value = "客户名称")
    private String customerName;

    @Excel(name = "代理商编号")
    @ApiModelProperty(value = "代理商编号")
    private Long agentId;

    @Excel(name = "代理商名称")
    @ApiModelProperty(value = "代理商名称")
    private String agentName;

    @Excel(name = "项目编号")
    @ApiModelProperty(value = "项目编号")
    private Long projectId;

    @Excel(name = "项目名称")
    @ApiModelProperty(value = "项目名称")
    private String projectName;

    @Excel(name = "是否测试")
    @ApiModelProperty(value = "是否测试")
    private String isTest;

    @Excel(name = "读取间隔(s)")
    @ApiModelProperty(value = "读取间隔(s)")
    private Long readInterval;

    @Excel(name = "网关描述")
    @ApiModelProperty(value = "网关描述")
    private String description;

    @Excel(name = "网关图片")
    @ApiModelProperty(value = "网关图片")
    private String gatewayImg;

    @Excel(name = "背景图片")
    @ApiModelProperty(value = "Android设备背景图URL")
    private String backgroundImg;

    @Excel(name = "省")
    @ApiModelProperty(value = "省")
    private String province;

    @Excel(name = "市")
    @ApiModelProperty(value = "市")
    private String city;

    @Excel(name = "区")
    @ApiModelProperty(value = "区")
    private String area;

    @Excel(name = "省市区")
    @ApiModelProperty(value = "省市区")
    private String areaData;

    @Excel(name = "坐标")
    @ApiModelProperty(value = "坐标")
    private String coordinate;

    @Excel(name = "街道")
    @ApiModelProperty(value = "街道")
    private String street;

    @Excel(name = "社区")
    @ApiModelProperty(value = "社区")
    private String community;

    @Excel(name = "小区")
    @ApiModelProperty(value = "小区")
    private String endCommunity;

    @Excel(name = "详细地址")
    @ApiModelProperty(value = "详细地址")
    private String detailAddress;

    @Excel(name = "CCID")
    @ApiModelProperty(value = "CCID")
    private String ccid;

    @Excel(name = "信号强度")
    @ApiModelProperty(value = "信号强度")
    private String signStrength;

    @Excel(name = "网关状态")
    @ApiModelProperty(value = "网关状态")
    private String gatewayStatus;

    @Excel(name = "物联网卡号")
    @ApiModelProperty(value = "物联网卡号")
    private String cardNumber;

    @Excel(name = "物联网卡套餐")
    @ApiModelProperty(value = "物联网卡套餐")
    private String combo;

    @Excel(name = "已用流量")
    @ApiModelProperty(value = "已用流量")
    private String usedTraffic;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "物联网卡开卡时间", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "物联网卡开卡时间")
    private Date cardOpenDate;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "物联网卡到期时间", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "物联网卡到期时间")
    private Date cardExpireDate;

    @Excel(name = "物联网卡状态")
    @ApiModelProperty(value = "物联网卡状态")
    private String cardStatus;

    @ApiModelProperty(value = "删除标志（0代表存在 2代表删除）")
    private String delFlag;

    @ApiModelProperty("网关设备列表")
    private List<BsDevice> deviceList;

    private List<Long> onlineGatewayIds;

    private int deviceCount;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty(value = "签到时间")
    private Date signDate;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty(value = "心跳时间")
    private Date heartbeatDate;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty(value = "读取时间")
    private Date readDate;

    public void setId(String id) {
        this.id = id;
    }

    public String getId() {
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
    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public Long getCustomerId() {
        return customerId;
    }
    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getCustomerName() {
        return customerName;
    }
    public void setAgentId(Long agentId) {
        this.agentId = agentId;
    }

    public Long getAgentId() {
        return agentId;
    }
    public void setAgentName(String agentName) {
        this.agentName = agentName;
    }

    public String getAgentName() {
        return agentName;
    }
    public void setProjectId(Long projectId) {
        this.projectId = projectId;
    }

    public Long getProjectId() {
        return projectId;
    }
    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }

    public String getProjectName() {
        return projectName;
    }
    public void setIsTest(String isTest) {
        this.isTest = isTest;
    }

    public String getIsTest() {
        return isTest;
    }
    public void setReadInterval(Long readInterval) {
        this.readInterval = readInterval;
    }

    public Long getReadInterval() {
        return readInterval;
    }
    public void setDescription(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
    public void setGatewayImg(String gatewayImg) {
        this.gatewayImg = gatewayImg;
    }

    public String getGatewayImg() {
        return gatewayImg;
    }
    public void setBackgroundImg(String backgroundImg) {
        this.backgroundImg = backgroundImg;
    }

    public String getBackgroundImg() {
        return backgroundImg;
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
    public void setAreaData(String areaData) {
        this.areaData = areaData;
    }

    public String getAreaData() {
        return areaData;
    }
    public void setCoordinate(String coordinate) {
        this.coordinate = coordinate;
    }

    public String getCoordinate() {
        return coordinate;
    }
    public void setStreet(String street) {
        this.street = street;
    }

    public String getStreet() {
        return street;
    }
    public void setCommunity(String community) {
        this.community = community;
    }

    public String getCommunity() {
        return community;
    }
    public void setEndCommunity(String endCommunity) {
        this.endCommunity = endCommunity;
    }

    public String getEndCommunity() {
        return endCommunity;
    }
    public void setDetailAddress(String detailAddress) {
        this.detailAddress = detailAddress;
    }

    public String getDetailAddress() {
        return detailAddress;
    }
    public void setCcid(String ccid) {
        this.ccid = ccid;
    }

    public String getCcid() {
        return ccid;
    }
    public void setSignStrength(String signStrength) {
        this.signStrength = signStrength;
    }

    public String getSignStrength() {
        return signStrength;
    }
    public void setGatewayStatus(String gatewayStatus) {
        this.gatewayStatus = gatewayStatus;
    }

    public String getGatewayStatus() {
        return gatewayStatus;
    }
    public void setCardNumber(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    public String getCardNumber() {
        return cardNumber;
    }
    public void setCombo(String combo) {
        this.combo = combo;
    }

    public String getCombo() {
        return combo;
    }
    public void setUsedTraffic(String usedTraffic) {
        this.usedTraffic = usedTraffic;
    }

    public String getUsedTraffic() {
        return usedTraffic;
    }
    public void setCardOpenDate(Date cardOpenDate) {
        this.cardOpenDate = cardOpenDate;
    }

    public Date getCardOpenDate() {
        return cardOpenDate;
    }
    public void setCardExpireDate(Date cardExpireDate) {
        this.cardExpireDate = cardExpireDate;
    }

    public Date getCardExpireDate() {
        return cardExpireDate;
    }
    public void setCardStatus(String cardStatus) {
        this.cardStatus = cardStatus;
    }

    public String getCardStatus() {
        return cardStatus;
    }
    public void setDelFlag(String delFlag) {
        this.delFlag = delFlag;
    }

    public String getDelFlag() {
        return delFlag;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("code", getCode())
                .append("name", getName())
                .append("customerId", getCustomerId())
                .append("customerName", getCustomerName())
                .append("agentId", getAgentId())
                .append("agentName", getAgentName())
                .append("projectId", getProjectId())
                .append("projectName", getProjectName())
                .append("isTest", getIsTest())
                .append("readInterval", getReadInterval())
                .append("description", getDescription())
                .append("gatewayImg", getGatewayImg())
                .append("province", getProvince())
                .append("city", getCity())
                .append("area", getArea())
                .append("areaData", getAreaData())
                .append("coordinate", getCoordinate())
                .append("street", getStreet())
                .append("community", getCommunity())
                .append("endCommunity", getEndCommunity())
                .append("detailAddress", getDetailAddress())
                .append("ccid", getCcid())
                .append("signStrength", getSignStrength())
                .append("gatewayStatus", getGatewayStatus())
                .append("cardNumber", getCardNumber())
                .append("combo", getCombo())
                .append("usedTraffic", getUsedTraffic())
                .append("cardOpenDate", getCardOpenDate())
                .append("cardExpireDate", getCardExpireDate())
                .append("cardStatus", getCardStatus())
                .append("delFlag", getDelFlag())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .toString();
    }

    public List<BsDevice> getDeviceList() {
        return deviceList;
    }

    public void setDeviceList(List<BsDevice> deviceList) {
        this.deviceList = deviceList;
    }

    public int getDeviceCount() {
        return deviceCount;
    }

    public void setDeviceCount(int deviceCount) {
        this.deviceCount = deviceCount;
    }

    public Date getSignDate() {
        return signDate;
    }

    public void setSignDate(Date signDate) {
        this.signDate = signDate;
    }

    public Date getHeartbeatDate() {
        return heartbeatDate;
    }

    public void setHeartbeatDate(Date heartbeatDate) {
        this.heartbeatDate = heartbeatDate;
    }

    public Date getReadDate() {
        return readDate;
    }

    public void setReadDate(Date readDate) {
        this.readDate = readDate;
    }

    public List<Long> getOnlineGatewayIds() {
        return onlineGatewayIds;
    }

    public void setOnlineGatewayIds(List<Long> onlineGatewayIds) {
        this.onlineGatewayIds = onlineGatewayIds;
    }

    @Override
    public void setSalesUserId(Long salesUserId) {
        // 网关不需要销售人员过滤，空实现
    }

    @Override
    public Long getSalesUserId() {
        return null;
    }
}
