package com.ruoyi.app.service.impl;

import com.ruoyi.app.service.IUserService;
import com.ruoyi.app.utils.WxAuthLoginUtils;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.system.service.ISysConfigService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

@Service
public class UserServiceImpl implements IUserService {

    @Resource
    private ISysConfigService sysConfigService;

    @Override
    public String getWxUserPhone(String code) {
        String appId = sysConfigService.selectConfigByKey("app_id");
        String appSecret = sysConfigService.selectConfigByKey("app_secret");

        WxAuthLoginUtils wxAuthLoginUtils = new WxAuthLoginUtils();
        String wxAccessToken = wxAuthLoginUtils.getWxAccessToken(appId, appSecret);

        if (wxAccessToken.equals("error")){
            throw new ServiceException("获取Access_Token失败");
        }

        String phone = wxAuthLoginUtils.getWxUserPhone(wxAccessToken, code);
        if (phone.equals("error")){
            throw new ServiceException("授权获取手机号码失败");
        }
        return phone;
    }




}
