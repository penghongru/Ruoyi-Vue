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
import com.ruoyi.business.domain.GwCompanyDetail;
import com.ruoyi.business.service.IGwCompanyDetailService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 公司明细Controller
 *
 * @author hongru
 * @date 2024-07-17
 */
@Api(tags = "公司明细")
@RestController
@RequestMapping("/business/company_detail")
public class GwCompanyDetailController extends BaseController {
    @Resource
    private IGwCompanyDetailService gwCompanyDetailService;

    @ApiOperation("查询公司明细列表")
    @PreAuthorize("@ss.hasPermi('business:company_detail:list')")
    @GetMapping("/list")
    public TableDataInfo list(GwCompanyDetail gwCompanyDetail) {
        startPage();
        List<GwCompanyDetail> list = gwCompanyDetailService.selectGwCompanyDetailList(gwCompanyDetail);
        return getDataTable(list, gwCompanyDetailService.sumTotal(gwCompanyDetail));
    }

    @ApiOperation("导出公司明细列表")
    @PreAuthorize("@ss.hasPermi('business:company_detail:export')")
    @Log(title = "公司明细", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, GwCompanyDetail gwCompanyDetail) {
        List<GwCompanyDetail> list = gwCompanyDetailService.selectGwCompanyDetailList(gwCompanyDetail);
        ExcelUtil<GwCompanyDetail> util = new ExcelUtil<GwCompanyDetail>(GwCompanyDetail.class);
        util.exportExcel(response, list, "公司明细数据");
    }

    @ApiOperation("获取公司明细详细信息")
    @PreAuthorize("@ss.hasPermi('business:company_detail:query')")
    @GetMapping(value = "/{storageId}")
    public AjaxResult getInfo(@PathVariable("storageId") Long storageId) {
        return success(gwCompanyDetailService.selectGwCompanyDetailByStorageId(storageId));
    }

    @ApiOperation("新增公司明细")
    @PreAuthorize("@ss.hasPermi('business:company_detail:add')")
    @Log(title = "公司明细", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody GwCompanyDetail gwCompanyDetail) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        gwCompanyDetail.setCreateBy(username);
        gwCompanyDetail.setCreateTime(nowDate);
        gwCompanyDetail.setUpdateBy(username);
        gwCompanyDetail.setUpdateTime(nowDate);
        return toAjax(gwCompanyDetailService.insertGwCompanyDetail(gwCompanyDetail));
    }

    @ApiOperation("批量新增公司明细")
    @PreAuthorize("@ss.hasPermi('business:company_detail:add')")
    @Log(title = "公司明细", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<GwCompanyDetail> gwCompanyDetailList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(gwCompanyDetailList).forEach(gwCompanyDetail -> {
            gwCompanyDetail.setCreateBy(username);
            gwCompanyDetail.setCreateTime(nowDate);
            gwCompanyDetail.setUpdateBy(username);
            gwCompanyDetail.setUpdateTime(nowDate);
        });
        return toAjax(gwCompanyDetailService.insertGwCompanyDetailBatch(gwCompanyDetailList));
    }

    @ApiOperation("修改公司明细")
    @PreAuthorize("@ss.hasPermi('business:company_detail:edit')")
    @Log(title = "公司明细", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody GwCompanyDetail gwCompanyDetail) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        gwCompanyDetail.setUpdateBy(username);
        gwCompanyDetail.setUpdateTime(nowDate);
        return toAjax(gwCompanyDetailService.updateGwCompanyDetail(gwCompanyDetail));
    }

    @ApiOperation("批量修改公司明细")
    @PreAuthorize("@ss.hasPermi('business:company_detail:edit')")
    @Log(title = "公司明细", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<GwCompanyDetail> gwCompanyDetailList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(gwCompanyDetailList).forEach(gwCompanyDetail -> {
            gwCompanyDetail.setUpdateBy(username);
            gwCompanyDetail.setUpdateTime(nowDate);
        });
        return toAjax(gwCompanyDetailService.updateGwCompanyDetailBatch(gwCompanyDetailList));
    }

    @ApiOperation("删除公司明细")
    @PreAuthorize("@ss.hasPermi('business:company_detail:remove')")
    @Log(title = "公司明细", businessType = BusinessType.DELETE)
    @DeleteMapping("/{storageIds}")
    public AjaxResult remove(@PathVariable Long[] storageIds) {
        return toAjax(gwCompanyDetailService.deleteGwCompanyDetailByStorageIds(storageIds));
    }
}
