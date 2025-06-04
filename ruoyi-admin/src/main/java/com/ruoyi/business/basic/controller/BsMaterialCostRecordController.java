package com.ruoyi.business.basic.controller;

import java.util.Date;
import java.util.List;
import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;

import com.ruoyi.constants.BelongType;
import com.ruoyi.utils.Belong;
import com.ruoyi.utils.BelongUtil;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StreamUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import com.ruoyi.business.basic.domain.BsMaterialCostRecord;
import com.ruoyi.business.basic.service.IBsMaterialCostRecordService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 物料损耗Controller
 * 
 * @author hongru
 * @date 2025-04-24
 */
@Api(tags = "物料损耗")
@RestController
@RequestMapping("/basic/material_cost_record")
public class BsMaterialCostRecordController extends BaseController {
    @Resource
    private IBsMaterialCostRecordService bsMaterialCostRecordService;
    @Resource
    private BelongUtil belongUtil;

    @ApiOperation("查询物料损耗列表")
    @PreAuthorize("@ss.hasPermi('basic:material_cost_record:list')")
    @GetMapping("/list")
    public TableDataInfo list(BsMaterialCostRecord bsMaterialCostRecord) {
        BelongUtil.belongSet(bsMaterialCostRecord, belongUtil.getBelong());
        startPage();
        List<BsMaterialCostRecord> list = bsMaterialCostRecordService.selectBsMaterialCostRecordList(bsMaterialCostRecord);
        return getDataTable(list);
    }

    @ApiOperation("导出物料损耗列表")
    @PreAuthorize("@ss.hasPermi('basic:material_cost_record:export')")
    @Log(title = "物料损耗", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BsMaterialCostRecord bsMaterialCostRecord) {
        List<BsMaterialCostRecord> list = bsMaterialCostRecordService.selectBsMaterialCostRecordList(bsMaterialCostRecord);
        ExcelUtil<BsMaterialCostRecord> util = new ExcelUtil<BsMaterialCostRecord>(BsMaterialCostRecord.class);
        util.exportExcel(response, list, "物料损耗数据");
    }

    @ApiOperation("获取物料损耗详细信息")
    @PreAuthorize("@ss.hasPermi('basic:material_cost_record:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(bsMaterialCostRecordService.selectBsMaterialCostRecordById(id));
    }

    @ApiOperation("新增物料损耗")
    @PreAuthorize("@ss.hasPermi('basic:material_cost_record:add')")
    @Log(title = "物料损耗", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BsMaterialCostRecord bsMaterialCostRecord) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsMaterialCostRecord.setCreateBy(username);
        bsMaterialCostRecord.setCreateTime(nowDate);
        bsMaterialCostRecord.setUpdateBy(username);
        bsMaterialCostRecord.setUpdateTime(nowDate);
        BelongUtil.belongSet(bsMaterialCostRecord, belongUtil.getBelong());
        return toAjax(bsMaterialCostRecordService.insertBsMaterialCostRecord(bsMaterialCostRecord));
    }

    @ApiOperation("批量新增物料损耗")
    @PreAuthorize("@ss.hasPermi('basic:material_cost_record:add')")
    @Log(title = "物料损耗", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<BsMaterialCostRecord> bsMaterialCostRecordList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        Belong belong = belongUtil.getBelong();
        StreamUtil.of(bsMaterialCostRecordList).forEach(bsMaterialCostRecord -> {
            bsMaterialCostRecord.setCreateBy(username);
            bsMaterialCostRecord.setCreateTime(nowDate);
            bsMaterialCostRecord.setUpdateBy(username);
            bsMaterialCostRecord.setUpdateTime(nowDate);
            BelongUtil.belongSet(bsMaterialCostRecord, belong);
        });
        return toAjax(bsMaterialCostRecordService.insertBsMaterialCostRecordBatch(bsMaterialCostRecordList));
    }

    @ApiOperation("修改物料损耗")
    @PreAuthorize("@ss.hasPermi('basic:material_cost_record:edit')")
    @Log(title = "物料损耗", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BsMaterialCostRecord bsMaterialCostRecord) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsMaterialCostRecord.setUpdateBy(username);
        bsMaterialCostRecord.setUpdateTime(nowDate);
        BelongUtil.belongSet(bsMaterialCostRecord, belongUtil.getBelong());
        return toAjax(bsMaterialCostRecordService.updateBsMaterialCostRecord(bsMaterialCostRecord));
    }

    @ApiOperation("批量修改物料损耗")
    @PreAuthorize("@ss.hasPermi('basic:material_cost_record:edit')")
    @Log(title = "物料损耗", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<BsMaterialCostRecord> bsMaterialCostRecordList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        Belong belong = belongUtil.getBelong();
        StreamUtil.of(bsMaterialCostRecordList).forEach(bsMaterialCostRecord -> {
            bsMaterialCostRecord.setUpdateBy(username);
            bsMaterialCostRecord.setUpdateTime(nowDate);
            BelongUtil.belongSet(bsMaterialCostRecord, belong);
        });
        return toAjax(bsMaterialCostRecordService.updateBsMaterialCostRecordBatch(bsMaterialCostRecordList));
    }

    @ApiOperation("删除物料损耗")
    @PreAuthorize("@ss.hasPermi('basic:material_cost_record:remove')")
    @Log(title = "物料损耗", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(bsMaterialCostRecordService.deleteBsMaterialCostRecordByIds(ids));
    }
}
