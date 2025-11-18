package com.ruoyi.business.android.service.impl;

import com.ruoyi.business.android.domain.AndroidDeviceLog;
import com.ruoyi.business.android.domain.dto.*;
import com.ruoyi.business.android.mapper.AndroidDeviceLogMapper;
import com.ruoyi.business.android.service.IAndroidDeviceService;
import com.ruoyi.business.device.domain.BsDevice;
import com.ruoyi.business.device.domain.BsGateway;
import com.ruoyi.business.device.domain.BsHardware;
import com.ruoyi.business.device.domain.BsProductProperty;
import com.ruoyi.business.device.domain.BsHardwareProperty;
import com.ruoyi.business.device.mapper.BsDeviceMapper;
import com.ruoyi.business.device.mapper.BsGatewayMapper;
import com.ruoyi.business.device.mapper.BsHardwareMapper;
import com.ruoyi.business.device.service.IBsHardwareService;
import com.ruoyi.business.device.service.IBsProductPropertyService;
import com.ruoyi.business.iot.util.TDengineCollectorJdbcUtil;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.framework.config.ServerConfig;
import com.ruoyi.iot.parser.DataTypeConverter;
import com.ruoyi.iot.service.GatewayHeartbeatService;
import com.ruoyi.iot.util.GatewayStatus;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import javax.annotation.Resource;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Android设备接口Service实现
 *
 * @author hongru
 * @date 2025-01-07
 */
@Service
public class AndroidDeviceServiceImpl implements IAndroidDeviceService {

    private static final Logger log = LoggerFactory.getLogger(AndroidDeviceServiceImpl.class);

    @Resource
    private BsGatewayMapper gatewayMapper;

    @Resource
    private BsDeviceMapper deviceMapper;

    @Resource
    private BsHardwareMapper hardwareMapper;

    @Resource
    private IBsProductPropertyService productPropertyService;

    @Resource
    private IBsHardwareService hardwareService;

    @Resource
    private AndroidDeviceLogMapper deviceLogMapper;

    @Resource
    private TDengineCollectorJdbcUtil tdengineCollectorJdbcUtil;

    @Resource
    private DataTypeConverter dataTypeConverter;

    @Resource
    private GatewayHeartbeatService gatewayHeartbeatService;

    @Autowired
    private ServerConfig serverConfig;

    /**
     * 确保网关编码包含BT前缀
     * Android端可能发送纯IMEI（如801723777952837）或带BT前缀的编码（如BT801723777952837）
     *
     * @param code 原始编码
     * @return 带BT前缀的编码
     */
    private String ensureBTPrefix(String code) {
        if (code == null || code.trim().isEmpty()) {
            return code;
        }
        // 如果已经包含BT前缀，直接返回
        if (code.startsWith("BT")) {
            return code;
        }
        // 否则添加BT前缀
        return "BT" + code;
    }

    /**
     * 将相对路径转换为完整的URL
     * 例如: /profile/upload/2025/11/18/xxx.png -> http://47.107.230.14:8081/profile/upload/2025/11/18/xxx.png
     *
     * @param relativePath 相对路径
     * @return 完整URL，如果输入为空则返回空字符串
     */
    private String convertToFullUrl(String relativePath) {
        if (relativePath == null || relativePath.trim().isEmpty()) {
            return "";
        }

        // 如果已经是完整URL（以http://或https://开头），直接返回
        if (relativePath.startsWith("http://") || relativePath.startsWith("https://")) {
            return relativePath;
        }

        // 获取服务器域名（如 http://47.107.230.14:8081）
        String serverUrl = serverConfig.getUrl();

        // 拼接完整URL
        return serverUrl + relativePath;
    }

    /**
     * 设备签到
     */
    @Override
    public AndroidResponse<DeviceSignResponse> deviceSign(DeviceSignRequest request) {
        try {
            log.info("设备签到请求: deviceImei={}, deviceSignal={}, deviceLocation={}, deviceCcid={}",
                request.getDeviceImei(), request.getDeviceSignal(),
                request.getDeviceLocationPoint(), request.getDeviceCcid());

            // 确保IMEI包含BT前缀
            String imei = ensureBTPrefix(request.getDeviceImei());
            log.info("处理后的网关编号: {}", imei);

            // 查询网关
            BsGateway gateway = gatewayMapper.selectBsGatewayByCode(imei);
            log.info("查询网关结果: {}", gateway != null ? "找到网关ID=" + gateway.getId() : "未找到网关");

            // 如果网关不存在，创建新网关
            if (gateway == null) {
                gateway = new BsGateway();
                gateway.setCode(imei);
                gateway.setName("Android设备-" + imei);
                gateway.setSignDate(new Date());
                gateway.setSignStrength(request.getDeviceSignal());
                gateway.setCoordinate(request.getDeviceLocationPoint());
                gateway.setCcid(request.getDeviceCcid());
                gateway.setDelFlag("0");
                gatewayMapper.insertBsGateway(gateway);

                log.info("创建新Android设备网关: {}", imei);
            } else {
                // 更新签到信息
                gateway.setSignDate(new Date());
                gateway.setSignStrength(request.getDeviceSignal());
                gateway.setCoordinate(request.getDeviceLocationPoint());
                gateway.setCcid(request.getDeviceCcid());
                gatewayMapper.updateGatewaySignInfo(gateway);

                log.info("更新Android设备签到信息: {}", imei);
            }

            // 更新网关状态为"运行"（设备签到表示设备在线）
            gatewayMapper.updateGatewayStatus(imei, GatewayStatus.RUNNING);
            log.info("Android设备[{}]签到成功，网关状态已更新为运行", imei);

            // 构建响应
            DeviceSignResponse response = new DeviceSignResponse();
            // 将相对路径转换为完整URL
            String logoUrl = convertToFullUrl(gateway.getGatewayImg());
            String bgUrl = convertToFullUrl(gateway.getBackgroundImg());

            response.setDevicePhotoLogo(logoUrl);
            response.setDevicePhotoBg(bgUrl);

            log.info("设备签到响应: logoUrl={}, bgUrl={}", logoUrl, bgUrl);

            // 设置未使用的字段为默认值
            response.setDeviceReadInterval(0);
            response.setDeviceReadIntervalNormal(0);
            response.setDeviceReadIntervalRealtime(0);
            response.setDeviceReadIntervalRealtimeTime(0);
            response.setDeviceReadIntervalRealtimeTimeUnit("");
            response.setDeviceReadIntervalRealtimeTimeUnitName("");

            return AndroidResponse.success(response);
        } catch (Exception e) {
            log.error("设备签到失败: {}", request.getDeviceImei(), e);
            return AndroidResponse.error("签到失败: " + e.getMessage());
        }
    }

    /**
     * 设备心跳
     */
    @Override
    public AndroidResponse<DeviceSignResponse> deviceHeartBeat(DeviceSignRequest request) {
        try {
            // 确保IMEI包含BT前缀
            String imei = ensureBTPrefix(request.getDeviceImei());

            // 查询网关
            BsGateway gateway = gatewayMapper.selectBsGatewayByCode(imei);

            if (gateway == null) {
                return AndroidResponse.error("设备不存在");
            }

            // 更新心跳信息（信号强度和坐标）
            gateway.setHeartbeatDate(new Date());
            gateway.setSignStrength(request.getDeviceSignal());
            gateway.setCoordinate(request.getDeviceLocationPoint());
            gatewayMapper.updateGatewayHeartbeatInfo(gateway);

            // 使用统一的心跳服务更新心跳时间和状态
            // 该服务会自动处理离线恢复逻辑
            gatewayHeartbeatService.updateHeartbeat(gateway, "android_heartbeat");

            log.debug("更新Android设备心跳信息: {}", imei);

            // 构建响应
            DeviceSignResponse response = new DeviceSignResponse();
            // 将相对路径转换为完整URL
            String logoUrl = convertToFullUrl(gateway.getGatewayImg());
            String bgUrl = convertToFullUrl(gateway.getBackgroundImg());

            response.setDevicePhotoLogo(logoUrl);
            response.setDevicePhotoBg(bgUrl);

            log.debug("设备心跳响应: logoUrl={}, bgUrl={}", logoUrl, bgUrl);

            // 设置未使用的字段为默认值
            response.setDeviceReadInterval(0);
            response.setDeviceReadIntervalNormal(0);
            response.setDeviceReadIntervalRealtime(0);
            response.setDeviceReadIntervalRealtimeTime(0);
            response.setDeviceReadIntervalRealtimeTimeUnit("");
            response.setDeviceReadIntervalRealtimeTimeUnitName("");

            return AndroidResponse.success(response);
        } catch (Exception e) {
            log.error("设备心跳失败: {}", request.getDeviceImei(), e);
            return AndroidResponse.error("心跳失败: " + e.getMessage());
        }
    }

    /**
     * 设备定位上传
     */
    @Override
    public AndroidResponse<Void> devicePostLocationJson(List<DeviceLocation> locations) {
        try {
            if (locations == null || locations.isEmpty()) {
                return AndroidResponse.error("定位数据为空");
            }

            // 获取最新的定位记录（最后一条）
            DeviceLocation latestLocation = locations.get(locations.size() - 1);

            // 确保IMEI包含BT前缀
            String imei = ensureBTPrefix(latestLocation.getDeviceImei());

            // 更新网关坐标
            gatewayMapper.updateGatewayCoordinate(
                imei,
                latestLocation.getLocationPoint()
            );
            
            log.info("更新设备定位: IMEI={}, 坐标={}",
                imei, latestLocation.getLocationPoint());
            
            return AndroidResponse.success(null);
        } catch (Exception e) {
            log.error("定位上传失败", e);
            return AndroidResponse.error("定位上传失败: " + e.getMessage());
        }
    }

    /**
     * 设备错误日志上传
     */
    @Override
    public AndroidResponse<Void> devicePostErr(String imei, String logContent) {
        try {
            AndroidDeviceLog deviceLog = new AndroidDeviceLog();
            deviceLog.setDeviceImei(imei);
            deviceLog.setLogType("Err");
            deviceLog.setLogContent(logContent);
            deviceLog.setLogTime(new Date());
            
            deviceLogMapper.insertAndroidDeviceLog(deviceLog);
            
            log.warn("Android设备错误日志: IMEI={}, 内容={}", imei, logContent);
            
            return AndroidResponse.success(null);
        } catch (Exception e) {
            log.error("错误日志上传失败: IMEI={}", imei, e);
            return AndroidResponse.error("日志上传失败: " + e.getMessage());
        }
    }

    /**
     * 设备信息日志上传
     */
    @Override
    public AndroidResponse<Void> devicePostInfo(String imei, String logContent) {
        try {
            AndroidDeviceLog deviceLog = new AndroidDeviceLog();
            deviceLog.setDeviceImei(imei);
            deviceLog.setLogType("Info");
            deviceLog.setLogContent(logContent);
            deviceLog.setLogTime(new Date());
            
            deviceLogMapper.insertAndroidDeviceLog(deviceLog);
            
            log.info("Android设备信息日志: IMEI={}, 内容={}", imei, logContent);
            
            return AndroidResponse.success(null);
        } catch (Exception e) {
            log.error("信息日志上传失败: IMEI={}", imei, e);
            return AndroidResponse.error("日志上传失败: " + e.getMessage());
        }
    }

    /**
     * 获取设备配置（最复杂的接口）
     */
    @Override
    public AndroidResponse<GetDeviceResponse> getDevice(String deviceNo) {
        try {
            // 1. 确保设备编号包含BT前缀
            String imei = ensureBTPrefix(deviceNo);
            
            // 2. 查询网关
            BsGateway gateway = gatewayMapper.selectBsGatewayByCode(imei);
            if (gateway == null) {
                return AndroidResponse.error("设备不存在");
            }
            
            // 3. 查询该网关下的所有设备
            BsDevice deviceQuery = new BsDevice();
            deviceQuery.setGatewayId(gateway.getId());
            List<BsDevice> devices = deviceMapper.selectBsDeviceList(deviceQuery);
            
            if (devices == null || devices.isEmpty()) {
                // 没有设备，返回空配置
                GetDeviceResponse response = new GetDeviceResponse();
                response.setDeviceTypes(new ArrayList<>());
                response.setDevices(new ArrayList<>());
                return AndroidResponse.success(response);
            }
            
            // 4. 获取所有涉及的硬件ID（去重）
            Set<Long> hardwareIds = devices.stream()
                .map(BsDevice::getHardwareId)
                .filter(Objects::nonNull)
                .collect(Collectors.toSet());
            
            // 5. 查询硬件类型及其属性配置
            List<GetDeviceResponse.DeviceType> deviceTypes = new ArrayList<>();
            for (Long hardwareId : hardwareIds) {
                BsHardware hardware = hardwareMapper.selectBsHardwareById(hardwareId);
                if (hardware == null) {
                    continue;
                }
                
                GetDeviceResponse.DeviceType deviceType = buildDeviceType(hardware);
                deviceTypes.add(deviceType);
            }
            
            // 6. 构建设备列表
            List<GetDeviceResponse.DeviceItem> deviceItems = devices.stream()
                .map(this::buildDeviceItem)
                .collect(Collectors.toList());
            
            // 7. 构建响应
            GetDeviceResponse response = new GetDeviceResponse();
            response.setDeviceTypes(deviceTypes);
            response.setDevices(deviceItems);
            
            return AndroidResponse.success(response);
        } catch (Exception e) {
            log.error("获取设备配置失败: deviceNo={}", deviceNo, e);
            return AndroidResponse.error("获取设备配置失败: " + e.getMessage());
        }
    }

    /**
     * 上传设备Hex数据到TDengine
     */
    @Override
    public AndroidResponse<Void> postDeviceHexs(String deviceNo, List<PostDeviceHexsRequest> hexDataList) {
        try {
            // ========== 详细日志：打印Android上报的所有数据 ==========
            log.info("========== Android设备上报数据开始 ==========");
            log.info("原始deviceNo参数: {}", deviceNo);
            log.info("上报设备数量: {}", hexDataList != null ? hexDataList.size() : 0);

            if (hexDataList != null && !hexDataList.isEmpty()) {
                for (int i = 0; i < hexDataList.size(); i++) {
                    PostDeviceHexsRequest hexRequest = hexDataList.get(i);
                    log.info("设备[{}] - DeviceNo: {}, DeviceNoCustom: {}",
                        i + 1, hexRequest.getDeviceNo(), hexRequest.getDeviceNoCustom());
                    log.info("设备[{}] - DeviceHex(发送): {}", i + 1, hexRequest.getDeviceHex());
                    log.info("设备[{}] - DeviceHexRx(接收): {}", i + 1, hexRequest.getDeviceHexRx());
                }
            }
            log.info("========== Android设备上报数据详情结束 ==========");

            // 1. 确保设备编号包含BT前缀
            String imei = ensureBTPrefix(deviceNo);
            log.info("处理后的网关编号(IMEI): {}", imei);

            // 2. 查询网关
            BsGateway gateway = gatewayMapper.selectBsGatewayByCode(imei);
            if (gateway == null) {
                log.error("网关不存在: {}", imei);
                return AndroidResponse.error("网关不存在");
            }
            log.info("查询到网关: ID={}, Name={}", gateway.getId(), gateway.getName());

            // 3. 更新网关读取时间
            Date now = new Date();
            gatewayMapper.updateGatewayReadDate(imei, now);

            // 4. 如果网关是离线状态，恢复为运行状态
            if (GatewayStatus.OFFLINE.equals(gateway.getGatewayStatus())) {
                gatewayMapper.updateGatewayStatus(imei, GatewayStatus.RUNNING);
                log.info("Android设备[{}]上传数据，网关从离线恢复为运行状态", imei);
            }

            // 5. 生成批次号
            String batchNo = DateUtils.parseDateToStr("yyyyMMddHHmmss", DateUtils.getNowDate());

            // 6. 遍历每个设备的hex数据
            log.info("开始遍历解析 {} 个设备的数据", hexDataList.size());
            int successCount = 0;
            int failCount = 0;

            for (int i = 0; i < hexDataList.size(); i++) {
                PostDeviceHexsRequest hexRequest = hexDataList.get(i);
                try {
                    log.info(">>> 处理第 {}/{} 个设备", i + 1, hexDataList.size());
                    parseAndSaveDeviceData(gateway, hexRequest, batchNo);
                    successCount++;
                    log.info("✅ 第 {}/{} 个设备处理成功", i + 1, hexDataList.size());
                } catch (Exception e) {
                    failCount++;
                    log.error("❌ 第 {}/{} 个设备处理失败: deviceNo={}, error={}",
                        i + 1, hexDataList.size(), hexRequest.getDeviceNo(), e.getMessage(), e);
                    // 继续处理下一个设备，不中断整个流程
                }
            }

            log.info("========== Android设备上报数据处理完成 ==========");
            log.info("总设备数: {}, 成功: {}, 失败: {}", hexDataList.size(), successCount, failCount);

            return AndroidResponse.success(null);
        } catch (Exception e) {
            log.error("上传设备Hex数据失败: deviceNo={}", deviceNo, e);
            return AndroidResponse.error("数据上传失败: " + e.getMessage());
        }
    }

    /**
     * 解析并保存单个设备的数据
     */
    private void parseAndSaveDeviceData(BsGateway gateway, PostDeviceHexsRequest hexRequest, String batchNo) {
        log.info("---------- 开始解析单个设备数据 ----------");
        log.info("网关信息: gatewayId={}, gatewayCode={}", gateway.getId(), gateway.getCode());
        log.info("设备编号: {}", hexRequest.getDeviceNo());
        log.info("批次号: {}", batchNo);

        // 1. 查询设备信息
        BsDevice deviceQuery = new BsDevice();
        deviceQuery.setGatewayId(gateway.getId());
        deviceQuery.setCode(hexRequest.getDeviceNo());
        List<BsDevice> devices = deviceMapper.selectBsDeviceList(deviceQuery);

        if (devices == null || devices.isEmpty()) {
            log.warn("❌ 设备不存在: gatewayId={}, deviceNo={}", gateway.getId(), hexRequest.getDeviceNo());
            return;
        }

        BsDevice device = devices.get(0);
        log.info("✅ 查询到设备: deviceId={}, deviceCode={}, deviceName={}, hardwareId={}",
            device.getId(), device.getCode(), device.getName(), device.getHardwareId());

        // 2. 查询硬件信息（包含硬件属性）
        BsHardware hardware = hardwareService.selectBsHardwareById(device.getHardwareId());
        if (hardware == null || hardware.getBsHardwarePropertyList() == null) {
            log.warn("❌ 硬件信息不存在或无属性配置: deviceNo={}, hardwareId={}",
                hexRequest.getDeviceNo(), device.getHardwareId());
            return;
        }

        log.info("✅ 查询到硬件: hardwareId={}, hardwareName={}, 属性数量={}",
            hardware.getId(), hardware.getName(),
            hardware.getBsHardwarePropertyList() != null ? hardware.getBsHardwarePropertyList().size() : 0);

        // 3. 移除逗号，获取纯hex字符串
        String hexRx = hexRequest.getDeviceHexRx().replace(",", "").replace(" ","");

        log.info("📊 开始解析设备数据: deviceNo={}, deviceCode={}, hexRx长度={}, hexRx={}",
            hexRequest.getDeviceNo(), device.getCode(), hexRx.length(), hexRx);

        // 4. 遍历硬件属性，解析数据
        List<BsHardwareProperty> properties = hardware.getBsHardwarePropertyList();
        for (BsHardwareProperty property : properties) {
            try {
                // 跳过无效属性
                if (property.getReadLocation() == null || property.getReadLength() == null
                    || property.getReadLength() <= 0) {
                    continue;
                }

                int start = property.getReadLocation().intValue();
                int length = property.getReadLength().intValue();
                int end = start + length;

                // 检查数据长度是否足够
                if (start < 0 || start >= hexRx.length() || end < 0 || end > hexRx.length()) {
                    log.warn("数据长度不足: deviceCode={}, propertyCode={}, start={}, end={}, hexLength={}",
                        device.getCode(), property.getCode(), start, end, hexRx.length());
                    continue;
                }

                // 提取hex数据
                String hexValue = hexRx.substring(start, end);

                // 类型转换
                String convertedValue = dataTypeConverter.convertData(
                    property.getType() != null ? property.getType() : "开关值",
                    property.getExpandFactor() != null ? property.getExpandFactor() : 1.0,
                    property.getOffsetValue() != null ? property.getOffsetValue() : 0.0,
                    property.getSerialNumber() != null ? property.getSerialNumber().intValue() : 0,
                    hexValue
                );

                // 存储到TDengine (传递完整的TAGS信息)
                boolean success = tdengineCollectorJdbcUtil.insertDeviceData(
                    // Gateway信息
                    Long.parseLong(gateway.getId()),
                    gateway.getCode(),
                    gateway.getName(),
                    // Device信息
                    device.getId(),
                    device.getCode(),
                    device.getName(),
                    // Hardware信息
                    hardware.getId(),
                    hardware.getCode(),
                    hardware.getName(),
                    // Property信息
                    property.getId(),
                    property.getCode(),
                    property.getName(),
                    property.getUnit(),
                    // 数据值
                    convertedValue,
                    hexValue,
                    batchNo
                );

                if (success) {
                    log.info("✅ 数据存储成功: deviceCode={}, propertyCode={}, propertyName={}, value={}, originHex={}",
                        device.getCode(), property.getCode(), property.getName(), convertedValue, hexValue);
                } else {
                    log.warn("❌ 数据存储失败: deviceCode={}, propertyCode={}, propertyName={}",
                        device.getCode(), property.getCode(), property.getName());
                }

            } catch (Exception e) {
                log.error("❌ 解析属性数据失败: deviceCode={}, propertyCode={}, propertyName={}, error={}",
                    device.getCode(), property.getCode(), property.getName(), e.getMessage(), e);
            }
        }

        log.info("---------- 设备数据解析完成 ----------");
    }

    /**
     * 构建DeviceType对象（硬件类型及其属性配置）
     */
    private GetDeviceResponse.DeviceType buildDeviceType(BsHardware hardware) {
        GetDeviceResponse.DeviceType deviceType = new GetDeviceResponse.DeviceType();

        // 设置基本信息
        deviceType.setId(hardware.getId());
        deviceType.setProductId(hardware.getProductId());
        deviceType.setProductName(hardware.getProductName());
        deviceType.setDeviceTypeName(hardware.getName());
        deviceType.setDeviceTypeNo(hardware.getCode());

        // ✅ 转换read_command: 从JSON数组格式转换为逗号分隔的字符串格式
        // 数据库格式: ["010300000056"] 或 ["010300000056","010300000010"]
        // App期望格式: "010300000056" 或 "010300000056,010300000010"
        String readCommand = convertReadCommandForApp(hardware.getReadCommand());
        deviceType.setDeviceTypeHexRead(readCommand);
        deviceType.setDeviceTypeHexModbus("");  // BsHardware中没有modbusCommand字段,暂时设置为空字符串

        // 查询该硬件的所有属性配置（硬件属性）
        List<DeviceTypeField> detailFields = new ArrayList<>();

        if (hardware.getBsHardwarePropertyList() != null && !hardware.getBsHardwarePropertyList().isEmpty()) {
            // 获取所有属性的code列表
            List<String> propertyCodes = hardware.getBsHardwarePropertyList().stream()
                .map(hp -> hp.getCode())
                .filter(Objects::nonNull)
                .collect(Collectors.toList());

            // 批量查询产品属性
            Map<String, BsProductProperty> productPropertyMap = new HashMap<>();
            if (!propertyCodes.isEmpty() && hardware.getProductId() != null) {
                productPropertyMap = productPropertyService.batchSelectByProductIdAndCodes(
                    hardware.getProductId(), propertyCodes);
            }

            // 合并硬件属性和产品属性
            for (var hardwareProperty : hardware.getBsHardwarePropertyList()) {
                BsProductProperty productProperty = productPropertyMap.get(hardwareProperty.getCode());
                DeviceTypeField field = buildDeviceTypeField(hardwareProperty, productProperty);
                detailFields.add(field);
            }
        }

        deviceType.setDetailFields(detailFields);
        return deviceType;
    }

    /**
     * 构建DeviceTypeField对象（合并硬件属性和产品属性）
     */
    private DeviceTypeField buildDeviceTypeField(
            com.ruoyi.business.device.domain.BsHardwareProperty hardwareProperty,
            BsProductProperty productProperty) {

        DeviceTypeField field = new DeviceTypeField();

        // 从硬件属性获取的字段
        field.setId(hardwareProperty.getId());
        field.setDeviceTypeId(hardwareProperty.getHardwareId());
        field.setDeviceTypeFieldCode(hardwareProperty.getCode());
        field.setDeviceTypeFieldStart(hardwareProperty.getReadLocation() != null ? hardwareProperty.getReadLocation().intValue() : 0);
        field.setDeviceTypeFieldLength(hardwareProperty.getReadLength() != null ? hardwareProperty.getReadLength().intValue() : 0);
        field.setDeviceTypeFieldRate(hardwareProperty.getExpandFactor() != null ? hardwareProperty.getExpandFactor() : 1.0);
        field.setDeviceTypeFieldRateAdd(hardwareProperty.getOffsetValue() != null ? hardwareProperty.getOffsetValue() : 0.0);
        field.setDeviceTypeFieldValueType(hardwareProperty.getType() != null ? hardwareProperty.getType() : "");
        field.setDeviceTypeFieldValueSeqno(hardwareProperty.getSerialNumber() != null ? hardwareProperty.getSerialNumber().intValue() : 0);
        field.setDeviceTypeAtSeqno(hardwareProperty.getSerialNumber() != null ? hardwareProperty.getSerialNumber().intValue() : 0);
        field.setDeviceTypeAtReadIndex(0);  // 暂时设置为0
        field.setDeviceTypeFieldDecimalDigits(0);  // 暂时设置为0

        // 从产品属性获取的字段（如果存在）
        if (productProperty != null) {
            field.setDeviceTypeFieldId(productProperty.getId());
            field.setDeviceTypeFieldName(productProperty.getName() != null ? productProperty.getName() : "");
            field.setDeviceTypeFieldUnit(productProperty.getUnit() != null ? productProperty.getUnit() : "");
            field.setDeviceTypeFieldType(productProperty.getType() != null ? productProperty.getType() : "");
            field.setDeviceTypeFieldValue(productProperty.getDefaultValue() != null ? productProperty.getDefaultValue() : "");
            field.setDeviceTypeFieldValueOption(productProperty.getValueOption() != null ? productProperty.getValueOption() : "");

            // 类型转换: Integer -> Boolean
            field.setDeviceTypeFieldFlag(productProperty.getFieldFlag() != null && productProperty.getFieldFlag() != 0);
            field.setDeviceTypeFieldValueFlag(false);  // 默认false

            field.setDeviceTypeFieldIsHave("1".equals(productProperty.getIsShow()));
            field.setDeviceTypeFieldIsSetting("1".equals(productProperty.getIsSetter()));
            field.setDeviceTypeFieldAlarmEnable(productProperty.getIsAlarm() != null ? productProperty.getIsAlarm() : "0");
            field.setDeviceTypeFieldAlarmType("");  // 暂时没有对应字段
            field.setDeviceTypeFieldAlarmValue(productProperty.getAlarm1() != null ? productProperty.getAlarm1() : "");
            field.setDeviceTypeFieldAlarmValueMax(productProperty.getMax() != null ? productProperty.getMax().toString() : "");
            field.setDeviceTypeFieldAlarmValueMin(productProperty.getMin() != null ? productProperty.getMin().toString() : "");

            // 类型转换: Double -> String
            field.setProductFieldWarnFlag("1".equals(productProperty.getIsAlarm()));
            field.setProductFieldWarnLevel1(productProperty.getAlarm1() != null ? productProperty.getAlarm1() : "");
            field.setProductFieldWarnLevel2(productProperty.getAlarm2() != null ? productProperty.getAlarm2() : "");
            field.setProductFieldWarnLevel3(productProperty.getAlarm3() != null ? productProperty.getAlarm3() : "");
        } else {
            // 产品属性不存在时，使用默认值
            field.setDeviceTypeFieldId(0L);
            field.setDeviceTypeFieldName(hardwareProperty.getCode());
            field.setDeviceTypeFieldUnit("");
            field.setDeviceTypeFieldType("");
            field.setDeviceTypeFieldValue("");
            field.setDeviceTypeFieldValueOption("");
            field.setDeviceTypeFieldFlag(false);
            field.setDeviceTypeFieldValueFlag(false);
            field.setDeviceTypeFieldIsHave(false);
            field.setDeviceTypeFieldIsSetting(false);
            field.setDeviceTypeFieldAlarmEnable("0");
            field.setDeviceTypeFieldAlarmType("");
            field.setDeviceTypeFieldAlarmValue("");
            field.setDeviceTypeFieldAlarmValueMax("");
            field.setDeviceTypeFieldAlarmValueMin("");
            field.setProductFieldWarnFlag(false);
            field.setProductFieldWarnLevel1("");
            field.setProductFieldWarnLevel2("");
            field.setProductFieldWarnLevel3("");
        }

        // 设置其他字段的默认值
        field.setDeviceTypeFieldReadType("");
        field.setDeviceTypeFieldReadTypeValue("");
        field.setDeviceTypeFieldReadTypeName("");
        field.setDeviceTypeFieldDataType("");
        field.setDeviceTypeFieldDataTypeName("");
        field.setDeviceTypeFieldControlEnable("");
        field.setDeviceTypeFieldControlType("");
        field.setDeviceTypeFieldControlValue("");

        return field;
    }

    /**
     * 构建DeviceItem对象（设备信息）
     */
    private GetDeviceResponse.DeviceItem buildDeviceItem(BsDevice device) {
        GetDeviceResponse.DeviceItem item = new GetDeviceResponse.DeviceItem();

        item.setDeviceId(device.getId() != null ? device.getId().toString() : "");
        item.setDeviceNo(device.getCode() != null ? device.getCode() : "");
        item.setDeviceName(device.getName() != null ? device.getName() : "");
        item.setDeviceGatwayNoSub(device.getSubGatewayCode() != null ? device.getSubGatewayCode() : "");
        item.setDeviceNo485(device.getCmdCode() != null ? device.getCmdCode() : "");

        // 查询硬件信息
        if (device.getHardwareId() != null) {
            BsHardware hardware = hardwareMapper.selectBsHardwareById(device.getHardwareId());
            if (hardware != null) {
                item.setDeviceTypeNo(hardware.getCode() != null ? hardware.getCode() : "");
                item.setDeviceTypeName(hardware.getName() != null ? hardware.getName() : "");
            } else {
                item.setDeviceTypeNo("");
                item.setDeviceTypeName("");
            }
        } else {
            item.setDeviceTypeNo("");
            item.setDeviceTypeName("");
        }

        return item;
    }

    /**
     * 设备注册
     */
    @Override
    public AndroidResponse<DeviceRegResponse> deviceReg(DeviceRegRequest request) {
        try {
            log.info("设备注册请求: 原始deviceNumber={}, deviceType={}, version={}",
                request.getDeviceNumber(), request.getDeviceType(), request.getDeviceVersion());

            // 确保设备编号包含BT前缀
            String deviceNumber = ensureBTPrefix(request.getDeviceNumber());

            if (deviceNumber == null || deviceNumber.trim().isEmpty()) {
                return AndroidResponse.error("设备编号不能为空");
            }

            log.info("Android设备注册: 处理后deviceNumber={}, deviceType={}, version={}",
                    deviceNumber, request.getDeviceType(), request.getDeviceVersion());

            // 查询网关（使用IMEI作为网关编号）
            BsGateway gateway = gatewayMapper.selectBsGatewayByCode(deviceNumber);

            // 如果网关不存在，创建新网关
            if (gateway == null) {
                gateway = new BsGateway();
                gateway.setCode(deviceNumber);
                gateway.setName("Android设备-" + deviceNumber);
                gateway.setDelFlag("0");
                gateway.setCreateTime(new Date());
                gatewayMapper.insertBsGateway(gateway);

                log.info("创建新Android设备网关: deviceNumber={}, gatewayId={}", deviceNumber, gateway.getId());
            } else {
                // 更新设备信息
                gateway.setUpdateTime(new Date());
                gatewayMapper.updateBsGateway(gateway);

                log.info("更新Android设备信息: deviceNumber={}, gatewayId={}", deviceNumber, gateway.getId());
            }

            // 构建响应
            DeviceRegResponse response = new DeviceRegResponse();
            response.setDeviceId(Long.parseLong(gateway.getId()));

            return AndroidResponse.success("注册成功", response);

        } catch (Exception e) {
            log.error("设备注册失败: {}", request, e);
            return AndroidResponse.error("注册失败: " + e.getMessage());
        }
    }

    /**
     * 转换read_command格式: 从JSON数组转换为逗号分隔的字符串
     *
     * @param readCommand 数据库中的read_command字段,格式为JSON数组: ["010300000056"] 或 ["010300000056","010300000010"]
     * @return App期望的格式: "010300000056" 或 "010300000056,010300000010"
     */
    private String convertReadCommandForApp(String readCommand) {
        if (readCommand == null || readCommand.trim().isEmpty()) {
            return "";
        }

        try {
            // 去除首尾空格
            String trimmed = readCommand.trim();

            // 检查是否是JSON数组格式
            if (trimmed.startsWith("[") && trimmed.endsWith("]")) {
                // 解析JSON数组
                com.alibaba.fastjson2.JSONArray jsonArray = com.alibaba.fastjson2.JSON.parseArray(trimmed);

                // 过滤空字符串并用逗号连接
                List<String> commands = new ArrayList<>();
                for (int i = 0; i < jsonArray.size(); i++) {
                    String cmd = jsonArray.getString(i);
                    if (cmd != null && !cmd.trim().isEmpty()) {
                        // 验证是否是有效的hex字符串
                        if (cmd.matches("^[0-9A-Fa-f]+$")) {
                            commands.add(cmd);
                        } else {
                            log.warn("跳过非法的hex指令: {}", cmd);
                        }
                    }
                }

                String result = String.join(",", commands);
                log.debug("转换read_command: {} -> {}", readCommand, result);
                return result;
            } else {
                // 如果不是JSON数组格式,直接返回(可能已经是逗号分隔的格式)
                log.debug("read_command不是JSON数组格式,直接返回: {}", readCommand);
                return trimmed;
            }
        } catch (Exception e) {
            log.error("转换read_command失败: {}", readCommand, e);
            return "";
        }
    }
}
