package com.ruoyi.wechat.service;

import org.springframework.transaction.annotation.Transactional;

public interface WechatLoginService {
    @Transactional
    String wxPublicLogin(String code);

    String wxPublicSliceLogin(String code);

    String wxProgramLogin(String code);
}
