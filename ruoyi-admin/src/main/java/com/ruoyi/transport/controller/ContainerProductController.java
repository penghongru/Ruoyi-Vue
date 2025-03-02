package com.ruoyi.transport.controller;

import java.util.Date;
import java.util.List;
import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;

import com.ruoyi.transport.domain.ContainerProduct;
import com.ruoyi.transport.service.IContainerProductService;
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
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 集装箱商品Controller
 * 
 * @author hongru
 * @date 2025-03-02
 */
@Api(tags = "集装箱商品")
@RestController
@RequestMapping("/business/container_product")
public class ContainerProductController extends BaseController {
    @Resource
    private IContainerProductService containerProductService;

    @ApiOperation("查询集装箱商品列表")
    @PreAuthorize("@ss.hasPermi('business:container_product:list')")
    @GetMapping("/list")
    public TableDataInfo list(ContainerProduct containerProduct) {
        startPage();
        List<ContainerProduct> list = containerProductService.selectContainerProductList(containerProduct);
        return getDataTable(list);
    }

    @ApiOperation("导出集装箱商品列表")
    @PreAuthorize("@ss.hasPermi('business:container_product:export')")
    @Log(title = "集装箱商品", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ContainerProduct containerProduct) {
        List<ContainerProduct> list = containerProductService.selectContainerProductList(containerProduct);
        ExcelUtil<ContainerProduct> util = new ExcelUtil<ContainerProduct>(ContainerProduct.class);
        util.exportExcel(response, list, "集装箱商品数据");
    }

    @ApiOperation("获取集装箱商品详细信息")
    @PreAuthorize("@ss.hasPermi('business:container_product:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(containerProductService.selectContainerProductById(id));
    }

    @ApiOperation("新增集装箱商品")
    @PreAuthorize("@ss.hasPermi('business:container_product:add')")
    @Log(title = "集装箱商品", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ContainerProduct containerProduct) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        containerProduct.setCreateBy(username);
        containerProduct.setCreateTime(nowDate);
        containerProduct.setUpdateBy(username);
        containerProduct.setUpdateTime(nowDate);
        return toAjax(containerProductService.insertContainerProduct(containerProduct));
    }

    @ApiOperation("批量新增集装箱商品")
    @PreAuthorize("@ss.hasPermi('business:container_product:add')")
    @Log(title = "集装箱商品", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<ContainerProduct> containerProductList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(containerProductList).forEach(containerProduct -> {
            containerProduct.setCreateBy(username);
            containerProduct.setCreateTime(nowDate);
            containerProduct.setUpdateBy(username);
            containerProduct.setUpdateTime(nowDate);
        });
        return toAjax(containerProductService.insertContainerProductBatch(containerProductList));
    }

    @ApiOperation("修改集装箱商品")
    @PreAuthorize("@ss.hasPermi('business:container_product:edit')")
    @Log(title = "集装箱商品", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ContainerProduct containerProduct) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        containerProduct.setUpdateBy(username);
        containerProduct.setUpdateTime(nowDate);
        return toAjax(containerProductService.updateContainerProduct(containerProduct));
    }

    @ApiOperation("批量修改集装箱商品")
    @PreAuthorize("@ss.hasPermi('business:container_product:edit')")
    @Log(title = "集装箱商品", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<ContainerProduct> containerProductList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(containerProductList).forEach(containerProduct -> {
            containerProduct.setUpdateBy(username);
            containerProduct.setUpdateTime(nowDate);
        });
        return toAjax(containerProductService.updateContainerProductBatch(containerProductList));
    }

    @ApiOperation("删除集装箱商品")
    @PreAuthorize("@ss.hasPermi('business:container_product:remove')")
    @Log(title = "集装箱商品", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(containerProductService.deleteContainerProductByIds(ids));
    }
}
