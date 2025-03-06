package com.ruoyi.transport.controller;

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
import com.ruoyi.transport.domain.SeaTransportProduct;
import com.ruoyi.transport.service.ISeaTransportProductService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 海运单商品Controller
 * 
 * @author hongru
 * @date 2025-03-07
 */
@Api(tags = "海运单商品")
@RestController
@RequestMapping("/transport/sea_transport_product")
public class SeaTransportProductController extends BaseController {
    @Resource
    private ISeaTransportProductService seaTransportProductService;

    @ApiOperation("查询海运单商品列表")
    @PreAuthorize("@ss.hasPermi('transport:sea_transport_product:list')")
    @GetMapping("/list")
    public TableDataInfo list(SeaTransportProduct seaTransportProduct) {
        startPage();
        List<SeaTransportProduct> list = seaTransportProductService.selectSeaTransportProductList(seaTransportProduct);
        return getDataTable(list);
    }

    @ApiOperation("导出海运单商品列表")
    @PreAuthorize("@ss.hasPermi('transport:sea_transport_product:export')")
    @Log(title = "海运单商品", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, SeaTransportProduct seaTransportProduct) {
        List<SeaTransportProduct> list = seaTransportProductService.selectSeaTransportProductList(seaTransportProduct);
        ExcelUtil<SeaTransportProduct> util = new ExcelUtil<SeaTransportProduct>(SeaTransportProduct.class);
        util.exportExcel(response, list, "海运单商品数据");
    }

    @ApiOperation("获取海运单商品详细信息")
    @PreAuthorize("@ss.hasPermi('transport:sea_transport_product:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(seaTransportProductService.selectSeaTransportProductById(id));
    }

    @ApiOperation("新增海运单商品")
    @PreAuthorize("@ss.hasPermi('transport:sea_transport_product:add')")
    @Log(title = "海运单商品", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody SeaTransportProduct seaTransportProduct) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        seaTransportProduct.setCreateBy(username);
        seaTransportProduct.setCreateTime(nowDate);
        seaTransportProduct.setUpdateBy(username);
        seaTransportProduct.setUpdateTime(nowDate);
        return toAjax(seaTransportProductService.insertSeaTransportProduct(seaTransportProduct));
    }

    @ApiOperation("批量新增海运单商品")
    @PreAuthorize("@ss.hasPermi('transport:sea_transport_product:add')")
    @Log(title = "海运单商品", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<SeaTransportProduct> seaTransportProductList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(seaTransportProductList).forEach(seaTransportProduct -> {
            seaTransportProduct.setCreateBy(username);
            seaTransportProduct.setCreateTime(nowDate);
            seaTransportProduct.setUpdateBy(username);
            seaTransportProduct.setUpdateTime(nowDate);
        });
        return toAjax(seaTransportProductService.insertSeaTransportProductBatch(seaTransportProductList));
    }

    @ApiOperation("修改海运单商品")
    @PreAuthorize("@ss.hasPermi('transport:sea_transport_product:edit')")
    @Log(title = "海运单商品", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody SeaTransportProduct seaTransportProduct) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        seaTransportProduct.setUpdateBy(username);
        seaTransportProduct.setUpdateTime(nowDate);
        return toAjax(seaTransportProductService.updateSeaTransportProduct(seaTransportProduct));
    }

    @ApiOperation("批量修改海运单商品")
    @PreAuthorize("@ss.hasPermi('transport:sea_transport_product:edit')")
    @Log(title = "海运单商品", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<SeaTransportProduct> seaTransportProductList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(seaTransportProductList).forEach(seaTransportProduct -> {
            seaTransportProduct.setUpdateBy(username);
            seaTransportProduct.setUpdateTime(nowDate);
        });
        return toAjax(seaTransportProductService.updateSeaTransportProductBatch(seaTransportProductList));
    }

    @ApiOperation("删除海运单商品")
    @PreAuthorize("@ss.hasPermi('transport:sea_transport_product:remove')")
    @Log(title = "海运单商品", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(seaTransportProductService.deleteSeaTransportProductByIds(ids));
    }
}
