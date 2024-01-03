package com.ruoyi.framework.interceptor.impl;

import com.ruoyi.common.utils.RequestThreadLocalUtil;
import com.ruoyi.common.utils.SecurityUtils;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * threadlocal 缓存 登录用户数据
 */
@Component
public class ThreadLocalCacheInterceptor implements HandlerInterceptor {


    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        try {
            RequestThreadLocalUtil.setLoginUser(SecurityUtils.getLoginUser());
        } catch (Exception e) {
        }
        return true;
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) throws Exception {
        RequestThreadLocalUtil.removeLoginUser();
    }
}
