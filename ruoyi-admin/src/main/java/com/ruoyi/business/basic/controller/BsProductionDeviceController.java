package com.ruoyi.business.basic.controller;

import java.io.File;
import java.nio.file.Files;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;

import com.ruoyi.common.config.RuoYiConfig;
import com.ruoyi.utils.Belong;
import com.ruoyi.utils.BelongUtil;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StreamUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import com.ruoyi.business.basic.domain.BsProductionDevice;
import com.ruoyi.business.basic.service.IBsProductionDeviceService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.multipart.MultipartFile;

/**
 * 生产设备Controller
 * 
 * @author hongru
 * @date 2025-06-09
 */
@Api(tags = "生产设备")
@RestController
@RequestMapping("/basic/production_device")
public class BsProductionDeviceController extends BaseController {
    private static final Logger logger = LoggerFactory.getLogger(BsProductionDeviceController.class);

    @Resource
    private IBsProductionDeviceService bsProductionDeviceService;
    @Resource
    private BelongUtil belongUtil;

    @ApiOperation("查询生产设备列表")
    @PreAuthorize("@ss.hasPermi('basic:production_device:list')")
    @GetMapping("/list")
    public TableDataInfo list(BsProductionDevice bsProductionDevice) {
        BelongUtil.belongSet(bsProductionDevice, belongUtil.getBelong());
        startPage();
        List<BsProductionDevice> list = bsProductionDeviceService.selectBsProductionDeviceList(bsProductionDevice);
        return getDataTable(list);
    }

    @ApiOperation("下载导入生产设备模版")
    @PostMapping("/import/template")
    public void importTemplate(HttpServletResponse response) {
        ExcelUtil<BsProductionDevice> util = new ExcelUtil<>(BsProductionDevice.class);
        util.exportExcel(response, Collections.emptyList(), "生产设备数据");
    }

    @ApiOperation("导入生产设备")
    @PostMapping("/import")
    public AjaxResult importProductionDevice(@RequestParam String filePath) throws Exception {
        String fileUrl = RuoYiConfig.getProfile() + filePath.replace("/profile", "");
        File file = new File(fileUrl);
        ExcelUtil<BsProductionDevice> util = new ExcelUtil<>(BsProductionDevice.class);
        List<BsProductionDevice> importList = util.importExcel(Files.newInputStream(file.toPath()));

        // 验证导入数据不为空
        if (importList == null || importList.isEmpty()) {
            return AjaxResult.error("导入文件为空或格式不正确");
        }

        Belong belong = belongUtil.getBelong();
        StreamUtil.of(importList).forEach(device -> {
            BelongUtil.belongSet(device, belong);
        });

        int insertCount = bsProductionDeviceService.insertBsProductionDeviceBatch(importList);
        return AjaxResult.success("成功导入 " + insertCount + " 条生产设备数据");
    }

    @ApiOperation("导入生产设备数据（完整版）")
    @Log(title = "生产设备", businessType = BusinessType.IMPORT)
    @PreAuthorize("@ss.hasPermi('basic:production_device:import')")
    @PostMapping("/importData")
    public AjaxResult importDataBatch(MultipartFile file, @RequestParam(value = "updateSupport", defaultValue = "false") String updateSupport) throws Exception {
        ExcelUtil<BsProductionDevice> util = new ExcelUtil<BsProductionDevice>(BsProductionDevice.class);
        List<BsProductionDevice> productionDeviceList = util.importExcel(file.getInputStream());

        // 验证导入数据不为空
        if (productionDeviceList == null || productionDeviceList.isEmpty()) {
            return error("导入文件为空或格式不正确");
        }

        try {
            // 处理updateSupport参数，支持多种格式
            Boolean isUpdateSupport = parseUpdateSupport(updateSupport);
            logger.info("导入生产设备 - updateSupport原始值: {}, 解析后值: {}", updateSupport, isUpdateSupport);
            String message = bsProductionDeviceService.importProductionDeviceBatch(productionDeviceList, isUpdateSupport);
            return success(message);
        } catch (Exception e) {
            return error("导入失败：" + e.getMessage());
        }
    }

    /**
     * 解析updateSupport参数
     * 支持: true/false, 1/0, "true"/"false", "1"/"0"
     */
    private Boolean parseUpdateSupport(String updateSupport) {
        if (updateSupport == null || updateSupport.trim().isEmpty()) {
            return false;
        }

        String value = updateSupport.trim().toLowerCase();
        return "true".equals(value) || "1".equals(value);
    }

    @ApiOperation("导出生产设备列表")
    @PreAuthorize("@ss.hasPermi('basic:production_device:export')")
    @Log(title = "生产设备", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BsProductionDevice bsProductionDevice) {
        List<BsProductionDevice> list = bsProductionDeviceService.selectBsProductionDeviceList(bsProductionDevice);
        ExcelUtil<BsProductionDevice> util = new ExcelUtil<BsProductionDevice>(BsProductionDevice.class);
        util.exportExcel(response, list, "生产设备数据");
    }

    @ApiOperation("获取生产设备详细信息")
    @PreAuthorize("@ss.hasPermi('basic:production_device:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(bsProductionDeviceService.selectBsProductionDeviceById(id));
    }

    @ApiOperation("新增生产设备")
    @PreAuthorize("@ss.hasPermi('basic:production_device:add')")
    @Log(title = "生产设备", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BsProductionDevice bsProductionDevice) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsProductionDevice.setCreateBy(username);
        bsProductionDevice.setCreateTime(nowDate);
        bsProductionDevice.setUpdateBy(username);
        bsProductionDevice.setUpdateTime(nowDate);
        BelongUtil.belongSet(bsProductionDevice, belongUtil.getBelong());
        return toAjax(bsProductionDeviceService.insertBsProductionDevice(bsProductionDevice));
    }

    @ApiOperation("批量新增生产设备")
    @PreAuthorize("@ss.hasPermi('basic:production_device:add')")
    @Log(title = "生产设备", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<BsProductionDevice> bsProductionDeviceList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        Belong belong = belongUtil.getBelong();
        StreamUtil.of(bsProductionDeviceList).forEach(bsProductionDevice -> {
            bsProductionDevice.setCreateBy(username);
            bsProductionDevice.setCreateTime(nowDate);
            bsProductionDevice.setUpdateBy(username);
            bsProductionDevice.setUpdateTime(nowDate);
            BelongUtil.belongSet(bsProductionDevice, belong);
        });
        return toAjax(bsProductionDeviceService.insertBsProductionDeviceBatch(bsProductionDeviceList));
    }

    @ApiOperation("修改生产设备")
    @PreAuthorize("@ss.hasPermi('basic:production_device:edit')")
    @Log(title = "生产设备", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BsProductionDevice bsProductionDevice) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsProductionDevice.setUpdateBy(username);
        bsProductionDevice.setUpdateTime(nowDate);
        BelongUtil.belongSet(bsProductionDevice, belongUtil.getBelong());
        return toAjax(bsProductionDeviceService.updateBsProductionDevice(bsProductionDevice));
    }

    @ApiOperation("批量修改生产设备")
    @PreAuthorize("@ss.hasPermi('basic:production_device:edit')")
    @Log(title = "生产设备", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<BsProductionDevice> bsProductionDeviceList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        Belong belong = belongUtil.getBelong();
        StreamUtil.of(bsProductionDeviceList).forEach(bsProductionDevice -> {
            bsProductionDevice.setUpdateBy(username);
            bsProductionDevice.setUpdateTime(nowDate);
            BelongUtil.belongSet(bsProductionDevice, belong);
        });
        return toAjax(bsProductionDeviceService.updateBsProductionDeviceBatch(bsProductionDeviceList));
    }

    @ApiOperation("删除生产设备")
    @PreAuthorize("@ss.hasPermi('basic:production_device:remove')")
    @Log(title = "生产设备", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(bsProductionDeviceService.deleteBsProductionDeviceByIds(ids));
    }
}
