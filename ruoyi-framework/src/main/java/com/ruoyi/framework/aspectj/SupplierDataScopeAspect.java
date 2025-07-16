package com.ruoyi.framework.aspectj;

import java.util.List;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import com.ruoyi.common.annotation.SupplierDataScope;
import com.ruoyi.common.core.domain.BaseEntity;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.SupplierUtils;
import com.ruoyi.system.mapper.SysUserSupplierMapper;

/**
 * 供应商数据过滤处理
 *
 * @author ruoyi
 */
@Aspect
@Component
public class SupplierDataScopeAspect {
    @Autowired
    private SysUserSupplierMapper userSupplierMapper;

    @Before("@annotation(controllerSupplierDataScope)")
    public void doBefore(JoinPoint point, SupplierDataScope controllerSupplierDataScope) throws Throwable {
        clearSupplierDataScope(point);
        handleSupplierDataScope(point, controllerSupplierDataScope);
    }

    protected void handleSupplierDataScope(final JoinPoint joinPoint, SupplierDataScope supplierDataScope) {
        // 获取当前的用户
        SysUser currentUser = SecurityUtils.getLoginUser().getUser();
        if (currentUser != null) {
            // 如果是管理员，则不过滤数据
            if (!SysUser.isAdmin(currentUser.getUserId()) && SupplierUtils.isSupplierUser(currentUser)) {
                supplierDataFilter(joinPoint, currentUser, supplierDataScope);
            }
        }
    }

    /**
     * 供应商数据范围过滤
     *
     * @param joinPoint         切点
     * @param user              用户
     * @param supplierDataScope 注解
     */
    public void supplierDataFilter(JoinPoint joinPoint, SysUser user, SupplierDataScope supplierDataScope) {
        StringBuilder sqlString = new StringBuilder();

        // 获取用户关联的供应商ID列表
        List<Long> supplierIds = userSupplierMapper.selectSupplierIdsByUserId(user.getUserId());

        if (StringUtils.isNotEmpty(supplierIds)) {
            String supplierAlias = supplierDataScope.supplierAlias();
            String supplierIdColumn = supplierDataScope.supplierIdColumn();

            if (StringUtils.isNotEmpty(supplierAlias)) {
                sqlString.append(StringUtils.format(" AND {}.{} IN ({})",
                        supplierAlias, supplierIdColumn, StringUtils.join(supplierIds, ",")));
            } else {
                sqlString.append(StringUtils.format(" AND {} IN ({})",
                        supplierIdColumn, StringUtils.join(supplierIds, ",")));
            }
        } else {
            // 如果用户没有关联任何供应商，则不能查看任何数据
            sqlString.append(" AND 1=0");
        }

        if (StringUtils.isNotBlank(sqlString.toString())) {
            Object params = joinPoint.getArgs()[0];
            if (StringUtils.isNotNull(params) && params instanceof BaseEntity) {
                BaseEntity baseEntity = (BaseEntity) params;
                baseEntity.getParams().put("supplierDataScope", sqlString.toString());
            }
        }
    }

    /**
     * 拼接权限sql前先清空params.supplierDataScope参数防止注入
     */
    private void clearSupplierDataScope(final JoinPoint joinPoint) {
        Object params = joinPoint.getArgs()[0];
        if (StringUtils.isNotNull(params) && params instanceof BaseEntity) {
            BaseEntity baseEntity = (BaseEntity) params;
            baseEntity.getParams().put("supplierDataScope", "");
        }
    }
}
