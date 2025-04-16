package com.ruoyi.wechat.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.wechat.mapper.WxUserMapper;
import com.ruoyi.wechat.domain.WxUser;
import com.ruoyi.wechat.service.IWxUserService;

/**
 * 微信用户Service业务层处理
 */
@Service
public class WxUserServiceImpl implements IWxUserService {
    @Autowired
    private WxUserMapper wxUserMapper;

    /**
     * 根据openid查询微信用户
     * 
     * @param openid 微信openid
     * @return 微信用户信息
     */
    @Override
    public WxUser selectWxUserByOpenid(String openid) {
        return wxUserMapper.selectWxUserByOpenid(openid);
    }
    
    /**
     * 根据unionid查询微信用户
     * 
     * @param unionid 微信unionid
     * @return 微信用户信息
     */
    @Override
    public WxUser selectWxUserByUnionid(String unionid) {
        return wxUserMapper.selectWxUserByUnionid(unionid);
    }
    
    /**
     * 根据用户ID查询微信用户
     * 
     * @param userId 用户ID
     * @return 微信用户信息
     */
    @Override
    public WxUser selectWxUserByUserId(Long userId) {
        return wxUserMapper.selectWxUserByUserId(userId);
    }
    
    /**
     * 新增微信用户
     * 
     * @param wxUser 微信用户信息
     * @return 结果
     */
    @Override
    public int insertWxUser(WxUser wxUser) {
        return wxUserMapper.insertWxUser(wxUser);
    }
    
    /**
     * 修改微信用户
     * 
     * @param wxUser 微信用户信息
     * @return 结果
     */
    @Override
    public int updateWxUser(WxUser wxUser) {
        return wxUserMapper.updateWxUser(wxUser);
    }
    
    /**
     * 绑定微信用户到系统用户
     * 
     * @param userId 用户ID
     * @param openid 微信openid
     * @return 结果
     */
    @Override
    public int bindWxUser(Long userId, String openid) {
        return wxUserMapper.bindWxUser(userId, openid);
    }
} 