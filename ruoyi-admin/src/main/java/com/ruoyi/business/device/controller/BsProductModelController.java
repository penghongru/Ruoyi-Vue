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
import com.ruoyi.business.device.domain.BsProductModel;
import com.ruoyi.business.device.service.IBsProductModelService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 产品型号Controller
 * 
 * @author hongru
 * @date 2025-02-18
 */
@Api(tags = "产品型号")
@RestController
@RequestMapping("/business/product_model")
public class BsProductModelController extends BaseController {
    @Resource
    private IBsProductModelService bsProductModelService;

    @ApiOperation("查询产品型号列表")
    @PreAuthorize("@ss.hasPermi('business:product_model:list')")
    @GetMapping("/list")
    public TableDataInfo list(BsProductModel bsProductModel) {
        startPage();
        List<BsProductModel> list = bsProductModelService.selectBsProductModelList(bsProductModel);
        return getDataTable(list);
    }

    @ApiOperation("导出产品型号列表")
    @PreAuthorize("@ss.hasPermi('business:product_model:export')")
    @Log(title = "产品型号", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BsProductModel bsProductModel) {
        List<BsProductModel> list = bsProductModelService.selectBsProductModelList(bsProductModel);
        ExcelUtil<BsProductModel> util = new ExcelUtil<BsProductModel>(BsProductModel.class);
        util.exportExcel(response, list, "产品型号数据");
    }

    @ApiOperation("获取产品型号详细信息")
    @PreAuthorize("@ss.hasPermi('business:product_model:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(bsProductModelService.selectBsProductModelById(id));
    }

    @ApiOperation("新增产品型号")
    @PreAuthorize("@ss.hasPermi('business:product_model:add')")
    @Log(title = "产品型号", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BsProductModel bsProductModel) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsProductModel.setCreateBy(username);
        bsProductModel.setCreateTime(nowDate);
        bsProductModel.setUpdateBy(username);
        bsProductModel.setUpdateTime(nowDate);
        return toAjax(bsProductModelService.insertBsProductModel(bsProductModel));
    }

    @ApiOperation("批量新增产品型号")
    @PreAuthorize("@ss.hasPermi('business:product_model:add')")
    @Log(title = "产品型号", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<BsProductModel> bsProductModelList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(bsProductModelList).forEach(bsProductModel -> {
            bsProductModel.setCreateBy(username);
            bsProductModel.setCreateTime(nowDate);
            bsProductModel.setUpdateBy(username);
            bsProductModel.setUpdateTime(nowDate);
        });
        return toAjax(bsProductModelService.insertBsProductModelBatch(bsProductModelList));
    }

    @ApiOperation("修改产品型号")
    @PreAuthorize("@ss.hasPermi('business:product_model:edit')")
    @Log(title = "产品型号", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BsProductModel bsProductModel) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsProductModel.setUpdateBy(username);
        bsProductModel.setUpdateTime(nowDate);
        return toAjax(bsProductModelService.updateBsProductModel(bsProductModel));
    }

    @ApiOperation("批量修改产品型号")
    @PreAuthorize("@ss.hasPermi('business:product_model:edit')")
    @Log(title = "产品型号", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<BsProductModel> bsProductModelList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(bsProductModelList).forEach(bsProductModel -> {
            bsProductModel.setUpdateBy(username);
            bsProductModel.setUpdateTime(nowDate);
        });
        return toAjax(bsProductModelService.updateBsProductModelBatch(bsProductModelList));
    }

    @ApiOperation("删除产品型号")
    @PreAuthorize("@ss.hasPermi('business:product_model:remove')")
    @Log(title = "产品型号", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(bsProductModelService.deleteBsProductModelByIds(ids));
    }
}
