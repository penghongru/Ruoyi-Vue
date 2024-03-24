package com.ruoyi.business.controller;

import com.alibaba.fastjson2.JSONObject;
import com.alibaba.fastjson2.TypeReference;
import com.ruoyi.business.config.FeeTemplateConfig;
import com.ruoyi.business.domain.StorageOrder;
import com.ruoyi.business.domain.request.body.StorageOrderWrapper;
import com.ruoyi.business.service.IStorageOrderService;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.utils.poi.ExcelUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * 入库单Controller
 *
 * @author hongru
 * @date 2024-03-14
 */
@Api(tags = "入库单")
@RestController
@RequestMapping("/business/storage_order")
public class StorageOrderController extends BaseController {
    @Resource
    private IStorageOrderService storageOrderService;

    @ApiOperation("获取入库单费用模版")
    @GetMapping("/feeInfo/template")
    public AjaxResult getFeeInfoTemplate() {
        return AjaxResult.success(JSONObject.parseObject(FeeTemplateConfig.storageOrderTemplate(), new TypeReference<List<Map>>() {
        }));
    }

    @ApiOperation("获取入库单相关的采购单,该数据由入库单关联的集装箱信息中获取")
    @GetMapping("/purchase/{storageOrderId}")
    public AjaxResult getPurchase(@PathVariable("storageOrderId") Long storageOrderId) {
        return AjaxResult.success(storageOrderService.selectPurchaseOrderByStorageOrderId(storageOrderId));
    }

    @ApiOperation("添加入库单关联的集装箱")
    @PostMapping("/container/add/{storageOrderId}/{containerIds}")
    public AjaxResult addContainer(@PathVariable("storageOrderId") Long storageOrderId, @PathVariable("containerIds") String containerIds) {
        return AjaxResult.success(storageOrderService.addContainer(storageOrderId, containerIds));
    }

    @ApiOperation("删除入库单关联的集装箱")
    @PostMapping("/container/delete/{storageOrderId}/{containerIds}")
    public AjaxResult deleteContainer(@PathVariable("storageOrderId") Long storageOrderId, @PathVariable("containerIds") String containerIds) {
        return AjaxResult.success(storageOrderService.deleteContainer(storageOrderId, containerIds));
    }

    /**
     * 查询入库单列表
     */
    @PreAuthorize("@ss.hasPermi('business:storage_order:list')")
    @GetMapping("/list")
    public TableDataInfo list(StorageOrder storageOrder) {
        startPage();
        List<StorageOrder> list = storageOrderService.selectStorageOrderList(storageOrder);
        return getDataTable(list);
    }

    @ApiOperation("导出入库单列表")
    @PreAuthorize("@ss.hasPermi('business:storage_order:export')")
    @Log(title = "入库单", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, StorageOrder storageOrder) {
        List<StorageOrder> list = storageOrderService.selectStorageOrderList(storageOrder);
        ExcelUtil<StorageOrder> util = new ExcelUtil<>(StorageOrder.class);
        util.exportExcel(response, list, "入库单数据");
    }

    @ApiOperation("获取入库单详细信息")
    @PreAuthorize("@ss.hasPermi('business:storage_order:query')")
    @GetMapping(value = "/{storageOrderId}")
    public AjaxResult getInfo(@PathVariable("storageOrderId") Long storageOrderId) {
        return success(storageOrderService.selectStorageOrderByStorageOrderId(storageOrderId));
    }

    @ApiOperation("新增入库单")
    @PreAuthorize("@ss.hasPermi('business:storage_order:add')")
    @Log(title = "入库单", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody StorageOrderWrapper storageOrder) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        storageOrder.setCreateBy(username);
        storageOrder.setCreateTime(nowDate);
        storageOrder.setUpdateBy(username);
        storageOrder.setUpdateTime(nowDate);
        return toAjax(storageOrderService.insertStorageOrder(storageOrder));
    }

    @ApiOperation("批量新增入库单")
    @PreAuthorize("@ss.hasPermi('business:storage_order:add')")
    @Log(title = "入库单", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<StorageOrderWrapper> storageOrderList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(storageOrderList).forEach(storageOrder -> {
            storageOrder.setCreateBy(username);
            storageOrder.setCreateTime(nowDate);
            storageOrder.setUpdateBy(username);
            storageOrder.setUpdateTime(nowDate);
        });
        return toAjax(storageOrderService.insertStorageOrderBatch(storageOrderList));
    }

    @ApiOperation("修改入库单")
    @PreAuthorize("@ss.hasPermi('business:storage_order:edit')")
    @Log(title = "入库单", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody StorageOrderWrapper storageOrder) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        storageOrder.setUpdateBy(username);
        storageOrder.setUpdateTime(nowDate);
        return toAjax(storageOrderService.updateStorageOrder(storageOrder));
    }

    @ApiOperation("批量修改入库单")
    @PreAuthorize("@ss.hasPermi('business:storage_order:edit')")
    @Log(title = "入库单", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<StorageOrderWrapper> storageOrderList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(storageOrderList).forEach(storageOrder -> {
            storageOrder.setUpdateBy(username);
            storageOrder.setUpdateTime(nowDate);
        });
        return toAjax(storageOrderService.updateStorageOrderBatch(storageOrderList));
    }

    @ApiOperation("删除入库单")
    @PreAuthorize("@ss.hasPermi('business:storage_order:remove')")
    @Log(title = "入库单", businessType = BusinessType.DELETE)
    @DeleteMapping("/{storageOrderIds}")
    public AjaxResult remove(@PathVariable Long[] storageOrderIds) {
        return toAjax(storageOrderService.deleteStorageOrderByStorageOrderIds(storageOrderIds));
    }
}
