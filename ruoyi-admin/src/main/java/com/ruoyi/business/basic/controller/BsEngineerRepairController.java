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
import com.ruoyi.business.basic.domain.BsEngineerRepair;
import com.ruoyi.business.basic.service.IBsEngineerRepairService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 维修工程师Controller
 * 
 * @author hongru
 * @date 2025-04-12
 */
@Api(tags = "维修工程师")
@RestController
@RequestMapping("/business/engineer_repair")
public class BsEngineerRepairController extends BaseController {
    @Resource
    private IBsEngineerRepairService bsEngineerRepairService;

    @ApiOperation("查询维修工程师列表")
    @PreAuthorize("@ss.hasPermi('business:engineer_repair:list')")
    @GetMapping("/list")
    public TableDataInfo list(BsEngineerRepair bsEngineerRepair) {
        startPage();
        List<BsEngineerRepair> list = bsEngineerRepairService.selectBsEngineerRepairList(bsEngineerRepair);
        return getDataTable(list);
    }

    @ApiOperation("导出维修工程师列表")
    @PreAuthorize("@ss.hasPermi('business:engineer_repair:export')")
    @Log(title = "维修工程师", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BsEngineerRepair bsEngineerRepair) {
        List<BsEngineerRepair> list = bsEngineerRepairService.selectBsEngineerRepairList(bsEngineerRepair);
        ExcelUtil<BsEngineerRepair> util = new ExcelUtil<BsEngineerRepair>(BsEngineerRepair.class);
        util.exportExcel(response, list, "维修工程师数据");
    }

    @ApiOperation("获取维修工程师详细信息")
    @PreAuthorize("@ss.hasPermi('business:engineer_repair:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(bsEngineerRepairService.selectBsEngineerRepairById(id));
    }

    @ApiOperation("新增维修工程师")
    @PreAuthorize("@ss.hasPermi('business:engineer_repair:add')")
    @Log(title = "维修工程师", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BsEngineerRepair bsEngineerRepair) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsEngineerRepair.setCreateBy(username);
        bsEngineerRepair.setCreateTime(nowDate);
        bsEngineerRepair.setUpdateBy(username);
        bsEngineerRepair.setUpdateTime(nowDate);
        return toAjax(bsEngineerRepairService.insertBsEngineerRepair(bsEngineerRepair));
    }

    @ApiOperation("批量新增维修工程师")
    @PreAuthorize("@ss.hasPermi('business:engineer_repair:add')")
    @Log(title = "维修工程师", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<BsEngineerRepair> bsEngineerRepairList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(bsEngineerRepairList).forEach(bsEngineerRepair -> {
            bsEngineerRepair.setCreateBy(username);
            bsEngineerRepair.setCreateTime(nowDate);
            bsEngineerRepair.setUpdateBy(username);
            bsEngineerRepair.setUpdateTime(nowDate);
        });
        return toAjax(bsEngineerRepairService.insertBsEngineerRepairBatch(bsEngineerRepairList));
    }

    @ApiOperation("修改维修工程师")
    @PreAuthorize("@ss.hasPermi('business:engineer_repair:edit')")
    @Log(title = "维修工程师", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BsEngineerRepair bsEngineerRepair) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsEngineerRepair.setUpdateBy(username);
        bsEngineerRepair.setUpdateTime(nowDate);
        return toAjax(bsEngineerRepairService.updateBsEngineerRepair(bsEngineerRepair));
    }

    @ApiOperation("批量修改维修工程师")
    @PreAuthorize("@ss.hasPermi('business:engineer_repair:edit')")
    @Log(title = "维修工程师", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<BsEngineerRepair> bsEngineerRepairList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(bsEngineerRepairList).forEach(bsEngineerRepair -> {
            bsEngineerRepair.setUpdateBy(username);
            bsEngineerRepair.setUpdateTime(nowDate);
        });
        return toAjax(bsEngineerRepairService.updateBsEngineerRepairBatch(bsEngineerRepairList));
    }

    @ApiOperation("删除维修工程师")
    @PreAuthorize("@ss.hasPermi('business:engineer_repair:remove')")
    @Log(title = "维修工程师", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(bsEngineerRepairService.deleteBsEngineerRepairByIds(ids));
    }
}
