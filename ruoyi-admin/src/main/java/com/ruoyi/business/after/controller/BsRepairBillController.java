package com.ruoyi.business.after.controller;

import java.util.Date;
import java.util.List;
import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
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
import com.ruoyi.business.after.domain.BsRepairBill;
import com.ruoyi.business.after.service.IBsRepairBillService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 维修单Controller
 * 
 * @author hongru
 * @date 2025-04-15
 */
@Api(tags = "维修单")
@RestController
@RequestMapping("/after/repaire_bill")
public class BsRepairBillController extends BaseController {
    @Resource
    private IBsRepairBillService bsRepairBillService;

    @ApiOperation("查询维修单列表")
    @PreAuthorize("@ss.hasPermi('after:repaire_bill:list')")
    @GetMapping("/list")
    public TableDataInfo list(BsRepairBill bsRepairBill) {
        startPage();
        List<BsRepairBill> list = bsRepairBillService.selectBsRepairBillList(bsRepairBill);
        return getDataTable(list);
    }

    @ApiOperation("导出维修单列表")
    @PreAuthorize("@ss.hasPermi('after:repaire_bill:export')")
    @Log(title = "维修单", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BsRepairBill bsRepairBill) {
        List<BsRepairBill> list = bsRepairBillService.selectBsRepairBillList(bsRepairBill);
        ExcelUtil<BsRepairBill> util = new ExcelUtil<BsRepairBill>(BsRepairBill.class);
        util.exportExcel(response, list, "维修单数据");
    }

    @ApiOperation("获取维修单详细信息")
    @PreAuthorize("@ss.hasPermi('after:repaire_bill:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(bsRepairBillService.selectBsRepairBillById(id));
    }

    @ApiOperation("新增维修单")
    @PreAuthorize("@ss.hasPermi('after:repaire_bill:add')")
    @Log(title = "维修单", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BsRepairBill bsRepairBill) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsRepairBill.setCreateBy(username);
        bsRepairBill.setCreateTime(nowDate);
        bsRepairBill.setUpdateBy(username);
        bsRepairBill.setUpdateTime(nowDate);
        return toAjax(bsRepairBillService.insertBsRepairBill(bsRepairBill));
    }

    @ApiOperation("批量新增维修单")
    @PreAuthorize("@ss.hasPermi('after:repaire_bill:add')")
    @Log(title = "维修单", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<BsRepairBill> bsRepairBillList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(bsRepairBillList).forEach(bsRepairBill -> {
            bsRepairBill.setCreateBy(username);
            bsRepairBill.setCreateTime(nowDate);
            bsRepairBill.setUpdateBy(username);
            bsRepairBill.setUpdateTime(nowDate);
        });
        return toAjax(bsRepairBillService.insertBsRepairBillBatch(bsRepairBillList));
    }

    @ApiOperation("修改维修单")
    @PreAuthorize("@ss.hasPermi('after:repaire_bill:edit')")
    @Log(title = "维修单", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BsRepairBill bsRepairBill) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsRepairBill.setUpdateBy(username);
        bsRepairBill.setUpdateTime(nowDate);
        return toAjax(bsRepairBillService.updateBsRepairBill(bsRepairBill));
    }

    @ApiOperation("批量修改维修单")
    @PreAuthorize("@ss.hasPermi('after:repaire_bill:edit')")
    @Log(title = "维修单", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<BsRepairBill> bsRepairBillList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(bsRepairBillList).forEach(bsRepairBill -> {
            bsRepairBill.setUpdateBy(username);
            bsRepairBill.setUpdateTime(nowDate);
        });
        return toAjax(bsRepairBillService.updateBsRepairBillBatch(bsRepairBillList));
    }

    @ApiOperation("删除维修单")
    @PreAuthorize("@ss.hasPermi('after:repaire_bill:remove')")
    @Log(title = "维修单", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(bsRepairBillService.deleteBsRepairBillByIds(ids));
    }
}
