package com.ruoyi.business.device.controller;

import com.ruoyi.business.device.domain.BsDevice;
import com.ruoyi.business.device.domain.BsGateway;
import com.ruoyi.business.device.domain.wrapper.DeviceMonitor;
import com.ruoyi.business.device.service.IBsDeviceService;
import com.ruoyi.business.device.service.IBsGatewayService;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.constants.SpecialUser;
import com.ruoyi.iot.handler.BaseHandler;
import com.ruoyi.utils.BelongUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * 网关管理Controller
 *
 * @author hongru
 * @date 2025-02-18
 */
@Api(tags = "网关管理")
@RestController
@RequestMapping("/business/gateway")
public class BsGatewayController extends BaseController {
    @Resource
    private IBsGatewayService bsGatewayService;
    @Resource
    private IBsDeviceService bsDeviceService;
    @Resource
    private BelongUtil belongUtil;

    @ApiOperation("检查网关编码是否存在")
    @GetMapping("/code/check/{code}")
    public AjaxResult checkCodeExist(@PathVariable("code") String code) {
        return AjaxResult.success(bsGatewayService.checkCodeExist(code));
    }

    @ApiOperation("发送指令")
    @PostMapping("/sendCommand/{id}/{command}")
    public AjaxResult sendCommand(@PathVariable("id") String id, @PathVariable("command") String command) {
        return AjaxResult.success(bsGatewayService.sendCommand(id, command));
    }

    @ApiOperation("查询网关管理列表")
    @PreAuthorize("@ss.hasPermi('business:gateway:list')")
    @GetMapping("/list")
    public TableDataInfo list(BsGateway bsGateway) {
        if (SecurityUtils.getDeptId() != SpecialUser.ADMIN_ID) {
            BelongUtil.belongSet(bsGateway, belongUtil.getBelong());
        }
        ArrayList<Long> onlineGatewayIds = new ArrayList<>(BaseHandler.gatewayChannelMap.keySet());
        bsGateway.setOnlineGatewayIds(onlineGatewayIds);
        startPage();
        List<BsGateway> list = bsGatewayService.selectBsGatewayList(bsGateway);
        return getDataTableWrapper(list, bsGatewayService::fillListData);
    }

    @ApiOperation("导出网关管理列表")
    @PreAuthorize("@ss.hasPermi('business:gateway:export')")
    @Log(title = "网关管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BsGateway bsGateway) {
        List<BsGateway> list = bsGatewayService.selectBsGatewayList(bsGateway);
        ExcelUtil<BsGateway> util = new ExcelUtil<BsGateway>(BsGateway.class);
        util.exportExcel(response, list, "网关管理数据");
    }

    @ApiOperation("获取网关管理详细信息")
    @PreAuthorize("@ss.hasPermi('business:gateway:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") String id) {
        return success(bsGatewayService.selectBsGatewayById(id));
    }

    @ApiOperation("新增网关管理")
    @PreAuthorize("@ss.hasPermi('business:gateway:add')")
    @Log(title = "网关管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BsGateway bsGateway) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsGateway.setCreateBy(username);
        bsGateway.setCreateTime(nowDate);
        bsGateway.setUpdateBy(username);
        bsGateway.setUpdateTime(nowDate);
        return toAjax(bsGatewayService.insertBsGateway(bsGateway));
    }

    @ApiOperation("批量新增网关管理")
    @PreAuthorize("@ss.hasPermi('business:gateway:add')")
    @Log(title = "网关管理", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<BsGateway> bsGatewayList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(bsGatewayList).forEach(bsGateway -> {
            bsGateway.setCreateBy(username);
            bsGateway.setCreateTime(nowDate);
            bsGateway.setUpdateBy(username);
            bsGateway.setUpdateTime(nowDate);
        });
        return toAjax(bsGatewayService.insertBsGatewayBatch(bsGatewayList));
    }

    @ApiOperation("修改网关管理")
    @PreAuthorize("@ss.hasPermi('business:gateway:edit')")
    @Log(title = "网关管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BsGateway bsGateway) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsGateway.setUpdateBy(username);
        bsGateway.setUpdateTime(nowDate);
        return toAjax(bsGatewayService.updateBsGateway(bsGateway));
    }

    @ApiOperation("修改网关管理, 不处理设备数据")
    @PreAuthorize("@ss.hasPermi('business:gateway:edit')")
    @Log(title = "网关管理", businessType = BusinessType.UPDATE)
    @PutMapping("/origin")
    public AjaxResult editOrigin(@RequestBody BsGateway bsGateway) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsGateway.setUpdateBy(username);
        bsGateway.setUpdateTime(nowDate);
        return toAjax(bsGatewayService.updateBsGatewayOrigin(bsGateway));
    }

    @ApiOperation("批量修改网关管理")
    @PreAuthorize("@ss.hasPermi('business:gateway:edit')")
    @Log(title = "网关管理", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<BsGateway> bsGatewayList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(bsGatewayList).forEach(bsGateway -> {
            bsGateway.setUpdateBy(username);
            bsGateway.setUpdateTime(nowDate);
        });
        return toAjax(bsGatewayService.updateBsGatewayBatch(bsGatewayList));
    }

    @ApiOperation("删除网关管理")
    @PreAuthorize("@ss.hasPermi('business:gateway:remove')")
    @Log(title = "网关管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(bsGatewayService.deleteBsGatewayByIds(ids));
    }

    @ApiOperation("根据网关编码获取设备列表")
    @PreAuthorize("@ss.hasPermi('business:gateway:list')")
    @GetMapping("/devices/code/{gatewayCode}")
    public TableDataInfo getDevicesByGatewayCode(@PathVariable("gatewayCode") String gatewayCode) {
        startPage();
        List<DeviceMonitor> list = bsDeviceService.selectDeviceListByGatewayCode(gatewayCode);
        return getDataTable(list);
    }
}
