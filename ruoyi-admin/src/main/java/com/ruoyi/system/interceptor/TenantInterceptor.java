package com.ruoyi.system.interceptor;

import com.google.common.collect.ImmutableMap;
import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.core.redis.RedisCache;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.framework.datasource.DynamicDataSourceContextHolder;
import com.ruoyi.system.domain.SysConfig;
import com.ruoyi.system.domain.Tenant;
import com.ruoyi.system.mapper.SysConfigMapper;
import com.ruoyi.system.service.ISysConfigService;
import com.ruoyi.system.service.ITenantService;
import com.ruoyi.system.utils.TenantDataSourceContextHolder;
import com.ruoyi.system.utils.TenantRoutingDataSource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.net.URLDecoder;
import java.util.*;

/**
 * 租户拦截器
 */
@Component
public class TenantInterceptor implements HandlerInterceptor {
    private static final Logger LOGGER = LoggerFactory.getLogger(TenantInterceptor.class);
    @Resource
    private ISysConfigService sysConfigService;
    @Resource
    private RedisCache redisCache;
    @Resource
    private ITenantService tenantService;
    @Resource(name = "dynamicDataSource")
    private TenantRoutingDataSource tenantRoutingDataSource;
    @Value("${spring.datasource.driverClassName}")
    private String driverClassName;


    private final Set<String> ignoreUrls = new HashSet<>(Arrays.asList(
            "/swagger-ui/index.html",
            "/v3/api-docs",
            "/error"
    ));

    private boolean isTenantEnable() {
        return Optional.ofNullable(sysConfigService.selectConfigByKey(Constants.TENANT_ENABLE_CONFIG_KEY))
                .map(Boolean::parseBoolean)
                .orElse(false);
    }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        TenantDataSourceContextHolder.useDefaultDataSource();
        if (!isTenantEnable()) {
            return true;
        }
        if (ignoreUrls.contains(request.getServletPath())) {
            return true;
        }
        String tenantName = URLDecoder.decode(request.getHeader(Constants.TENANT_HEADER));
        if (StringUtils.isEmpty(tenantName)) {
            throw new ServiceException("请求中缺少租户名称");
        }
        if (tenantRoutingDataSource.existDataSource(tenantName)) {
            TenantDataSourceContextHolder.setDataSourceKey(tenantName);
            return true;
        }
        Tenant tenant = redisCache.getCacheObject(tenantService.getTenantCacheKey(tenantName));
        if (tenant == null) {
            tenant = tenantService.selectTenantByName(tenantName);
        }
        if (tenant == null) {
            throw new ServiceException("租户不存在");
        } else {
            redisCache.setCacheObject(tenantName, tenant);
        }
        if (Optional.of(tenant).map(Tenant::getStatus).map(status -> !Constants.SYSTEM_STATUS_YES.equals(status)).orElse(true)) {
            throw new ServiceException("租户已禁用");
        }
        if (Optional.of(tenant).map(Tenant::getExpireDate).map(expireDate -> DateUtils.getNowDate().after(expireDate)).orElse(true)) {
            throw new ServiceException("租户已过期");
        }
        tenantRoutingDataSource.addDataSource(tenantName, ImmutableMap.of(
                "driverClassName", driverClassName,
                "url", tenant.getJdbcUrl(),
                "username", tenant.getJdbcUsername(),
                "password", tenant.getJdbcPassword()
        ));
        // 为了单次请求，多次连接数据库的情况，这里设置localThread，AbstractRoutingDataSource的方法去获取设置数据源
        TenantDataSourceContextHolder.setDataSourceKey(tenantName);
        return true;
    }


    @Override
    public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler, ModelAndView modelAndView) {
        // 请求结束删除localThread
        TenantDataSourceContextHolder.clearDataSourceKey();
    }
}
