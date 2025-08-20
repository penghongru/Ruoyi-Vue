package com.ruoyi.business.basic.controller;

import com.ruoyi.business.basic.domain.BsMaterialConfig;
import com.ruoyi.business.basic.service.IBsMaterialConfigService;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.config.RuoYiConfig;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.utils.Belong;
import com.ruoyi.utils.BelongUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.io.File;
import java.nio.file.Files;
import java.util.Collections;
import java.util.Date;
import java.util.List;

/**
 * 物料配置Controller
 *
 * @author hongru
 * @date 2025-04-24
 */
@Api(tags = "物料配置")
@RestController
@RequestMapping("/basic/material_config")
public class BsMaterialConfigController extends BaseController {
    private static final Logger logger = LoggerFactory.getLogger(BsMaterialConfigController.class);

    @Resource
    private IBsMaterialConfigService bsMaterialConfigService;
    @Resource
    private BelongUtil belongUtil;

    @ApiOperation("查询物料配置列表")
    @PreAuthorize("@ss.hasPermi('basic:material_config:list')")
    @GetMapping("/list")
    public TableDataInfo list(BsMaterialConfig bsMaterialConfig) {
        BelongUtil.belongSet(bsMaterialConfig, belongUtil.getBelong());
        startPage();
        List<BsMaterialConfig> list = bsMaterialConfigService.selectBsMaterialConfigList(bsMaterialConfig);
        return getDataTable(list);
    }

    @ApiOperation("导出物料配置列表")
    @PreAuthorize("@ss.hasPermi('basic:material_config:export:admin')")
    @Log(title = "物料配置", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BsMaterialConfig bsMaterialConfig, @RequestParam(required = false) String ids) {
        BelongUtil.belongSet(bsMaterialConfig, belongUtil.getBelong());
        List<BsMaterialConfig> list;

        // 如果传入了ids参数，则只导出选中的数据
        if (ids != null && !ids.trim().isEmpty()) {
            String[] idArray = ids.split(",");
            Long[] longIds = new Long[idArray.length];
            for (int i = 0; i < idArray.length; i++) {
                longIds[i] = Long.parseLong(idArray[i].trim());
            }
            list = bsMaterialConfigService.selectBsMaterialConfigByIds(longIds);
        } else {
            list = bsMaterialConfigService.selectBsMaterialConfigList(bsMaterialConfig);
        }

        ExcelUtil<BsMaterialConfig> util = new ExcelUtil<BsMaterialConfig>(BsMaterialConfig.class);
        util.exportExcel(response, list, "物料配置数据");
    }

    @ApiOperation("下载导入物料配置模版")
    @PostMapping("/import/template")
    public void importTemplate(HttpServletResponse response) {
        ExcelUtil<BsMaterialConfig> util = new ExcelUtil<>(BsMaterialConfig.class);
        util.exportExcel(response, Collections.emptyList(), "物料配置数据");
    }

    @ApiOperation("导入物料配置")
    @PostMapping("/import")
    public AjaxResult importMaterialConfig(@RequestParam String filePath) throws Exception {
        String fileUrl = RuoYiConfig.getProfile() + filePath.replace("/profile", "");
        File file = new File(fileUrl);
        ExcelUtil<BsMaterialConfig> util = new ExcelUtil<>(BsMaterialConfig.class);
        List<BsMaterialConfig> importList = util.importExcel(Files.newInputStream(file.toPath()));

        // 验证导入数据不为空
        if (importList == null || importList.isEmpty()) {
            return AjaxResult.error("导入文件为空或格式不正确");
        }

        Belong belong = belongUtil.getBelong();
        StreamUtil.of(importList).forEach(material -> {
            BelongUtil.belongSet(material, belong);
        });

        int insertCount = bsMaterialConfigService.insertBsMaterialConfigBatch(importList);
        return AjaxResult.success("成功导入 " + insertCount + " 条物料配置数据");
    }

    @ApiOperation("导入物料配置数据（完整版）")
    @Log(title = "物料配置", businessType = BusinessType.IMPORT)
    @PreAuthorize("@ss.hasPermi('basic:material_config:import')")
    @PostMapping("/importData")
    public AjaxResult importDataBatch(MultipartFile file, @RequestParam(value = "updateSupport", defaultValue = "false") String updateSupport) throws Exception {
        ExcelUtil<BsMaterialConfig> util = new ExcelUtil<BsMaterialConfig>(BsMaterialConfig.class);
        List<BsMaterialConfig> materialConfigList = util.importExcel(file.getInputStream());

        // 验证导入数据不为空
        if (materialConfigList == null || materialConfigList.isEmpty()) {
            return error("导入文件为空或格式不正确");
        }

        try {
            // 处理updateSupport参数，支持多种格式
            Boolean isUpdateSupport = parseUpdateSupport(updateSupport);
            logger.info("导入物料配置 - updateSupport原始值: {}, 解析后值: {}", updateSupport, isUpdateSupport);
            String message = bsMaterialConfigService.importMaterialConfigBatch(materialConfigList, isUpdateSupport);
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

    @ApiOperation("获取物料配置详细信息")
    @PreAuthorize("@ss.hasPermi('basic:material_config:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(bsMaterialConfigService.selectBsMaterialConfigById(id));
    }

    @ApiOperation("新增物料配置")
    @PreAuthorize("@ss.hasPermi('basic:material_config:add')")
    @Log(title = "物料配置", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BsMaterialConfig bsMaterialConfig) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsMaterialConfig.setCreateBy(username);
        bsMaterialConfig.setCreateTime(nowDate);
        bsMaterialConfig.setUpdateBy(username);
        bsMaterialConfig.setUpdateTime(nowDate);
        BelongUtil.belongSet(bsMaterialConfig, belongUtil.getBelong());
        return toAjax(bsMaterialConfigService.insertBsMaterialConfig(bsMaterialConfig));
    }

    @ApiOperation("批量新增物料配置")
    @PreAuthorize("@ss.hasPermi('basic:material_config:add')")
    @Log(title = "物料配置", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<BsMaterialConfig> bsMaterialConfigList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        Belong belong = belongUtil.getBelong();
        StreamUtil.of(bsMaterialConfigList).forEach(bsMaterialConfig -> {
            bsMaterialConfig.setCreateBy(username);
            bsMaterialConfig.setCreateTime(nowDate);
            bsMaterialConfig.setUpdateBy(username);
            bsMaterialConfig.setUpdateTime(nowDate);
            BelongUtil.belongSet(bsMaterialConfig, belong);
        });
        return toAjax(bsMaterialConfigService.insertBsMaterialConfigBatch(bsMaterialConfigList));
    }

    @ApiOperation("修改物料配置")
    @PreAuthorize("@ss.hasPermi('basic:material_config:edit')")
    @Log(title = "物料配置", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BsMaterialConfig bsMaterialConfig) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsMaterialConfig.setUpdateBy(username);
        bsMaterialConfig.setUpdateTime(nowDate);
        BelongUtil.belongSet(bsMaterialConfig, belongUtil.getBelong());
        return toAjax(bsMaterialConfigService.updateBsMaterialConfig(bsMaterialConfig));
    }

    @ApiOperation("批量修改物料配置")
    @PreAuthorize("@ss.hasPermi('basic:material_config:edit')")
    @Log(title = "物料配置", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<BsMaterialConfig> bsMaterialConfigList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        Belong belong = belongUtil.getBelong();
        StreamUtil.of(bsMaterialConfigList).forEach(bsMaterialConfig -> {
            bsMaterialConfig.setUpdateBy(username);
            bsMaterialConfig.setUpdateTime(nowDate);
            BelongUtil.belongSet(bsMaterialConfig, belong);
        });
        return toAjax(bsMaterialConfigService.updateBsMaterialConfigBatch(bsMaterialConfigList));
    }

    @ApiOperation("删除物料配置")
    @PreAuthorize("@ss.hasPermi('basic:material_config:remove')")
    @Log(title = "物料配置", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(bsMaterialConfigService.deleteBsMaterialConfigByIds(ids));
    }
}
