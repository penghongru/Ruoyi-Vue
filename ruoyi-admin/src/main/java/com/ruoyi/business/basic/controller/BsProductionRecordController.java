package com.ruoyi.business.basic.controller;

import com.ruoyi.business.basic.domain.BsProductionRecord;
import com.ruoyi.business.basic.domain.BsProductionRecordItem;
import com.ruoyi.business.basic.domain.dto.ProductionRecordImportDto;
import com.ruoyi.business.basic.service.IBsProductionRecordService;
import com.ruoyi.business.basic.service.IBsProductionRecordItemService;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.constants.BelongType;
import com.ruoyi.constants.CommonApprovalStatus;
import com.ruoyi.utils.Belong;
import com.ruoyi.utils.BelongUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.util.Date;
import java.util.List;
import java.util.Optional;

/**
 * 产值记录Controller
 *
 * @author hongru
 * @date 2025-04-23
 */
@Api(tags = "产值记录")
@RestController
@RequestMapping("/basic/production_record")
public class BsProductionRecordController extends BaseController {
    @Resource
    private IBsProductionRecordService bsProductionRecordService;
    @Resource
    private IBsProductionRecordItemService bsProductionRecordItemService;
    @Resource
    private BelongUtil belongUtil;

    @ApiOperation("审批拒绝")
    @PostMapping("/approval/reject/{recordId}")
    public AjaxResult approvalReject(@PathVariable("recordId") Long recordId) {
        Optional.ofNullable(bsProductionRecordService.selectBsProductionRecordById(recordId))
                .map(record -> {
                    record.setApprovalStatus(CommonApprovalStatus.APPROVAL_REJECT);
                    return record;
                })
                .ifPresent(bsProductionRecordService::updateBsProductionRecord);
        return AjaxResult.success();
    }

    @ApiOperation("审批通过")
    @PostMapping("/approval/pass/{recordId}")
    public AjaxResult approvalPass(@PathVariable("recordId") Long recordId) {
        Optional.ofNullable(bsProductionRecordService.selectBsProductionRecordById(recordId))
                .map(record -> {
                    record.setApprovalStatus(CommonApprovalStatus.APPROVAL_PASS);
                    return record;
                })
                .ifPresent(bsProductionRecordService::updateBsProductionRecord);
        return AjaxResult.success();
    }

    @ApiOperation("查询产值记录列表")
    @PreAuthorize("@ss.hasPermi('basic:production_record:list')")
    @GetMapping("/list")
    public TableDataInfo list(BsProductionRecord bsProductionRecord) {
        BelongUtil.belongSet(bsProductionRecord, belongUtil.getBelong());
        startPage();
        List<BsProductionRecord> list = bsProductionRecordService.selectBsProductionRecordList(bsProductionRecord);
        return getDataTable(list);
    }

    @ApiOperation("导出产值记录列表")
    @PreAuthorize("@ss.hasPermi('basic:production_record:export')")
    @Log(title = "产值记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BsProductionRecord bsProductionRecord) {
        List<BsProductionRecord> list = bsProductionRecordService.selectBsProductionRecordList(bsProductionRecord);
        ExcelUtil<BsProductionRecord> util = new ExcelUtil<BsProductionRecord>(BsProductionRecord.class);
        util.exportExcel(response, list, "产值记录数据");
    }

    @ApiOperation("获取产值记录详细信息")
    @PreAuthorize("@ss.hasPermi('basic:production_record:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(bsProductionRecordService.selectBsProductionRecordById(id));
    }

    @ApiOperation("新增产值记录")
    @PreAuthorize("@ss.hasPermi('basic:production_record:add')")
    @Log(title = "产值记录", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BsProductionRecord bsProductionRecord) {
        String nickname = getNickname();
        Date nowDate = DateUtils.getNowDate();
        bsProductionRecord.setCreateBy(nickname);
        bsProductionRecord.setCreateTime(nowDate);
        bsProductionRecord.setUpdateBy(nickname);
        bsProductionRecord.setUpdateTime(nowDate);
        BelongUtil.belongSet(bsProductionRecord, belongUtil.getBelong());
        return toAjax(bsProductionRecordService.insertBsProductionRecord(bsProductionRecord));
    }

    @ApiOperation("批量新增产值记录")
    @PreAuthorize("@ss.hasPermi('basic:production_record:add')")
    @Log(title = "产值记录", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<BsProductionRecord> bsProductionRecordList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        Belong belong = belongUtil.getBelong();
        StreamUtil.of(bsProductionRecordList).forEach(bsProductionRecord -> {
            BelongUtil.belongSet(bsProductionRecord, belong);
            bsProductionRecord.setCreateBy(username);
            bsProductionRecord.setCreateTime(nowDate);
            bsProductionRecord.setUpdateBy(username);
            bsProductionRecord.setUpdateTime(nowDate);
        });
        return toAjax(bsProductionRecordService.insertBsProductionRecordBatch(bsProductionRecordList));
    }

    @ApiOperation("修改产值记录")
    @PreAuthorize("@ss.hasPermi('basic:production_record:edit')")
    @Log(title = "产值记录", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BsProductionRecord bsProductionRecord) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsProductionRecord.setUpdateBy(username);
        bsProductionRecord.setUpdateTime(nowDate);
        BelongUtil.belongSet(bsProductionRecord, belongUtil.getBelong());
        return toAjax(bsProductionRecordService.updateBsProductionRecord(bsProductionRecord));
    }

    @ApiOperation("批量修改产值记录")
    @PreAuthorize("@ss.hasPermi('basic:production_record:edit')")
    @Log(title = "产值记录", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<BsProductionRecord> bsProductionRecordList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        Belong belong = belongUtil.getBelong();
        StreamUtil.of(bsProductionRecordList).forEach(bsProductionRecord -> {
            BelongUtil.belongSet(bsProductionRecord, belong);
            bsProductionRecord.setUpdateBy(username);
            bsProductionRecord.setUpdateTime(nowDate);
        });
        return toAjax(bsProductionRecordService.updateBsProductionRecordBatch(bsProductionRecordList));
    }

    @ApiOperation("删除产值记录")
    @PreAuthorize("@ss.hasPermi('basic:production_record:remove')")
    @Log(title = "产值记录", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(bsProductionRecordService.deleteBsProductionRecordByIds(ids));
    }

    @ApiOperation("查询产值记录子表列表")
    @PreAuthorize("@ss.hasPermi('basic:production_record:query')")
    @GetMapping("/items/{recordId}")
    public AjaxResult getItems(@PathVariable("recordId") Long recordId) {
        List<BsProductionRecordItem> itemList = bsProductionRecordItemService.selectBsProductionRecordItemByRecordId(recordId);
        return success(itemList);
    }

    @ApiOperation("新增产值记录子表")
    @PreAuthorize("@ss.hasPermi('basic:production_record:edit')")
    @Log(title = "产值记录子表", businessType = BusinessType.INSERT)
    @PostMapping("/items")
    public AjaxResult addItem(@RequestBody BsProductionRecordItem item) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        item.setCreateBy(username);
        item.setUpdateBy(username);
        item.setCreateTime(nowDate);
        item.setUpdateTime(nowDate);
        return toAjax(bsProductionRecordItemService.insertBsProductionRecordItem(item));
    }

    @ApiOperation("修改产值记录子表")
    @PreAuthorize("@ss.hasPermi('basic:production_record:edit')")
    @Log(title = "产值记录子表", businessType = BusinessType.UPDATE)
    @PutMapping("/items")
    public AjaxResult editItem(@RequestBody BsProductionRecordItem item) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        item.setUpdateBy(username);
        item.setUpdateTime(nowDate);
        return toAjax(bsProductionRecordItemService.updateBsProductionRecordItem(item));
    }

    @ApiOperation("删除产值记录子表")
    @PreAuthorize("@ss.hasPermi('basic:production_record:edit')")
    @Log(title = "产值记录子表", businessType = BusinessType.DELETE)
    @DeleteMapping("/items/{ids}")
    public AjaxResult removeItems(@PathVariable Long[] ids) {
        return toAjax(bsProductionRecordItemService.deleteBsProductionRecordItemByIds(ids));
    }

    @ApiOperation("批量保存产值记录子表（支持重复数据合并）")
    @PreAuthorize("@ss.hasPermi('basic:production_record:edit')")
    @Log(title = "产值记录子表", businessType = BusinessType.UPDATE)
    @PostMapping("/items/batch/{recordId}")
    public AjaxResult saveItemsBatch(@PathVariable("recordId") Long recordId, @RequestBody List<BsProductionRecordItem> itemList) {
        String username = getUsername();
        int result = bsProductionRecordItemService.saveProductionRecordItems(recordId, itemList, username);
        return toAjax(result);
    }

    @ApiOperation("计算产值记录总金额")
    @PreAuthorize("@ss.hasPermi('basic:production_record:query')")
    @GetMapping("/calculate/{recordId}")
    public AjaxResult calculateTotalValue(@PathVariable("recordId") Long recordId) {
        Double totalValue = bsProductionRecordItemService.calculateTotalValue(recordId);
        return success(totalValue);
    }

    @ApiOperation("下载产值记录导入模板")
    @PreAuthorize("@ss.hasPermi('basic:production_record:import')")
    @PostMapping("/importTemplate")
    public void importTemplate(HttpServletResponse response) {
        ExcelUtil<ProductionRecordImportDto> util = new ExcelUtil<>(ProductionRecordImportDto.class);
        util.importTemplateExcel(response, "产值记录导入模板");
    }

    @ApiOperation("导入产值记录数据")
    @PreAuthorize("@ss.hasPermi('basic:production_record:import')")
    @Log(title = "产值记录导入", businessType = BusinessType.IMPORT)
    @PostMapping("/import")
    public AjaxResult importData(MultipartFile file) throws Exception {
        ExcelUtil<ProductionRecordImportDto> util = new ExcelUtil<>(ProductionRecordImportDto.class);
        List<ProductionRecordImportDto> importList = util.importExcel(file.getInputStream());
        Object result = bsProductionRecordService.importProductionRecordData(importList);
        return success(result);
    }
}
