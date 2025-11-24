package com.ruoyi.business.device.controller;

import com.ruoyi.business.device.domain.BsDevice;
import com.ruoyi.business.device.domain.BsDeviceOperationLog;
import com.ruoyi.business.device.domain.BsProduct;
import com.ruoyi.business.device.domain.wrapper.DeviceMonitor;
import com.ruoyi.business.device.domain.wrapper.ProductWrapper;
import com.ruoyi.business.device.service.IBsDeviceOperationLogService;
import com.ruoyi.business.device.service.IBsDeviceService;
import com.ruoyi.business.device.service.IBsProductService;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.constants.CommandConstant;
import com.ruoyi.constants.SpecialUser;
import com.ruoyi.iot.gateway.GatewayCacheManager;
import com.ruoyi.iot.handler.BaseHandler;
import com.ruoyi.utils.BelongUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 设备管理Controller
 *
 * @author hongru
 * @date 2025-06-21
 */
@Api(tags = "设备管理")
@RestController
@RequestMapping("/business/device")
public class BsDeviceController extends BaseController {
    @Resource
    private IBsDeviceService bsDeviceService;
    @Resource
    private IBsProductService productService;
    @Resource
    private BelongUtil belongUtil;
    @Resource
    private GatewayCacheManager gatewayCacheManager;
    @Resource
    private IBsDeviceOperationLogService deviceOperationLogService;

    @ApiOperation("获取设备对应的产品告警列表")
    @GetMapping("/fault/list/{deviceId}")
    public AjaxResult getFaultList(@PathVariable("deviceId") Long deviceId) {
        return AjaxResult.success(bsDeviceService.getFaultList(deviceId));
    }

    @ApiOperation("打开网关实时读取数据, 持续60秒,重复设置刷新读取时间, 结束后需要重新打开实时读取")
    @GetMapping("/realtime/read/{gatewayCode}")
    public AjaxResult setDeviceRealTimeRead(@PathVariable("gatewayCode") String gatewayCode) {
        gatewayCacheManager.setDeviceRealTimeRead(gatewayCode);
        return AjaxResult.success();
    }

    @ApiOperation("关闭网关实时读取数据")
    @GetMapping("/realtime/close/{gatewayCode}")
    public AjaxResult closeDeviceRealTimeRead(@PathVariable("gatewayCode") String gatewayCode) {
        boolean success = gatewayCacheManager.closeDeviceRealTimeRead(gatewayCode);
        if (success) {
            return AjaxResult.success("实时读取模式已关闭");
        } else {
            return AjaxResult.success("该网关未开启实时读取模式");
        }
    }

    @ApiOperation("获取实时读取状态")
    @GetMapping("/realtime/status")
    public AjaxResult getRealTimeStatus() {
        Map<String, Object> result = new HashMap<>();
        result.put("count", gatewayCacheManager.getRealTimeReadGatewayCount());
        result.put("gateways", gatewayCacheManager.getRealTimeReadGateways());
        return AjaxResult.success(result);
    }

    @ApiOperation("设置设备关联关系")
    @PostMapping("/relation/set")
    public AjaxResult setDeviceRelation(@RequestBody BsDevice device) {
        // 验证关联设备是否存在
        if (device.getRelatedDryerId() != null) {
            BsDevice relatedDevice = bsDeviceService.selectBsDeviceById(device.getRelatedDryerId());
            if (relatedDevice == null) {
                return AjaxResult.error("关联的干燥机设备不存在");
            }
            device.setRelatedDryerCode(relatedDevice.getCode());
        }

        if (device.getRelatedMeterId() != null) {
            BsDevice relatedDevice = bsDeviceService.selectBsDeviceById(device.getRelatedMeterId());
            if (relatedDevice == null) {
                return AjaxResult.error("关联的电表设备不存在");
            }
            device.setRelatedMeterCode(relatedDevice.getCode());
        }

        // is_device_related 字段和默认系数将由 Service 层自动处理
        return toAjax(bsDeviceService.updateBsDevice(device));
    }

    @ApiOperation("获取可关联的设备列表")
    @GetMapping("/relation/available/{deviceType}")
    public AjaxResult getAvailableRelatedDevices(@PathVariable("deviceType") String deviceType) {
        BsDevice query = new BsDevice();
        // 这里可以根据设备类型进行筛选，比如通过产品标识或其他字段
        // query.setProductFlag(deviceType);

        List<BsDevice> deviceList = bsDeviceService.selectBsDeviceList(query);
        return AjaxResult.success(deviceList);
    }

    @ApiOperation("设置参数值")
    @PostMapping("/property/set/{deviceId}/{propertyId}/{value}")
    public AjaxResult setPropertyValue(@PathVariable("deviceId") Long deviceId, @PathVariable("propertyId") Long propertyId, @PathVariable("value") String value) {
        return AjaxResult.success(bsDeviceService.sendPropertySetCommand(deviceId, propertyId, value));
    }

    @ApiOperation("获取配件列表")
    @GetMapping("/parts/{deviceId}")
    public AjaxResult getDeviceParts(@PathVariable("deviceId") Long deviceId) {
        return AjaxResult.success(bsDeviceService.getDeviceParts(deviceId));
    }

    @ApiOperation("485开")
    @GetMapping("/485/close/{deviceId}")
    public AjaxResult set485Close(@PathVariable("deviceId") Long deviceId) {
        return AjaxResult.success(bsDeviceService.sendDeviceCommand(deviceId, CommandConstant.SET_485_OFF));
    }

    @ApiOperation("485开")
    @GetMapping("/485/open/{deviceId}")
    public AjaxResult set485Open(@PathVariable("deviceId") Long deviceId) {
        return AjaxResult.success(bsDeviceService.sendDeviceCommand(deviceId, CommandConstant.SET_485_ON));
    }

    @ApiOperation("读取485开关")
    @GetMapping("/485/status/{deviceId}")
    public AjaxResult read485Status(@PathVariable("deviceId") Long deviceId) {
        String result = bsDeviceService.sendDeviceCommand(deviceId, CommandConstant.READ_485_STATUS);

        // 检查返回结果是否有效
        if (result == null || result.isEmpty()) {
            return AjaxResult.error("设备通信失败,无法读取485状态");
        }

        // 检查返回结果长度是否足够
        if (result.length() < 8) {
            return AjaxResult.error("设备返回数据格式错误,长度不足");
        }

        // 解析485状态
        String statusCode = result.substring(6, 8);
        if ("00".equals(statusCode)) {
            return AjaxResult.success("关闭");
        } else if ("01".equals(statusCode)) {
            return AjaxResult.success("打开");
        } else {
            return AjaxResult.error("读取失败,未知状态码: " + statusCode);
        }
    }

    @ApiOperation("设备停止")
    @PreAuthorize("@ss.hasPermi('business:device:edit')")
    @Log(title = "设备管理", businessType = BusinessType.UPDATE)
    @GetMapping("/run/stop/{deviceId}")
    public AjaxResult runStop(@PathVariable("deviceId") Long deviceId) {
        AjaxResult result = AjaxResult.success(bsDeviceService.sendDeviceCommand(deviceId, CommandConstant.SET_DEVICE_STOP));

        // 记录设备停止操作日志
        String operationResult = result.isSuccess() ? "SUCCESS" : "FAILURE";
        String operationMessage = "设备停止操作" + (result.isSuccess() ? "成功" : "失败");
        deviceOperationLogService.recordDeviceOperation(deviceId, "STOP", operationResult, operationMessage);

        return result;
    }

    @ApiOperation("设备启动")
    @PreAuthorize("@ss.hasPermi('business:device:edit')")
    @Log(title = "设备管理", businessType = BusinessType.UPDATE)
    @GetMapping("/run/start/{deviceId}")
    public AjaxResult runStart(@PathVariable("deviceId") Long deviceId) {
        AjaxResult result = AjaxResult.success(bsDeviceService.sendDeviceCommand(deviceId, CommandConstant.SET_DEVICE_RUN));

        // 记录设备启动操作日志
        String operationResult = result.isSuccess() ? "SUCCESS" : "FAILURE";
        String operationMessage = "设备启动操作" + (result.isSuccess() ? "成功" : "失败");
        deviceOperationLogService.recordDeviceOperation(deviceId, "START", operationResult, operationMessage);

        return result;
    }

    @ApiOperation("读取设备启停状态")
    @GetMapping("/run/status/{deviceId}")
    public AjaxResult readRunStatus(@PathVariable("deviceId") Long deviceId) {
        String result = bsDeviceService.sendDeviceCommand(deviceId, CommandConstant.READ_DEVICE_RUN_STATUS);

        // 检查返回结果是否有效
        if (result == null || result.isEmpty()) {
            return AjaxResult.error("设备通信失败,无法读取状态");
        }

        // 检查返回结果长度是否足够
        if (result.length() < 8) {
            return AjaxResult.error("设备返回数据格式错误,长度不足");
        }

        // 解析设备状态
        String statusCode = result.substring(6, 8);
        if ("00".equals(statusCode)) {
            return AjaxResult.success("停止");
        } else if ("FF".equals(statusCode)) {
            return AjaxResult.success("运行");
        } else {
            return AjaxResult.error("读取失败,未知状态码: " + statusCode);
        }
    }

    @ApiOperation("取消设备授权")
    @PostMapping("/cancel/authorization/{userId}/{deviceId}")
    public AjaxResult cancelAuthorization(@PathVariable("userId") Long userId, @PathVariable("deviceId") Long deviceId) {
        return AjaxResult.success(bsDeviceService.cancelAuthorization(userId, deviceId));
    }

    @ApiOperation("设备授权")
    @PostMapping("/grant/authorization/{userId}/{deviceId}")
    public AjaxResult toGrantAuthorization(@PathVariable("userId") Long userId, @PathVariable("deviceId") Long deviceId) {
        return AjaxResult.success(bsDeviceService.toGrantAuthorization(userId, deviceId));
    }

    @ApiOperation("获取当前用户归属下的员工列表")
    @GetMapping("/employees")
    public AjaxResult getEmployeeList() {
        return AjaxResult.success(bsDeviceService.getEmployeeList());
    }

    @ApiOperation("获取指定部门下的员工列表（业务专用，无数据权限过滤）")
    @GetMapping("/employees/dept/{deptId}")
    public AjaxResult getEmployeeListByDept(@PathVariable("deptId") Long deptId) {
        return AjaxResult.success(bsDeviceService.getEmployeeListByDept(deptId));
    }

    @ApiOperation("获取指定客户下的员工列表（业务专用，无数据权限过滤）")
    @GetMapping("/employees/customer/{customerId}")
    public AjaxResult getEmployeeListByCustomer(@PathVariable("customerId") Long customerId) {
        return AjaxResult.success(bsDeviceService.getEmployeeListByCustomer(customerId));
    }

    @ApiOperation("获取设备的授权用户列表")
    @GetMapping("/authorization/users/{deviceId}")
    public AjaxResult getDeviceAuthorizedUsers(@PathVariable("deviceId") Long deviceId) {
        return AjaxResult.success(bsDeviceService.getDeviceAuthorizedUsers(deviceId));
    }

    @ApiOperation("批量设备授权")
    @PostMapping("/batch/grant/authorization")
    public AjaxResult batchGrantAuthorization(@RequestBody Map<String, Object> params) {
        Long userId = Long.valueOf(params.get("userId").toString());
        @SuppressWarnings("unchecked")
        List<Long> deviceIds = (List<Long>) params.get("deviceIds");
        return AjaxResult.success(bsDeviceService.batchGrantAuthorization(userId, deviceIds));
    }

    @ApiOperation("批量取消设备授权")
    @PostMapping("/batch/cancel/authorization")
    public AjaxResult batchCancelAuthorization(@RequestBody Map<String, Object> params) {
        Long userId = Long.valueOf(params.get("userId").toString());
        @SuppressWarnings("unchecked")
        List<Long> deviceIds = (List<Long>) params.get("deviceIds");
        return AjaxResult.success(bsDeviceService.batchCancelAuthorization(userId, deviceIds));
    }

    @ApiOperation("检查设备编码是否存在")
    @GetMapping("/code/check/{code}")
    public AjaxResult checkCodeExist(@PathVariable("code") String code) {
        return AjaxResult.success(bsDeviceService.checkCodeExist(code));
    }

    @ApiOperation("发送指令")
    @PostMapping("/sendCommand/{id}/{command}")
    public AjaxResult sendCommand(@PathVariable("id") String id, @PathVariable("command") String command) {
        return AjaxResult.success(bsDeviceService.sendCommand(id, command));
    }

    @ApiOperation("查询设备管理列表")
    @PreAuthorize("@ss.hasPermi('business:device:list')")
    @GetMapping("/list")
    public TableDataInfo list(BsDevice bsDevice) {
        if (SecurityUtils.getDeptId() != SpecialUser.ADMIN_ID) {
            BelongUtil.belongSet(bsDevice, belongUtil.getBelong());
        }
        startPage();
        List<BsDevice> list = bsDeviceService.selectBsDeviceList(bsDevice);
        return getDataTable(list);
    }

    @ApiOperation("查询设备监控列表")
    @PreAuthorize("@ss.hasPermi('business:device:list')")
    @GetMapping("/monitor/list")
    public TableDataInfo monitorList(DeviceMonitor deviceMonitor) {
        if (SecurityUtils.getDeptId() != SpecialUser.ADMIN_ID) {
            BelongUtil.belongSet(deviceMonitor, belongUtil.getBelong());
        }
        startPage();
        List<DeviceMonitor> list = bsDeviceService.selectMonitorDeviceListWithAuth(deviceMonitor);
        // 直接使用数据库中的网关状态，该状态由心跳检测定时任务维护
        // 不再根据TCP连接状态动态判断，确保与心跳检测逻辑保持一致
        return getDataTable(list);
    }

    @ApiOperation("查询设备产品列表")
    @GetMapping("/monitor/product/list/{flag}")
    public AjaxResult productList(
            @ApiParam(value = "产品标识", example = "空压机/干燥机/传感器", required = true)
            @PathVariable("flag") String flag) {
        BsProduct query = new BsProduct();
        query.setFlag(flag);
        return AjaxResult.success(productService.selectBsProductList(query));
    }

    @ApiOperation("导出设备管理列表")
    @PreAuthorize("@ss.hasPermi('business:device:export')")
    @Log(title = "设备管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BsDevice bsDevice) {
        List<BsDevice> list = bsDeviceService.selectBsDeviceList(bsDevice);
        ExcelUtil<BsDevice> util = new ExcelUtil<BsDevice>(BsDevice.class);
        util.exportExcel(response, list, "设备管理数据");
    }

    @ApiOperation("获取设备管理详细信息")
    @PreAuthorize("@ss.hasPermi('business:device:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(bsDeviceService.selectBsDeviceById(id));
    }

    @ApiOperation("根据设备ID获取对应的产品信息")
    @PreAuthorize("@ss.hasPermi('business:device:query')")
    @GetMapping(value = "/product/{deviceId}")
    public AjaxResult getProductByDeviceId(@PathVariable("deviceId") Long deviceId) {
        ProductWrapper product = bsDeviceService.getProductByDeviceId(deviceId);
        return success(product);
    }

    @ApiOperation("新增设备管理")
    @PreAuthorize("@ss.hasPermi('business:device:add')")
    @Log(title = "设备管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BsDevice bsDevice) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsDevice.setCreateBy(username);
        bsDevice.setCreateTime(nowDate);
        bsDevice.setUpdateBy(username);
        bsDevice.setUpdateTime(nowDate);
        return toAjax(bsDeviceService.insertBsDevice(bsDevice));
    }

    @ApiOperation("批量新增设备管理")
    @PreAuthorize("@ss.hasPermi('business:device:add')")
    @Log(title = "设备管理", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<BsDevice> bsDeviceList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(bsDeviceList).forEach(bsDevice -> {
            bsDevice.setCreateBy(username);
            bsDevice.setCreateTime(nowDate);
            bsDevice.setUpdateBy(username);
            bsDevice.setUpdateTime(nowDate);
        });
        return toAjax(bsDeviceService.insertBsDeviceBatch(bsDeviceList));
    }

    @ApiOperation("修改设备管理")
    @PreAuthorize("@ss.hasPermi('business:device:edit')")
    @Log(title = "设备管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BsDevice bsDevice) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsDevice.setUpdateBy(username);
        bsDevice.setUpdateTime(nowDate);
        return toAjax(bsDeviceService.updateBsDevice(bsDevice));
    }

    @ApiOperation("批量修改设备管理")
    @PreAuthorize("@ss.hasPermi('business:device:edit')")
    @Log(title = "设备管理", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<BsDevice> bsDeviceList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(bsDeviceList).forEach(bsDevice -> {
            bsDevice.setUpdateBy(username);
            bsDevice.setUpdateTime(nowDate);
        });
        return toAjax(bsDeviceService.updateBsDeviceBatch(bsDeviceList));
    }

    @ApiOperation("删除设备管理")
    @PreAuthorize("@ss.hasPermi('business:device:remove')")
    @Log(title = "设备管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(bsDeviceService.deleteBsDeviceByIds(ids));
    }

    @ApiOperation("查询设备启停操作日志")
    @PreAuthorize("@ss.hasPermi('business:device:list')")
    @GetMapping("/operation/logs")
    public TableDataInfo getDeviceOperationLogs(BsDeviceOperationLog operationLog) {
        // 应用数据权限过滤
        if (SecurityUtils.getDeptId() != SpecialUser.ADMIN_ID) {
            BelongUtil.belongSet(operationLog, belongUtil.getBelong());
        }

        // 分页查询
        startPage();
        List<BsDeviceOperationLog> list = deviceOperationLogService.selectBsDeviceOperationLogList(operationLog);

        return getDataTable(list);
    }

    @ApiOperation("查询指定设备的启停操作日志")
    @PreAuthorize("@ss.hasPermi('business:device:list')")
    @GetMapping("/operation/logs/{deviceId}")
    public TableDataInfo getDeviceOperationLogsByDeviceId(@PathVariable("deviceId") Long deviceId) {
        BsDeviceOperationLog query = new BsDeviceOperationLog();
        query.setDeviceId(deviceId);

        // 应用数据权限过滤
        if (SecurityUtils.getDeptId() != SpecialUser.ADMIN_ID) {
            BelongUtil.belongSet(query, belongUtil.getBelong());
        }

        // 分页查询
        startPage();
        List<BsDeviceOperationLog> list = deviceOperationLogService.selectBsDeviceOperationLogList(query);

        return getDataTable(list);
    }
}
