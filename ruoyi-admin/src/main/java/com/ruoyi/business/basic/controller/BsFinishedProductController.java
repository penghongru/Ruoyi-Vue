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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.utils.BelongUtil;
import com.ruoyi.utils.Belong;
import com.ruoyi.constants.BelongType;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import com.ruoyi.business.basic.domain.BsFinishedProduct;
import com.ruoyi.business.basic.service.IBsFinishedProductService;
import com.ruoyi.common.core.page.TableDataInfo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * 产成品库Controller
 * 
 * @author hongru
 * @date 2025-08-09
 */
@Api(tags = "产成品库")
@RestController
@RequestMapping("/basic/finished_product")
public class BsFinishedProductController extends BaseController {
    private static final Logger logger = LoggerFactory.getLogger(BsFinishedProductController.class);

    @Resource
    private IBsFinishedProductService bsFinishedProductService;
    @Resource
    private BelongUtil belongUtil;

    @ApiOperation("查询产成品库列表")
    @PreAuthorize("@ss.hasPermi('basic:finished_product:list')")
    @GetMapping("/list")
    public TableDataInfo list(BsFinishedProduct bsFinishedProduct) {
        BelongUtil.belongSet(bsFinishedProduct, belongUtil.getBelong());
        startPage();
        List<BsFinishedProduct> list = bsFinishedProductService.selectBsFinishedProductList(bsFinishedProduct);
        return getDataTable(list);
    }

    @ApiOperation("导出产成品库列表")
    @PreAuthorize("@ss.hasPermi('basic:finished_product:export')")
    @Log(title = "产成品库", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BsFinishedProduct bsFinishedProduct) {
        BelongUtil.belongSet(bsFinishedProduct, belongUtil.getBelong());
        List<BsFinishedProduct> list = bsFinishedProductService.selectBsFinishedProductList(bsFinishedProduct);
        ExcelUtil<BsFinishedProduct> util = new ExcelUtil<BsFinishedProduct>(BsFinishedProduct.class);
        util.exportExcel(response, list, "产成品库数据");
    }

    @ApiOperation("获取产成品库详细信息")
    @PreAuthorize("@ss.hasPermi('basic:finished_product:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(bsFinishedProductService.selectBsFinishedProductById(id));
    }

    @ApiOperation("根据编号获取产成品库详细信息")
    @PreAuthorize("@ss.hasPermi('basic:finished_product:query')")
    @GetMapping(value = "/code/{code}")
    public AjaxResult getInfoByCode(@PathVariable("code") String code) {
        return success(bsFinishedProductService.selectBsFinishedProductByCode(code));
    }

    @ApiOperation("新增产成品库")
    @PreAuthorize("@ss.hasPermi('basic:finished_product:add')")
    @Log(title = "产成品库", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BsFinishedProduct bsFinishedProduct) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsFinishedProduct.setCreateBy(username);
        bsFinishedProduct.setCreateTime(nowDate);
        bsFinishedProduct.setUpdateBy(username);
        bsFinishedProduct.setUpdateTime(nowDate);
        BelongUtil.belongSet(bsFinishedProduct, belongUtil.getBelong());
        return toAjax(bsFinishedProductService.insertBsFinishedProduct(bsFinishedProduct));
    }

    @ApiOperation("修改产成品库")
    @PreAuthorize("@ss.hasPermi('basic:finished_product:edit')")
    @Log(title = "产成品库", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BsFinishedProduct bsFinishedProduct) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsFinishedProduct.setUpdateBy(username);
        bsFinishedProduct.setUpdateTime(nowDate);
        BelongUtil.belongSet(bsFinishedProduct, belongUtil.getBelong());
        return toAjax(bsFinishedProductService.updateBsFinishedProduct(bsFinishedProduct));
    }

    @ApiOperation("删除产成品库")
    @PreAuthorize("@ss.hasPermi('basic:finished_product:remove')")
    @Log(title = "产成品库", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(bsFinishedProductService.deleteBsFinishedProductByIds(ids));
    }

    @ApiOperation("检查产成品编号是否存在")
    @PreAuthorize("@ss.hasPermi('basic:finished_product:query')")
    @GetMapping("/checkCode/{code}")
    public AjaxResult checkCode(@PathVariable("code") String code) {
        boolean exists = bsFinishedProductService.checkCodeExists(code);
        return success(exists);
    }

    @ApiOperation("根据客户ID查询产成品列表")
    @PreAuthorize("@ss.hasPermi('basic:finished_product:list')")
    @GetMapping("/customer/{customerId}")
    public AjaxResult listByCustomerId(@PathVariable("customerId") Long customerId) {
        // 验证客户ID是否属于当前用户归属
        Belong belong = belongUtil.getBelong();
        if (belong != null && BelongType.END_CUSTOMER.equals(belong.getBelongType())) {
            if (!customerId.equals(belong.getEndCustomer().getId())) {
                return error("无权访问该客户的产成品数据");
            }
        }
        List<BsFinishedProduct> list = bsFinishedProductService.selectBsFinishedProductByCustomerId(customerId);
        return success(list);
    }

    @ApiOperation("根据代理商ID查询产成品列表")
    @PreAuthorize("@ss.hasPermi('basic:finished_product:list')")
    @GetMapping("/agent/{agentId}")
    public AjaxResult listByAgentId(@PathVariable("agentId") Long agentId) {
        // 验证代理商ID是否属于当前用户归属
        Belong belong = belongUtil.getBelong();
        if (belong != null && BelongType.AGENT.equals(belong.getBelongType())) {
            if (!agentId.equals(belong.getAgent().getId())) {
                return error("无权访问该代理商的产成品数据");
            }
        }
        List<BsFinishedProduct> list = bsFinishedProductService.selectBsFinishedProductByAgentId(agentId);
        return success(list);
    }

    @ApiOperation("获取产成品库导入模板")
    @PostMapping("/importTemplate")
    public void importTemplate(HttpServletResponse response) {
        ExcelUtil<BsFinishedProduct> util = new ExcelUtil<BsFinishedProduct>(BsFinishedProduct.class);
        util.importTemplateExcel(response, "产成品库数据");
    }

    @Log(title = "产成品库", businessType = BusinessType.IMPORT)
    @PreAuthorize("@ss.hasPermi('basic:finished_product:import')")
    @PostMapping("/importData")
    public AjaxResult importDataBatch(MultipartFile file, @RequestParam(value = "updateSupport", defaultValue = "false") String updateSupport) throws Exception {
        ExcelUtil<BsFinishedProduct> util = new ExcelUtil<BsFinishedProduct>(BsFinishedProduct.class);
        List<BsFinishedProduct> finishedProductList = util.importExcel(file.getInputStream());

        // 验证导入数据不为空
        if (finishedProductList == null || finishedProductList.isEmpty()) {
            return error("导入文件为空或格式不正确");
        }

        try {
            // 处理updateSupport参数，支持多种格式
            Boolean isUpdateSupport = parseUpdateSupport(updateSupport);
            logger.info("导入产成品库 - updateSupport原始值: {}, 解析后值: {}", updateSupport, isUpdateSupport);
            String message = bsFinishedProductService.importFinishedProductBatch(finishedProductList, isUpdateSupport);
            return success(message);
        } catch (Exception e) {
            return error("导入失败：" + e.getMessage());
        }
    }

    /**
     * 解析updateSupport参数
     * 支持: true/false, 1/0, "true"/"false", "1"/"0"
     */
    private Boolean parseUpdateSupport(String updateSupport) {
        if (updateSupport == null || updateSupport.trim().isEmpty()) {
            return false;
        }

        String value = updateSupport.trim().toLowerCase();
        return "true".equals(value) || "1".equals(value);
    }
}
