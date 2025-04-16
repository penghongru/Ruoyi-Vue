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
import com.ruoyi.business.after.domain.BsPartRequestBill;
import com.ruoyi.business.after.service.IBsPartRequestBillService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 配件申请Controller
 * 
 * @author hongru
 * @date 2025-04-15
 */
@Api(tags = "配件申请")
@RestController
@RequestMapping("/after/part_request_bill")
public class BsPartRequestBillController extends BaseController {
    @Resource
    private IBsPartRequestBillService bsPartRequestBillService;

    @ApiOperation("查询配件申请列表")
    @PreAuthorize("@ss.hasPermi('after:part_request_bill:list')")
    @GetMapping("/list")
    public TableDataInfo list(BsPartRequestBill bsPartRequestBill) {
        startPage();
        List<BsPartRequestBill> list = bsPartRequestBillService.selectBsPartRequestBillList(bsPartRequestBill);
        return getDataTable(list);
    }

    @ApiOperation("导出配件申请列表")
    @PreAuthorize("@ss.hasPermi('after:part_request_bill:export')")
    @Log(title = "配件申请", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BsPartRequestBill bsPartRequestBill) {
        List<BsPartRequestBill> list = bsPartRequestBillService.selectBsPartRequestBillList(bsPartRequestBill);
        ExcelUtil<BsPartRequestBill> util = new ExcelUtil<BsPartRequestBill>(BsPartRequestBill.class);
        util.exportExcel(response, list, "配件申请数据");
    }

    @ApiOperation("获取配件申请详细信息")
    @PreAuthorize("@ss.hasPermi('after:part_request_bill:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(bsPartRequestBillService.selectBsPartRequestBillById(id));
    }

    @ApiOperation("新增配件申请")
    @PreAuthorize("@ss.hasPermi('after:part_request_bill:add')")
    @Log(title = "配件申请", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BsPartRequestBill bsPartRequestBill) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsPartRequestBill.setCreateBy(username);
        bsPartRequestBill.setCreateTime(nowDate);
        bsPartRequestBill.setUpdateBy(username);
        bsPartRequestBill.setUpdateTime(nowDate);
        return toAjax(bsPartRequestBillService.insertBsPartRequestBill(bsPartRequestBill));
    }

    @ApiOperation("批量新增配件申请")
    @PreAuthorize("@ss.hasPermi('after:part_request_bill:add')")
    @Log(title = "配件申请", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<BsPartRequestBill> bsPartRequestBillList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(bsPartRequestBillList).forEach(bsPartRequestBill -> {
            bsPartRequestBill.setCreateBy(username);
            bsPartRequestBill.setCreateTime(nowDate);
            bsPartRequestBill.setUpdateBy(username);
            bsPartRequestBill.setUpdateTime(nowDate);
        });
        return toAjax(bsPartRequestBillService.insertBsPartRequestBillBatch(bsPartRequestBillList));
    }

    @ApiOperation("修改配件申请")
    @PreAuthorize("@ss.hasPermi('after:part_request_bill:edit')")
    @Log(title = "配件申请", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BsPartRequestBill bsPartRequestBill) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsPartRequestBill.setUpdateBy(username);
        bsPartRequestBill.setUpdateTime(nowDate);
        return toAjax(bsPartRequestBillService.updateBsPartRequestBill(bsPartRequestBill));
    }

    @ApiOperation("批量修改配件申请")
    @PreAuthorize("@ss.hasPermi('after:part_request_bill:edit')")
    @Log(title = "配件申请", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<BsPartRequestBill> bsPartRequestBillList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(bsPartRequestBillList).forEach(bsPartRequestBill -> {
            bsPartRequestBill.setUpdateBy(username);
            bsPartRequestBill.setUpdateTime(nowDate);
        });
        return toAjax(bsPartRequestBillService.updateBsPartRequestBillBatch(bsPartRequestBillList));
    }

    @ApiOperation("删除配件申请")
    @PreAuthorize("@ss.hasPermi('after:part_request_bill:remove')")
    @Log(title = "配件申请", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(bsPartRequestBillService.deleteBsPartRequestBillByIds(ids));
    }
}
