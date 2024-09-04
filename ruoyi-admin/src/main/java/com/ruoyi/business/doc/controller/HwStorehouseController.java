package com.ruoyi.business.doc.controller;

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
import com.ruoyi.business.doc.domain.HwStorehouse;
import com.ruoyi.business.doc.service.IHwStorehouseService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 贮存点Controller
 * 
 * @author hongru
 * @date 2024-09-05
 */
@Api(tags = "贮存点")
@RestController
@RequestMapping("/doc/storehouse")
public class HwStorehouseController extends BaseController {
    @Resource
    private IHwStorehouseService hwStorehouseService;

    @ApiOperation("查询贮存点列表")
    @PreAuthorize("@ss.hasPermi('doc:storehouse:list')")
    @GetMapping("/list")
    public TableDataInfo list(HwStorehouse hwStorehouse) {
        startPage();
        List<HwStorehouse> list = hwStorehouseService.selectHwStorehouseList(hwStorehouse);
        return getDataTable(list);
    }

    @ApiOperation("导出贮存点列表")
    @PreAuthorize("@ss.hasPermi('doc:storehouse:export')")
    @Log(title = "贮存点", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, HwStorehouse hwStorehouse) {
        List<HwStorehouse> list = hwStorehouseService.selectHwStorehouseList(hwStorehouse);
        ExcelUtil<HwStorehouse> util = new ExcelUtil<HwStorehouse>(HwStorehouse.class);
        util.exportExcel(response, list, "贮存点数据");
    }

    @ApiOperation("获取贮存点详细信息")
    @PreAuthorize("@ss.hasPermi('doc:storehouse:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(hwStorehouseService.selectHwStorehouseById(id));
    }

    @ApiOperation("新增贮存点")
    @PreAuthorize("@ss.hasPermi('doc:storehouse:add')")
    @Log(title = "贮存点", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody HwStorehouse hwStorehouse) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        hwStorehouse.setCreateBy(username);
        hwStorehouse.setCreateTime(nowDate);
        hwStorehouse.setUpdateBy(username);
        hwStorehouse.setUpdateTime(nowDate);
        return toAjax(hwStorehouseService.insertHwStorehouse(hwStorehouse));
    }

    @ApiOperation("批量新增贮存点")
    @PreAuthorize("@ss.hasPermi('doc:storehouse:add')")
    @Log(title = "贮存点", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<HwStorehouse> hwStorehouseList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(hwStorehouseList).forEach(hwStorehouse -> {
            hwStorehouse.setCreateBy(username);
            hwStorehouse.setCreateTime(nowDate);
            hwStorehouse.setUpdateBy(username);
            hwStorehouse.setUpdateTime(nowDate);
        });
        return toAjax(hwStorehouseService.insertHwStorehouseBatch(hwStorehouseList));
    }

    @ApiOperation("修改贮存点")
    @PreAuthorize("@ss.hasPermi('doc:storehouse:edit')")
    @Log(title = "贮存点", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody HwStorehouse hwStorehouse) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        hwStorehouse.setUpdateBy(username);
        hwStorehouse.setUpdateTime(nowDate);
        return toAjax(hwStorehouseService.updateHwStorehouse(hwStorehouse));
    }

    @ApiOperation("批量修改贮存点")
    @PreAuthorize("@ss.hasPermi('doc:storehouse:edit')")
    @Log(title = "贮存点", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<HwStorehouse> hwStorehouseList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(hwStorehouseList).forEach(hwStorehouse -> {
            hwStorehouse.setUpdateBy(username);
            hwStorehouse.setUpdateTime(nowDate);
        });
        return toAjax(hwStorehouseService.updateHwStorehouseBatch(hwStorehouseList));
    }

    @ApiOperation("删除贮存点")
    @PreAuthorize("@ss.hasPermi('doc:storehouse:remove')")
    @Log(title = "贮存点", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(hwStorehouseService.deleteHwStorehouseByIds(ids));
    }
}
