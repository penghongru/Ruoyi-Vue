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
import com.ruoyi.business.basic.domain.BsWaterFee;
import com.ruoyi.business.basic.service.IBsWaterFeeService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 水费配置Controller
 * 
 * @author hongru
 * @date 2025-04-24
 */
@Api(tags = "水费配置")
@RestController
@RequestMapping("/basic/water_fee")
public class BsWaterFeeController extends BaseController {
    @Resource
    private IBsWaterFeeService bsWaterFeeService;
    @Resource
    private BelongUtil belongUtil;

    @ApiOperation("查询水费配置列表")
    @PreAuthorize("@ss.hasPermi('basic:water_fee:list')")
    @GetMapping("/list")
    public TableDataInfo list(BsWaterFee bsWaterFee) {
        BelongUtil.belongSet(bsWaterFee,belongUtil.getBelong());
        startPage();
        List<BsWaterFee> list = bsWaterFeeService.selectBsWaterFeeList(bsWaterFee);
        return getDataTable(list);
    }

    @ApiOperation("导出水费配置列表")
    @PreAuthorize("@ss.hasPermi('basic:water_fee:export')")
    @Log(title = "水费配置", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BsWaterFee bsWaterFee) {
        List<BsWaterFee> list = bsWaterFeeService.selectBsWaterFeeList(bsWaterFee);
        ExcelUtil<BsWaterFee> util = new ExcelUtil<BsWaterFee>(BsWaterFee.class);
        util.exportExcel(response, list, "水费配置数据");
    }

    @ApiOperation("获取水费配置详细信息")
    @PreAuthorize("@ss.hasPermi('basic:water_fee:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(bsWaterFeeService.selectBsWaterFeeById(id));
    }

    @ApiOperation("新增水费配置")
    @PreAuthorize("@ss.hasPermi('basic:water_fee:add')")
    @Log(title = "水费配置", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BsWaterFee bsWaterFee) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsWaterFee.setCreateBy(username);
        bsWaterFee.setCreateTime(nowDate);
        bsWaterFee.setUpdateBy(username);
        bsWaterFee.setUpdateTime(nowDate);
        BelongUtil.belongSet(bsWaterFee,belongUtil.getBelong());
        return toAjax(bsWaterFeeService.insertBsWaterFee(bsWaterFee));
    }

    @ApiOperation("批量新增水费配置")
    @PreAuthorize("@ss.hasPermi('basic:water_fee:add')")
    @Log(title = "水费配置", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<BsWaterFee> bsWaterFeeList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        Belong belong = belongUtil.getBelong();
        StreamUtil.of(bsWaterFeeList).forEach(bsWaterFee -> {
            bsWaterFee.setCreateBy(username);
            bsWaterFee.setCreateTime(nowDate);
            bsWaterFee.setUpdateBy(username);
            bsWaterFee.setUpdateTime(nowDate);
            BelongUtil.belongSet(bsWaterFee,belong);
        });
        return toAjax(bsWaterFeeService.insertBsWaterFeeBatch(bsWaterFeeList));
    }

    @ApiOperation("修改水费配置")
    @PreAuthorize("@ss.hasPermi('basic:water_fee:edit')")
    @Log(title = "水费配置", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BsWaterFee bsWaterFee) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsWaterFee.setUpdateBy(username);
        bsWaterFee.setUpdateTime(nowDate);
        BelongUtil.belongSet(bsWaterFee,belongUtil.getBelong());
        return toAjax(bsWaterFeeService.updateBsWaterFee(bsWaterFee));
    }

    @ApiOperation("批量修改水费配置")
    @PreAuthorize("@ss.hasPermi('basic:water_fee:edit')")
    @Log(title = "水费配置", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<BsWaterFee> bsWaterFeeList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        Belong belong = belongUtil.getBelong();
        StreamUtil.of(bsWaterFeeList).forEach(bsWaterFee -> {
            bsWaterFee.setUpdateBy(username);
            bsWaterFee.setUpdateTime(nowDate);
            BelongUtil.belongSet(bsWaterFee,belong);
        });
        return toAjax(bsWaterFeeService.updateBsWaterFeeBatch(bsWaterFeeList));
    }

    @ApiOperation("删除水费配置")
    @PreAuthorize("@ss.hasPermi('basic:water_fee:remove')")
    @Log(title = "水费配置", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(bsWaterFeeService.deleteBsWaterFeeByIds(ids));
    }
}
