package com.ruoyi.business.basic.controller;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import javax.servlet.http.HttpServletResponse;
import javax.annotation.Resource;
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
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.business.basic.domain.BsTenantApprovalOrder;
import com.ruoyi.business.basic.domain.BsTenantApprovalOrderProcess;
import com.ruoyi.business.basic.service.IBsTenantApprovalOrderService;
import com.ruoyi.constants.SpecialUser;
import com.ruoyi.utils.BelongUtil;

/**
 * 租户审批单Controller
 * 
 * @author hongru
 * @date 2025-01-14
 */
@Api(tags = "租户审批单")
@RestController
@RequestMapping("/basic/tenant_approval_order")
public class BsTenantApprovalOrderController extends BaseController {
    @Resource
    private IBsTenantApprovalOrderService bsTenantApprovalOrderService;
    
    @Resource
    private BelongUtil belongUtil;

    @ApiOperation("查询租户审批单列表")
    @PreAuthorize("@ss.hasPermi('basic:tenant_approval_order:list')")
    @GetMapping("/list")
    public TableDataInfo list(BsTenantApprovalOrder bsTenantApprovalOrder) {
        // 非系统管理员需要应用租户过滤
        if (SecurityUtils.getDeptId() != SpecialUser.ADMIN_ID) {
            BelongUtil.belongSet(bsTenantApprovalOrder, belongUtil.getBelong());

            // 判断是否是租户管理员
            boolean isTenantAdmin = isTenantAdmin();

            // 设置权限过滤参数
            bsTenantApprovalOrder.getParams().put("currentUserId", SecurityUtils.getUserId());
            bsTenantApprovalOrder.getParams().put("isTenantAdmin", isTenantAdmin);
        }
        startPage();
        List<BsTenantApprovalOrder> list = bsTenantApprovalOrderService.selectBsTenantApprovalOrderList(bsTenantApprovalOrder);

        // 如果用户没有价格查看权限，过滤价格信息
        // 注意：必须先获取分页信息，再进行stream转换，否则会丢失PageHelper的分页信息
        if (!hasViewPricePermission()) {
            // 先保存分页信息
            com.github.pagehelper.PageInfo<BsTenantApprovalOrder> pageInfo = new com.github.pagehelper.PageInfo<>(list);

            // 再进行数据转换
            List<BsTenantApprovalOrder> filteredList = list.stream()
                    .map(this::filterPriceInfo)
                    .collect(Collectors.toList());

            // 手动构建返回结果，使用保存的分页信息
            TableDataInfo dataTable = new TableDataInfo();
            dataTable.setCode(com.ruoyi.common.constant.HttpStatus.SUCCESS);
            dataTable.setMsg("查询成功");
            dataTable.setRows(filteredList);
            dataTable.setTotal(pageInfo.getTotal());

            return dataTable;
        }

        return getDataTable(list);
    }

    @ApiOperation("导出租户审批单列表")
    @PreAuthorize("@ss.hasPermi('basic:tenant_approval_order:export')")
    @Log(title = "租户审批单", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BsTenantApprovalOrder bsTenantApprovalOrder) {
        // 非系统管理员需要应用租户过滤
        if (SecurityUtils.getDeptId() != SpecialUser.ADMIN_ID) {
            BelongUtil.belongSet(bsTenantApprovalOrder, belongUtil.getBelong());

            // 判断是否是租户管理员
            boolean isTenantAdmin = isTenantAdmin();

            // 设置权限过滤参数
            bsTenantApprovalOrder.getParams().put("currentUserId", SecurityUtils.getUserId());
            bsTenantApprovalOrder.getParams().put("isTenantAdmin", isTenantAdmin);
        }
        List<BsTenantApprovalOrder> list = bsTenantApprovalOrderService.selectBsTenantApprovalOrderList(bsTenantApprovalOrder);
        ExcelUtil<BsTenantApprovalOrder> util = new ExcelUtil<BsTenantApprovalOrder>(BsTenantApprovalOrder.class);
        util.exportExcel(response, list, "租户审批单数据");
    }

    @ApiOperation("获取租户审批单详细信息")
    @PreAuthorize("@ss.hasPermi('basic:tenant_approval_order:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        BsTenantApprovalOrder order = bsTenantApprovalOrderService.selectBsTenantApprovalOrderById(id);

        // 如果用户没有价格查看权限，过滤价格信息
        if (!hasViewPricePermission()) {
            order = filterPriceInfo(order);
        }

        return success(order);
    }

    @ApiOperation("新增租户审批单")
    @PreAuthorize("@ss.hasPermi('basic:tenant_approval_order:add')")
    @Log(title = "租户审批单", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BsTenantApprovalOrder bsTenantApprovalOrder) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsTenantApprovalOrder.setCreateBy(username);
        bsTenantApprovalOrder.setCreateTime(nowDate);
        bsTenantApprovalOrder.setUpdateBy(username);
        bsTenantApprovalOrder.setUpdateTime(nowDate);
        // 设置租户信息
        BelongUtil.belongSet(bsTenantApprovalOrder, belongUtil.getBelong());

        // 如果用户没有价格查看权限，过滤价格信息
        if (!hasViewPricePermission()) {
            String filteredData = filterPriceByType(bsTenantApprovalOrder.getData(), bsTenantApprovalOrder.getApprovalType());
            bsTenantApprovalOrder.setData(filteredData);
        }

        // 审批单编号由Service层自动生成，前端传入的code值将被忽略
        return toAjax(bsTenantApprovalOrderService.insertBsTenantApprovalOrder(bsTenantApprovalOrder));
    }

    @ApiOperation("修改租户审批单")
    @PreAuthorize("@ss.hasPermi('basic:tenant_approval_order:edit')")
    @Log(title = "租户审批单", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BsTenantApprovalOrder bsTenantApprovalOrder) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsTenantApprovalOrder.setUpdateBy(username);
        bsTenantApprovalOrder.setUpdateTime(nowDate);
        // 设置租户信息
        BelongUtil.belongSet(bsTenantApprovalOrder, belongUtil.getBelong());
        return toAjax(bsTenantApprovalOrderService.updateBsTenantApprovalOrder(bsTenantApprovalOrder));
    }

    @ApiOperation("删除租户审批单")
    @PreAuthorize("@ss.hasPermi('basic:tenant_approval_order:remove')")
    @Log(title = "租户审批单", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(bsTenantApprovalOrderService.deleteBsTenantApprovalOrderByIds(ids));
    }

    @ApiOperation("查询当前用户待审批的租户审批单列表")
    @PreAuthorize("@ss.hasPermi('basic:tenant_approval_order:query')")
    @GetMapping("/pending")
    public TableDataInfo pendingList() {
        startPage();
        Long userId = SecurityUtils.getUserId();
        List<BsTenantApprovalOrder> list = bsTenantApprovalOrderService.selectPendingApprovalOrdersByUserId(userId);
        return getDataTable(list);
    }

    @ApiOperation("查询租户审批单流程列表")
    @PreAuthorize("@ss.hasPermi('basic:tenant_approval_order:query')")
    @GetMapping("/process/{approvalOrderId}")
    public AjaxResult getProcessList(@PathVariable("approvalOrderId") Long approvalOrderId) {
        List<BsTenantApprovalOrderProcess> list = bsTenantApprovalOrderService.selectBsTenantApprovalOrderProcessByOrderId(approvalOrderId);
        return success(list);
    }

    @ApiOperation("根据审批类型和数据ID查询审批单")
    @PreAuthorize("@ss.hasPermi('basic:tenant_approval_order:query')")
    @GetMapping("/type/{approvalType}/data/{beApprovalId}")
    public AjaxResult getByTypeAndDataId(@PathVariable("approvalType") String approvalType, 
                                        @PathVariable("beApprovalId") Long beApprovalId) {
        BsTenantApprovalOrder order = bsTenantApprovalOrderService.selectBsTenantApprovalOrderByTypeAndDataId(approvalType, beApprovalId);
        return success(order);
    }

    @ApiOperation("创建审批单")
    @PreAuthorize("@ss.hasPermi('basic:tenant_approval_order:add')")
    @Log(title = "租户审批单", businessType = BusinessType.INSERT)
    @PostMapping("/create")
    public AjaxResult createApprovalOrder(@RequestParam("approvalId") Long approvalId,
                                         @RequestParam("approvalType") String approvalType,
                                         @RequestParam("beApprovalId") Long beApprovalId,
                                         @RequestParam("content") String content,
                                         @RequestParam("data") String data,
                                         @RequestParam(value = "customerId", required = false) Long customerId,
                                         @RequestParam(value = "customerName", required = false) String customerName,
                                         @RequestParam(value = "agentId", required = false) Long agentId,
                                         @RequestParam(value = "agentName", required = false) String agentName) {
        try {
            // 如果用户没有价格查看权限，过滤价格信息
            String filteredData = data;
            if (!hasViewPricePermission()) {
                filteredData = filterPriceByType(data, approvalType);
            }

            int result = bsTenantApprovalOrderService.createApprovalOrder(approvalId, approvalType, beApprovalId,
                                                                         content, filteredData, customerId, customerName, agentId, agentName);
            return toAjax(result);
        } catch (Exception e) {
            return error("创建审批单失败：" + e.getMessage());
        }
    }

    @ApiOperation("审批通过")
    @PreAuthorize("@ss.hasPermi('basic:tenant_approval_order:approve')")
    @Log(title = "租户审批单", businessType = BusinessType.UPDATE)
    @PostMapping("/agree/{approvalOrderId}")
    public AjaxResult agree(@PathVariable("approvalOrderId") Long approvalOrderId) {
        try {
            int result = bsTenantApprovalOrderService.agree(approvalOrderId);
            return toAjax(result);
        } catch (Exception e) {
            return error("审批操作失败：" + e.getMessage());
        }
    }

    @ApiOperation("审批驳回")
    @PreAuthorize("@ss.hasPermi('basic:tenant_approval_order:approve')")
    @Log(title = "租户审批单", businessType = BusinessType.UPDATE)
    @PostMapping("/reject/{approvalOrderId}")
    public AjaxResult reject(@PathVariable("approvalOrderId") Long approvalOrderId) {
        try {
            int result = bsTenantApprovalOrderService.reject(approvalOrderId);
            return toAjax(result);
        } catch (Exception e) {
            return error("审批操作失败：" + e.getMessage());
        }
    }

    @ApiOperation("审批通过（带意见）")
    @PreAuthorize("@ss.hasPermi('basic:tenant_approval_order:approve')")
    @Log(title = "租户审批单", businessType = BusinessType.UPDATE)
    @PostMapping("/agree/{approvalOrderId}/opinion")
    public AjaxResult agreeWithOpinion(@PathVariable("approvalOrderId") Long approvalOrderId,
                                      @RequestParam("opinion") String opinion) {
        try {
            int result = bsTenantApprovalOrderService.agreeWithOpinion(approvalOrderId, opinion);
            return toAjax(result);
        } catch (Exception e) {
            return error("审批操作失败：" + e.getMessage());
        }
    }

    @ApiOperation("审批驳回（带意见）")
    @PreAuthorize("@ss.hasPermi('basic:tenant_approval_order:approve')")
    @Log(title = "租户审批单", businessType = BusinessType.UPDATE)
    @PostMapping("/reject/{approvalOrderId}/opinion")
    public AjaxResult rejectWithOpinion(@PathVariable("approvalOrderId") Long approvalOrderId,
                                       @RequestParam("opinion") String opinion) {
        try {
            int result = bsTenantApprovalOrderService.rejectWithOpinion(approvalOrderId, opinion);
            return toAjax(result);
        } catch (Exception e) {
            return error("审批操作失败：" + e.getMessage());
        }
    }

    @ApiOperation("生成租户审批单编号")
    @PreAuthorize("@ss.hasPermi('basic:tenant_approval_order:query')")
    @GetMapping("/generateCode")
    public AjaxResult generateCode() {
        String code = bsTenantApprovalOrderService.generateCode();
        return success(code);
    }

    @ApiOperation("根据审批类型获取可审批的数据列表")
    @PreAuthorize("@ss.hasPermi('basic:tenant_approval_order:list')")
    @GetMapping("/approvalData")
    public TableDataInfo getApprovalDataList(@RequestParam("approvalType") String approvalType,
                                           @RequestParam(value = "keyword", required = false) String keyword,
                                           @RequestParam(value = "pageNum", defaultValue = "1") Integer pageNum,
                                           @RequestParam(value = "pageSize", defaultValue = "10") Integer pageSize) {
        try {
            startPage();
            List<Map<String, Object>> dataList = bsTenantApprovalOrderService.getApprovalDataList(approvalType, keyword);
            return getDataTable(dataList);
        } catch (Exception e) {
            logger.error("获取审批数据列表失败", e);
            return getDataTable(new ArrayList<>());
        }
    }

    /**
     * 判断当前用户是否是租户管理员
     * 通过终端客户或代理商表中配置的userId字段判断
     *
     * @return true-是租户管理员, false-不是租户管理员
     */
    private boolean isTenantAdmin() {
        try {
            Long currentUserId = SecurityUtils.getUserId();
            if (currentUserId == null) {
                return false;
            }

            // 获取当前租户信息
            com.ruoyi.utils.Belong belong = belongUtil.getBelong();
            if (belong == null) {
                return false;
            }

            // 判断是终端客户还是代理商
            if (com.ruoyi.constants.BelongType.END_CUSTOMER.equals(belong.getBelongType())) {
                // 终端客户:判断当前用户ID是否等于终端客户的userId
                com.ruoyi.business.basic.domain.BsEndCustomer customer = belong.getEndCustomer();
                return customer != null && currentUserId.equals(customer.getUserId());
            } else if (com.ruoyi.constants.BelongType.AGENT.equals(belong.getBelongType())) {
                // 代理商:判断当前用户ID是否等于代理商的userId
                com.ruoyi.business.basic.domain.BsAgent agent = belong.getAgent();
                return agent != null && currentUserId.equals(agent.getUserId());
            }

            return false;
        } catch (Exception e) {
            logger.warn("判断租户管理员失败", e);
            return false;
        }
    }

    /**
     * 判断当前用户是否有价格查看权限
     *
     * @return true-有权限, false-无权限
     */
    private boolean hasViewPricePermission() {
        try {
            // 系统管理员默认有权限
            if (SecurityUtils.getDeptId() == SpecialUser.ADMIN_ID) {
                return true;
            }

            // 检查是否有价格查看权限
            return SecurityUtils.getLoginUser().getPermissions().contains("basic:tenant_approval_order:view_price");
        } catch (Exception e) {
            logger.warn("判断价格查看权限失败", e);
            return false;
        }
    }

    /**
     * 过滤审批单中的价格信息
     *
     * @param order 审批单对象
     * @return 过滤后的审批单对象
     */
    private BsTenantApprovalOrder filterPriceInfo(BsTenantApprovalOrder order) {
        if (order == null || order.getData() == null || order.getData().isEmpty()) {
            return order;
        }

        try {
            String data = order.getData();
            String approvalType = order.getApprovalType();

            // 根据审批类型过滤价格字段
            String filteredData = filterPriceByType(data, approvalType);
            order.setData(filteredData);

        } catch (Exception e) {
            logger.warn("过滤价格信息失败", e);
        }

        return order;
    }

    /**
     * 根据审批类型过滤价格字段
     *
     * @param data JSON数据
     * @param approvalType 审批类型
     * @return 过滤后的JSON数据
     */
    private String filterPriceByType(String data, String approvalType) {
        if (data == null || data.isEmpty()) {
            return data;
        }

        try {
            com.alibaba.fastjson2.JSONObject jsonObject = com.alibaba.fastjson2.JSON.parseObject(data);

            if ("production_record".equals(approvalType)) {
                // 产值记录：移除 marketPrice, totalValue, productionValue
                jsonObject.remove("marketPrice");
                jsonObject.remove("totalValue");
                jsonObject.remove("productionValue");

                // 处理子表数据
                if (jsonObject.containsKey("itemList")) {
                    com.alibaba.fastjson2.JSONArray itemList = jsonObject.getJSONArray("itemList");
                    if (itemList != null) {
                        for (int i = 0; i < itemList.size(); i++) {
                            com.alibaba.fastjson2.JSONObject item = itemList.getJSONObject(i);
                            item.remove("marketPrice");
                            item.remove("totalValue");
                        }
                    }
                }
            } else if ("material_cost".equals(approvalType)) {
                // 物料损耗：移除 price
                jsonObject.remove("price");
            }

            return jsonObject.toJSONString();
        } catch (Exception e) {
            // 如果不是JSON格式（如纯文本格式），直接返回原数据
            // 纯文本格式的data字段不包含敏感价格信息，或者由前端过滤
            logger.debug("data字段不是JSON格式，跳过过滤: {}", approvalType);
            return data;
        }
    }
}
