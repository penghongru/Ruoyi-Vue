package com.ruoyi.order.controller;

import java.util.Date;
import java.util.List;
import java.util.Map;
import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.expression.Expression;
import org.springframework.expression.ExpressionParser;
import org.springframework.expression.spel.standard.SpelExpressionParser;
import org.springframework.expression.spel.support.StandardEvaluationContext;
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
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.StreamUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import com.ruoyi.order.domain.Order;
import com.ruoyi.order.domain.wrapper.OrderWrapper;
import com.ruoyi.order.service.IOrderService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 订单管理Controller
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-14
 */
@Api(tags = "订单管理")
@RestController
@RequestMapping("/order/order")
public class OrderController extends BaseController {
    private static final Logger logger = LoggerFactory.getLogger(OrderController.class);

    @Resource
    private IOrderService orderService;

    @ApiOperation("检查编码是否重复")
    @PreAuthorize("@ss.hasPermi('order:order:query')")
    @GetMapping("/code/check/{code}")
    public AjaxResult checkCodeUnique(@PathVariable("code") String code) {
        return AjaxResult.success(orderService.checkCodeUnique(code));
    }

    @ApiOperation("查询订单管理列表")
    @PreAuthorize("@ss.hasPermi('order:order:list')")
    @GetMapping("/list")
    public TableDataInfo list(Order order) {
        startPage();
        List<Order> list = orderService.selectOrderList(order);
        return getDataTable(list);
    }

    @ApiOperation("查询订单管理列表,含包装数据")
    @PreAuthorize("@ss.hasPermi('order:order:list')")
    @GetMapping("/list/wrapper")
    public TableDataInfo listWrapper(Order order) {
        startPage();
        List<Order> list = orderService.selectOrderList(order);
        return getDataTableWrapper(list, orderService::wrapper);
    }

    @ApiOperation("导出订单管理列表")
    @PreAuthorize("@ss.hasPermi('order:order:export')")
    @Log(title = "订单管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Order order) {
        List<Order> list = orderService.selectOrderList(order);
        ExcelUtil<Order> util = new ExcelUtil<Order>(Order.class);
        util.exportExcel(response, list, "订单管理数据");
    }

    @ApiOperation("获取订单管理详细信息")
    @PreAuthorize("@ss.hasPermi('order:order:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(orderService.selectOrderById(id));
    }

    @ApiOperation("新增订单管理")
    @PreAuthorize("@ss.hasPermi('order:order:add')")
    @Log(title = "订单管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody OrderWrapper order) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        order.setCreateBy(username);
        order.setCreateTime(nowDate);
        order.setUpdateBy(username);
        order.setUpdateTime(nowDate);
        return toAjax(orderService.insertOrder(order));
    }

    @ApiOperation("批量新增订单管理")
    @PreAuthorize("@ss.hasPermi('order:order:add')")
    @Log(title = "订单管理", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<OrderWrapper> orderList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(orderList).forEach(order -> {
            order.setCreateBy(username);
            order.setCreateTime(nowDate);
            order.setUpdateBy(username);
            order.setUpdateTime(nowDate);
        });
        return toAjax(orderService.insertOrderBatch(orderList));
    }

    @ApiOperation("修改订单管理")
    @PreAuthorize("@ss.hasPermi('order:order:edit')")
    @Log(title = "订单管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody OrderWrapper order) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        order.setUpdateBy(username);
        order.setUpdateTime(nowDate);
        return toAjax(orderService.updateOrder(order));
    }

    @ApiOperation("修改订单管理,不包含子表")
    @PreAuthorize("@ss.hasPermi('order:order:edit')")
    @Log(title = "订单管理", businessType = BusinessType.UPDATE)
    @PutMapping("/origin")
    public AjaxResult editOrigin(@RequestBody OrderWrapper order) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        order.setUpdateBy(username);
        order.setUpdateTime(nowDate);
        return toAjax(orderService.updateOrderOrigin(order));
    }

    @ApiOperation("批量修改订单管理")
    @PreAuthorize("@ss.hasPermi('order:order:edit')")
    @Log(title = "订单管理", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<OrderWrapper> orderList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        StreamUtil.of(orderList).forEach(order -> {
            order.setUpdateBy(username);
            order.setUpdateTime(nowDate);
        });
        return toAjax(orderService.updateOrderBatch(orderList));
    }

    @ApiOperation("删除订单管理 - (逻辑删除)")
    @PreAuthorize("@ss.hasPermi('order:order:remove')")
    @Log(title = "订单管理 - (逻辑删除)", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(orderService.deleteOrderByIds(ids));
    }

    @ApiOperation("删除订单管理 - (物理删除)")
    @PreAuthorize("@ss.hasPermi('order:order:remove')")
    @Log(title = "订单管理 - (物理删除)", businessType = BusinessType.DELETE)
    @DeleteMapping("/real/{ids}")
    public AjaxResult removeReal(@PathVariable Long[] ids) {
        return toAjax(orderService.deleteOrderByIdsReal(ids));
    }

    /**
     * 计算订单产品价格
     */
    @ApiOperation("计算订单产品价格")
    @PostMapping("/product/price/calculate")
    public AjaxResult calculateProductPrice(@RequestBody Map<String, Object> requestData) {
        try {
            String formula = (String) requestData.get("formula");
            @SuppressWarnings("unchecked")
            Map<String, Object> params = (Map<String, Object>) requestData.get("params");
            
            if (StringUtils.isEmpty(formula) || params == null) {
                return AjaxResult.error("公式或参数不能为空");
            }
            
            // 使用Spring表达式语言(SpEL)计算公式
            ExpressionParser parser = new SpelExpressionParser();
            StandardEvaluationContext context = new StandardEvaluationContext();
            
            // 将参数添加到表达式上下文
            for (Map.Entry<String, Object> entry : params.entrySet()) {
                context.setVariable(entry.getKey(), entry.getValue());
            }
            
            // 预处理公式，替换变量名为SpEL格式
            String spelFormula = formula;
            for (String key : params.keySet()) {
                spelFormula = spelFormula.replace(key, "#" + key);
            }
            
            // 解析和计算表达式
            Expression expression = parser.parseExpression(spelFormula);
            Object result = expression.getValue(context);
            
            logger.info("订单产品价格计算成功，公式：{}，结果：{}", formula, result);
            return AjaxResult.success(result);
        } catch (Exception e) {
            logger.error("计算产品价格失败", e);
            return AjaxResult.error("计算价格失败: " + e.getMessage());
        }
    }
}
