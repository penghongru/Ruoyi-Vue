package com.ruoyi.common.utils;

import com.ruoyi.common.core.domain.model.LoginUser;

public class RequestThreadLocalUtil {

    private RequestThreadLocalUtil() {}

    private static final ThreadLocal<LoginUser> LOGIN_USER_THREAD_LOCAL = new ThreadLocal<>();

    public static void setLoginUser(LoginUser loginUser) {
        LOGIN_USER_THREAD_LOCAL.set(loginUser);
    }

    public static LoginUser getLoginUser() {
        return LOGIN_USER_THREAD_LOCAL.get();
    }

    public static void removeLoginUser() {
        LOGIN_USER_THREAD_LOCAL.remove();
    }



}
