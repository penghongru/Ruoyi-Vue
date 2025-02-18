package com.ruoyi.business.device.controller;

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
import com.ruoyi.business.device.domain.BsProductFit;
import com.ruoyi.business.device.service.IBsProductFitService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 产品配件Controller
 * 
 * @author hongru
 * @date 2025-02-18
 */
@Api(tags = "产品配件")
@RestController
@RequestMapping("/business/product_fit")
public class BsProductFitController extends BaseController {
    @Resource
    private IBsProductFitService bsProductFitService;

    @ApiOperation("查询产品配件列表")
    @PreAuthorize("@ss.hasPermi('business:product_fit:list')")
    @GetMapping("/list")
    public TableDataInfo list(BsProductFit bsProductFit) {
        startPage();
        List<BsProductFit> list = bsProductFitService.selectBsProductFitList(bsProductFit);
        return getDataTable(list);
    }

    @ApiOperation("导出产品配件列表")
    @PreAuthorize("@ss.hasPermi('business:product_fit:export')")
    @Log(title = "产品配件", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BsProductFit bsProductFit) {
        List<BsProductFit> list = bsProductFitService.selectBsProductFitList(bsProductFit);
        ExcelUtil<BsProductFit> util = new ExcelUtil<BsProductFit>(BsProductFit.class);
        util.exportExcel(response, list, "产品配件数据");
    }

    @ApiOperation("获取产品配件详细信息")
    @PreAuthorize("@ss.hasPermi('business:product_fit:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(bsProductFitService.selectBsProductFitById(id));
    }

    @ApiOperation("新增产品配件")
    @PreAuthorize("@ss.hasPermi('business:product_fit:add')")
    @Log(title = "产品配件", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BsProductFit bsProductFit) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsProductFit.setCreateBy(username);
        bsProductFit.setCreateTime(nowDate);
        bsProductFit.setUpdateBy(username);
        bsProductFit.setUpdateTime(nowDate);
        return toAjax(bsProductFitService.insertBsProductFit(bsProductFit));
    }

    @ApiOperation("批量新增产品配件")
    @PreAuthorize("@ss.hasPermi('business:product_fit:add')")
    @Log(title = "产品配件", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<BsProductFit> bsProductFitList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(bsProductFitList).forEach(bsProductFit -> {
            bsProductFit.setCreateBy(username);
            bsProductFit.setCreateTime(nowDate);
            bsProductFit.setUpdateBy(username);
            bsProductFit.setUpdateTime(nowDate);
        });
        return toAjax(bsProductFitService.insertBsProductFitBatch(bsProductFitList));
    }

    @ApiOperation("修改产品配件")
    @PreAuthorize("@ss.hasPermi('business:product_fit:edit')")
    @Log(title = "产品配件", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BsProductFit bsProductFit) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsProductFit.setUpdateBy(username);
        bsProductFit.setUpdateTime(nowDate);
        return toAjax(bsProductFitService.updateBsProductFit(bsProductFit));
    }

    @ApiOperation("批量修改产品配件")
    @PreAuthorize("@ss.hasPermi('business:product_fit:edit')")
    @Log(title = "产品配件", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<BsProductFit> bsProductFitList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(bsProductFitList).forEach(bsProductFit -> {
            bsProductFit.setUpdateBy(username);
            bsProductFit.setUpdateTime(nowDate);
        });
        return toAjax(bsProductFitService.updateBsProductFitBatch(bsProductFitList));
    }

    @ApiOperation("删除产品配件")
    @PreAuthorize("@ss.hasPermi('business:product_fit:remove')")
    @Log(title = "产品配件", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(bsProductFitService.deleteBsProductFitByIds(ids));
    }
}
