package com.ruoyi.business.basic.controller;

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
import com.ruoyi.business.basic.domain.BsSales;
import com.ruoyi.business.basic.service.IBsSalesService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 销售人员Controller
 * 
 * @author hongru
 * @date 2025-02-14
 */
@Api(tags = "销售人员")
@RestController
@RequestMapping("/business/sales")
public class BsSalesController extends BaseController {
    @Resource
    private IBsSalesService bsSalesService;

    @ApiOperation("查询销售人员列表")
    @PreAuthorize("@ss.hasPermi('business:sales:list')")
    @GetMapping("/list")
    public TableDataInfo list(BsSales bsSales) {
        startPage();
        List<BsSales> list = bsSalesService.selectBsSalesList(bsSales);
        return getDataTable(list);
    }

    @ApiOperation("导出销售人员列表")
    @PreAuthorize("@ss.hasPermi('business:sales:export')")
    @Log(title = "销售人员", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BsSales bsSales) {
        List<BsSales> list = bsSalesService.selectBsSalesList(bsSales);
        ExcelUtil<BsSales> util = new ExcelUtil<BsSales>(BsSales.class);
        util.exportExcel(response, list, "销售人员数据");
    }

    @ApiOperation("获取销售人员详细信息")
    @PreAuthorize("@ss.hasPermi('business:sales:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(bsSalesService.selectBsSalesById(id));
    }

    @ApiOperation("新增销售人员")
    @PreAuthorize("@ss.hasPermi('business:sales:add')")
    @Log(title = "销售人员", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BsSales bsSales) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsSales.setCreateBy(username);
        bsSales.setCreateTime(nowDate);
        bsSales.setUpdateBy(username);
        bsSales.setUpdateTime(nowDate);
        return toAjax(bsSalesService.insertBsSales(bsSales));
    }

    @ApiOperation("批量新增销售人员")
    @PreAuthorize("@ss.hasPermi('business:sales:add')")
    @Log(title = "销售人员", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<BsSales> bsSalesList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(bsSalesList).forEach(bsSales -> {
            bsSales.setCreateBy(username);
            bsSales.setCreateTime(nowDate);
            bsSales.setUpdateBy(username);
            bsSales.setUpdateTime(nowDate);
        });
        return toAjax(bsSalesService.insertBsSalesBatch(bsSalesList));
    }

    @ApiOperation("修改销售人员")
    @PreAuthorize("@ss.hasPermi('business:sales:edit')")
    @Log(title = "销售人员", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BsSales bsSales) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsSales.setUpdateBy(username);
        bsSales.setUpdateTime(nowDate);
        return toAjax(bsSalesService.updateBsSales(bsSales));
    }

    @ApiOperation("批量修改销售人员")
    @PreAuthorize("@ss.hasPermi('business:sales:edit')")
    @Log(title = "销售人员", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<BsSales> bsSalesList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(bsSalesList).forEach(bsSales -> {
            bsSales.setUpdateBy(username);
            bsSales.setUpdateTime(nowDate);
        });
        return toAjax(bsSalesService.updateBsSalesBatch(bsSalesList));
    }

    @ApiOperation("删除销售人员")
    @PreAuthorize("@ss.hasPermi('business:sales:remove')")
    @Log(title = "销售人员", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(bsSalesService.deleteBsSalesByIds(ids));
    }
}
