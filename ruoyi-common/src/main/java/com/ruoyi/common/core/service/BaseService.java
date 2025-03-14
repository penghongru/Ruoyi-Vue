package com.ruoyi.common.core.service;

import com.ruoyi.common.exception.ServiceException;

public class BaseService<T> {

    protected int checkVersion(int affect) {
        if (affect != 1) {
            throw new ServiceException("当前保存数据已被修改,请刷新后重新保存");
        }
        return affect;
    }

    protected String getTenantId() {
        return "0";
    }


}
