package com.ruoyi.wechat.mapper;

import com.ruoyi.wechat.domain.WxUser;
import org.apache.ibatis.annotations.Param;

/**
 * 微信用户Mapper接口
 */
public interface WxUserMapper {
    /**
     * 根据openid查询微信用户
     * 
     * @param openid 微信openid
     * @return 微信用户信息
     */
    public WxUser selectWxUserByOpenid(@Param("openid") String openid);
    
    /**
     * 根据unionid查询微信用户
     * 
     * @param unionid 微信unionid
     * @return 微信用户信息
     */
    public WxUser selectWxUserByUnionid(@Param("unionid") String unionid);
    
    /**
     * 根据用户ID查询微信用户
     * 
     * @param userId 用户ID
     * @return 微信用户信息
     */
    public WxUser selectWxUserByUserId(@Param("userId") Long userId);
    
    /**
     * 新增微信用户
     * 
     * @param wxUser 微信用户信息
     * @return 结果
     */
    public int insertWxUser(WxUser wxUser);
    
    /**
     * 修改微信用户
     * 
     * @param wxUser 微信用户信息
     * @return 结果
     */
    public int updateWxUser(WxUser wxUser);
    
    /**
     * 绑定微信用户到系统用户
     * 
     * @param userId 用户ID
     * @param openid 微信openid
     * @return 结果
     */
    public int bindWxUser(@Param("userId") Long userId, @Param("openid") String openid);
} 