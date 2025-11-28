package com.ruoyi.business.project.controller;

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
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.constants.SpecialUser;
import com.ruoyi.utils.BelongUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import com.ruoyi.business.basic.domain.BsAgent;
import com.ruoyi.business.basic.domain.BsEndCustomer;
import com.ruoyi.business.basic.service.IBsAgentService;
import com.ruoyi.business.basic.service.IBsEndCustomerService;
import com.ruoyi.business.project.domain.BsCustomerConfiguration;
import com.ruoyi.business.project.service.IBsCustomerConfigurationService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.domain.entity.SysRole;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 组态管理Controller
 * 
 * @author hongru
 * @date 2025-04-04
 */
@Api(tags = "组态管理")
@RestController
@RequestMapping("/project/customer_configuration")
public class BsCustomerConfigurationController extends BaseController {
    @Resource
    private IBsCustomerConfigurationService bsCustomerConfigurationService;

    @Resource
    private BelongUtil belongUtil;

    @Resource
    private IBsEndCustomerService endCustomerService;

    @Resource
    private IBsAgentService agentService;

    /** 销售人员角色权限字符 */
    private static final String ROLE_SALES_PERSONNEL = "beiteng_sales_personnel";
    /** 渠道技术支持角色权限字符（同样视为销售人员） */
    private static final String ROLE_CHANNEL_TECHNICAL_SUPPORT = "beiteng_channel_technical_support";

    @ApiOperation("查询组态管理列表")
    @PreAuthorize("@ss.hasPermi('project:customer_configuration:list')")
    @GetMapping("/list")
    public TableDataInfo list(BsCustomerConfiguration bsCustomerConfiguration) {
        // 非管理员用户只能查看归属当前租户的组态配置
        if (SecurityUtils.getDeptId() != SpecialUser.ADMIN_ID) {
            BelongUtil.belongSet(bsCustomerConfiguration, belongUtil.getBelong());
        }
        // 销售人员/渠道技术支持角色：只能查看自己负责的终端客户/渠道伙伴的组态数据
        if (isSalesRole()) {
            bsCustomerConfiguration.setSalesUserId(SecurityUtils.getUserId());
        }
        startPage();
        List<BsCustomerConfiguration> list = bsCustomerConfigurationService.selectBsCustomerConfigurationList(bsCustomerConfiguration);
        return getDataTable(list);
    }

    @ApiOperation("导出组态管理列表")
    @PreAuthorize("@ss.hasPermi('project:customer_configuration:export')")
    @Log(title = "组态管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BsCustomerConfiguration bsCustomerConfiguration) {
        // 非管理员用户只能导出归属当前租户的组态配置
        if (SecurityUtils.getDeptId() != SpecialUser.ADMIN_ID) {
            BelongUtil.belongSet(bsCustomerConfiguration, belongUtil.getBelong());
        }
        // 销售人员/渠道技术支持角色：只能导出自己负责的终端客户/渠道伙伴的组态数据
        if (isSalesRole()) {
            bsCustomerConfiguration.setSalesUserId(SecurityUtils.getUserId());
        }
        List<BsCustomerConfiguration> list = bsCustomerConfigurationService.selectBsCustomerConfigurationList(bsCustomerConfiguration);
        ExcelUtil<BsCustomerConfiguration> util = new ExcelUtil<BsCustomerConfiguration>(BsCustomerConfiguration.class);
        util.exportExcel(response, list, "组态管理数据");
    }

    @ApiOperation("获取组态管理详细信息")
    @PreAuthorize("@ss.hasPermi('project:customer_configuration:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(bsCustomerConfigurationService.selectBsCustomerConfigurationById(id));
    }

    @ApiOperation("新增组态管理")
    @PreAuthorize("@ss.hasPermi('project:customer_configuration:add')")
    @Log(title = "组态管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BsCustomerConfiguration bsCustomerConfiguration) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsCustomerConfiguration.setCreateBy(username);
        bsCustomerConfiguration.setCreateTime(nowDate);
        bsCustomerConfiguration.setUpdateBy(username);
        bsCustomerConfiguration.setUpdateTime(nowDate);

        // 管理员:根据ID填充最新的名称;非管理员:自动设置当前租户信息
        if (SecurityUtils.getDeptId() == SpecialUser.ADMIN_ID) {
            fillTenantNames(bsCustomerConfiguration);
        } else {
            BelongUtil.belongSet(bsCustomerConfiguration, belongUtil.getBelong());
        }

        return toAjax(bsCustomerConfigurationService.insertBsCustomerConfiguration(bsCustomerConfiguration));
    }

    @ApiOperation("批量新增组态管理")
    @PreAuthorize("@ss.hasPermi('project:customer_configuration:add')")
    @Log(title = "组态管理", businessType = BusinessType.INSERT)
    @PostMapping("/batch")
    public AjaxResult addBatch(@RequestBody List<BsCustomerConfiguration> bsCustomerConfigurationList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        boolean isAdmin = SecurityUtils.getDeptId() == SpecialUser.ADMIN_ID;

        StreamUtil.of(bsCustomerConfigurationList).forEach(bsCustomerConfiguration -> {
            bsCustomerConfiguration.setCreateBy(username);
            bsCustomerConfiguration.setCreateTime(nowDate);
            bsCustomerConfiguration.setUpdateBy(username);
            bsCustomerConfiguration.setUpdateTime(nowDate);

            // 管理员:根据ID填充最新的名称;非管理员:自动设置当前租户信息
            if (isAdmin) {
                fillTenantNames(bsCustomerConfiguration);
            } else {
                BelongUtil.belongSet(bsCustomerConfiguration, belongUtil.getBelong());
            }
        });
        return toAjax(bsCustomerConfigurationService.insertBsCustomerConfigurationBatch(bsCustomerConfigurationList));
    }

    @ApiOperation("修改组态管理")
    @PreAuthorize("@ss.hasPermi('project:customer_configuration:edit')")
    @Log(title = "组态管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BsCustomerConfiguration bsCustomerConfiguration) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        bsCustomerConfiguration.setUpdateBy(username);
        bsCustomerConfiguration.setUpdateTime(nowDate);

        // 管理员:根据ID填充最新的名称;非管理员:自动设置当前租户信息
        if (SecurityUtils.getDeptId() == SpecialUser.ADMIN_ID) {
            fillTenantNames(bsCustomerConfiguration);
        } else {
            BelongUtil.belongSet(bsCustomerConfiguration, belongUtil.getBelong());
        }

        return toAjax(bsCustomerConfigurationService.updateBsCustomerConfiguration(bsCustomerConfiguration));
    }

    @ApiOperation("批量修改组态管理")
    @PreAuthorize("@ss.hasPermi('project:customer_configuration:edit')")
    @Log(title = "组态管理", businessType = BusinessType.UPDATE)
    @PutMapping("/batch")
    public AjaxResult editBatch(@RequestBody List<BsCustomerConfiguration> bsCustomerConfigurationList) {
        String username = getUsername();
        Date nowDate = DateUtils.getNowDate();
        boolean isAdmin = SecurityUtils.getDeptId() == SpecialUser.ADMIN_ID;

        StreamUtil.of(bsCustomerConfigurationList).forEach(bsCustomerConfiguration -> {
            bsCustomerConfiguration.setUpdateBy(username);
            bsCustomerConfiguration.setUpdateTime(nowDate);

            // 管理员:根据ID填充最新的名称;非管理员:自动设置当前租户信息
            if (isAdmin) {
                fillTenantNames(bsCustomerConfiguration);
            } else {
                BelongUtil.belongSet(bsCustomerConfiguration, belongUtil.getBelong());
            }
        });
        return toAjax(bsCustomerConfigurationService.updateBsCustomerConfigurationBatch(bsCustomerConfigurationList));
    }

    @ApiOperation("删除组态管理")
    @PreAuthorize("@ss.hasPermi('project:customer_configuration:remove')")
    @Log(title = "组态管理", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(bsCustomerConfigurationService.deleteBsCustomerConfigurationByIds(ids));
    }

    /**
     * 填充租户名称
     * 管理员提交时,根据customerId或agentId查询最新的名称并填充
     */
    private void fillTenantNames(BsCustomerConfiguration configuration) {
        // 如果提供了终端客户ID,查询并填充最新的客户名称
        if (configuration.getDeviceCustomerId() != null) {
            BsEndCustomer customer = endCustomerService.selectBsEndCustomerById(configuration.getDeviceCustomerId());
            if (customer != null) {
                configuration.setDeviceCustomerName(customer.getName());
            }
        }

        // 如果提供了代理商ID,查询并填充最新的代理商名称
        if (configuration.getAgentId() != null) {
            BsAgent agent = agentService.selectBsAgentById(configuration.getAgentId());
            if (agent != null) {
                configuration.setAgentName(agent.getName());
            }
        }
    }

    /**
     * 根据网关编码获取安卓大屏组态
     */
    @ApiOperation("根据网关编码获取安卓大屏组态")
    @GetMapping("/getByGatewayCode")
    public AjaxResult getByGatewayCode(String gatewayCode) {
        BsCustomerConfiguration config = bsCustomerConfigurationService.getByGatewayCode(gatewayCode);
        return AjaxResult.success(config);
    }

    /**
     * 判断当前用户是否为销售相关角色
     * 包括：销售人员、渠道技术支持
     * 注意：超级管理员不受销售人员过滤限制
     *
     * @return true-是销售相关角色，需要按销售人员过滤数据
     */
    private boolean isSalesRole() {
        // 超级管理员不受销售人员过滤限制
        if (SecurityUtils.isAdmin(SecurityUtils.getUserId())) {
            return false;
        }
        // 系统管理员（dept_id = ADMIN_ID）不受销售人员过滤限制
        if (SecurityUtils.getDeptId() != null && SecurityUtils.getDeptId().equals(SpecialUser.ADMIN_ID)) {
            return false;
        }
        // 检查用户角色列表中是否包含销售相关角色
        List<SysRole> roleList = SecurityUtils.getLoginUser().getUser().getRoles();
        if (roleList == null || roleList.isEmpty()) {
            return false;
        }
        return roleList.stream()
            .map(SysRole::getRoleKey)
            .anyMatch(roleKey -> ROLE_SALES_PERSONNEL.equals(roleKey) || ROLE_CHANNEL_TECHNICAL_SUPPORT.equals(roleKey));
    }
}
