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
import com.ruoyi.business.basic.domain.CommonPartner;
import com.ruoyi.business.basic.service.ICommonPartnerService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 其他合作商Controller
 * 
 * @author hongru
 * @date 2025-03-02
 */
@Api(tags = "其他合作商")
@RestController
@RequestMapping("/business/other_partner")
public class CommonPartnerController extends BaseController {
    @Resource
    private ICommonPartnerService commonPartnerService;

    @ApiOperation("查询其他合作商列表")
    @PreAuthorize("@ss.hasPermi('business:other_partner:list')")
    @GetMapping("/list")
    public TableDataInfo list(CommonPartner commonPartner) {
        startPage();
        List<CommonPartner> list = commonPartnerService.selectCommonPartnerList(commonPartner);
        return getDataTable(list);
    }

    @ApiOperation("导出其他合作商列表")
    @PreAuthorize("@ss.hasPermi('business:other_partner:export')")
    @Log(title = "其他合作商", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, CommonPartner commonPartner) {
        List<CommonPartner> list = commonPartnerService.selectCommonPartnerList(commonPartner);
        ExcelUtil<CommonPartner> util = new ExcelUtil<CommonPartner>(CommonPartner.class);
        util.exportExcel(response, list, "其他合作商数据");
    }

    @ApiOperation("获取其他合作商详细信息")
    @PreAuthorize("@ss.hasPermi('business:other_partner:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(commonPartnerService.selectCommonPartnerById(id));
    }

    @ApiOperation("新增其他合作商")
    @PreAuthorize("@ss.hasPermi('business:other_partner:add')")
    @Log(title = "其他合作商", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody CommonPartner commonPartner) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        commonPartner.setCreateBy(username);
        commonPartner.setCreateTime(nowDate);
        commonPartner.setUpdateBy(username);
        commonPartner.setUpdateTime(nowDate);
        return toAjax(commonPartnerService.insertCommonPartner(commonPartner));
    }

    @ApiOperation("批量新增其他合作商")
    @PreAuthorize("@ss.hasPermi('business:other_partner:add')")
    @Log(title = "其他合作商", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<CommonPartner> commonPartnerList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(commonPartnerList).forEach(commonPartner -> {
            commonPartner.setCreateBy(username);
            commonPartner.setCreateTime(nowDate);
            commonPartner.setUpdateBy(username);
            commonPartner.setUpdateTime(nowDate);
        });
        return toAjax(commonPartnerService.insertCommonPartnerBatch(commonPartnerList));
    }

    @ApiOperation("修改其他合作商")
    @PreAuthorize("@ss.hasPermi('business:other_partner:edit')")
    @Log(title = "其他合作商", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody CommonPartner commonPartner) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        commonPartner.setUpdateBy(username);
        commonPartner.setUpdateTime(nowDate);
        return toAjax(commonPartnerService.updateCommonPartner(commonPartner));
    }

    @ApiOperation("批量修改其他合作商")
    @PreAuthorize("@ss.hasPermi('business:other_partner:edit')")
    @Log(title = "其他合作商", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<CommonPartner> commonPartnerList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(commonPartnerList).forEach(commonPartner -> {
            commonPartner.setUpdateBy(username);
            commonPartner.setUpdateTime(nowDate);
        });
        return toAjax(commonPartnerService.updateCommonPartnerBatch(commonPartnerList));
    }

    @ApiOperation("删除其他合作商")
    @PreAuthorize("@ss.hasPermi('business:other_partner:remove')")
    @Log(title = "其他合作商", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(commonPartnerService.deleteCommonPartnerByIds(ids));
    }
}
