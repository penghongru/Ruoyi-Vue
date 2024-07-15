package com.ruoyi.business.controller;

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
import com.ruoyi.business.domain.GwIoDetail;
import com.ruoyi.business.service.IGwIoDetailService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 收支明细Controller
 *
 * @author hongru
 * @date 2024-07-08
 */
@Api(tags = "收支明细")
@RestController
@RequestMapping("/business/io_detail")
public class GwIoDetailController extends BaseController {
    @Resource
    private IGwIoDetailService gwIoDetailService;


    @ApiOperation("查询收支明细列表")
    @PreAuthorize("@ss.hasPermi('business:io_detail:list')")
    @GetMapping("/list")
    public TableDataInfo list(GwIoDetail gwIoDetail) {
        startPage();
        List<GwIoDetail> list = gwIoDetailService.selectGwIoDetailList(gwIoDetail);
        return getDataTable(list);
    }

    @ApiOperation("导出收支明细列表")
    @PreAuthorize("@ss.hasPermi('business:io_detail:export')")
    @Log(title = "收支明细", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, GwIoDetail gwIoDetail) {
        List<GwIoDetail> list = gwIoDetailService.selectGwIoDetailList(gwIoDetail);
        ExcelUtil<GwIoDetail> util = new ExcelUtil<GwIoDetail>(GwIoDetail.class);
        util.exportExcel(response, list, "收支明细数据");
    }

    @ApiOperation("获取收支明细详细信息")
    @PreAuthorize("@ss.hasPermi('business:io_detail:query')")
    @GetMapping(value = "/{ioDetailId}")
    public AjaxResult getInfo(@PathVariable("ioDetailId") Long ioDetailId) {
        return success(gwIoDetailService.selectGwIoDetailByIoDetailId(ioDetailId));
    }

    @ApiOperation("新增收支明细")
    @PreAuthorize("@ss.hasPermi('business:io_detail:add')")
    @Log(title = "收支明细", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody GwIoDetail gwIoDetail) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        gwIoDetail.setCreateBy(username);
        gwIoDetail.setCreateTime(nowDate);
        gwIoDetail.setUpdateBy(username);
        gwIoDetail.setUpdateTime(nowDate);
        return toAjax(gwIoDetailService.insertGwIoDetail(gwIoDetail));
    }

    @ApiOperation("批量新增收支明细")
    @PreAuthorize("@ss.hasPermi('business:io_detail:add')")
    @Log(title = "收支明细", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<GwIoDetail> gwIoDetailList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(gwIoDetailList).forEach(gwIoDetail -> {
            gwIoDetail.setCreateBy(username);
            gwIoDetail.setCreateTime(nowDate);
            gwIoDetail.setUpdateBy(username);
            gwIoDetail.setUpdateTime(nowDate);
        });
        return toAjax(gwIoDetailService.insertGwIoDetailBatch(gwIoDetailList));
    }

    @ApiOperation("修改收支明细")
    @PreAuthorize("@ss.hasPermi('business:io_detail:edit')")
    @Log(title = "收支明细", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody GwIoDetail gwIoDetail) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        gwIoDetail.setUpdateBy(username);
        gwIoDetail.setUpdateTime(nowDate);
        return toAjax(gwIoDetailService.updateGwIoDetail(gwIoDetail));
    }

    @ApiOperation("批量修改收支明细")
    @PreAuthorize("@ss.hasPermi('business:io_detail:edit')")
    @Log(title = "收支明细", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<GwIoDetail> gwIoDetailList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(gwIoDetailList).forEach(gwIoDetail -> {
            gwIoDetail.setUpdateBy(username);
            gwIoDetail.setUpdateTime(nowDate);
        });
        return toAjax(gwIoDetailService.updateGwIoDetailBatch(gwIoDetailList));
    }

    @ApiOperation("删除收支明细")
    @PreAuthorize("@ss.hasPermi('business:io_detail:remove')")
    @Log(title = "收支明细", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ioDetailIds}")
    public AjaxResult remove(@PathVariable Long[] ioDetailIds) {
        return toAjax(gwIoDetailService.deleteGwIoDetailByIoDetailIds(ioDetailIds));
    }
}
