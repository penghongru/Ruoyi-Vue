package com.ruoyi.wechat.mapper;

import java.util.List;
import com.ruoyi.wechat.domain.WxUser;

/**
 * 微信用户Mapper接口
 * 
 * @author hongru.super@gmail.com
 * @date 2025-04-16
 */
public interface WxUserMapper {
    /**
     * 查询微信用户
     * 
     * @param userId 微信用户主键
     * @return 微信用户
     */
    WxUser selectWxUserByUserId(Long userId);

    /**
     * 查询微信用户列表
     * 
     * @param wxUser 微信用户
     * @return 微信用户集合
     */
    List<WxUser> selectWxUserList(WxUser wxUser);

    /**
     * 新增微信用户
     * 
     * @param wxUser 微信用户
     * @return 结果
     */
    int insertWxUser(WxUser wxUser);

    /**
     * 修改微信用户
     * 
     * @param wxUser 微信用户
     * @return 结果
     */
    int updateWxUser(WxUser wxUser);

    /**
     * 删除微信用户 - (逻辑删除)
     * 
     * @param userId 微信用户主键
     * @return 结果
     */
    int deleteWxUserByUserId(Long userId);

    /**
     * 删除微信用户 - (物理删除)
     *
     * @param userId 微信用户主键
     * @return 结果
     */
    int deleteWxUserByUserIdReal(Long userId);

    /**
     * 批量删除微信用户 - (逻辑删除)
     * 
     * @param userIds 需要删除的数据主键集合
     * @return 结果
     */
    int deleteWxUserByUserIds(Long[] userIds);

    /**
     * 批量删除微信用户 - (物理删除)
     *
     * @param userIds 需要删除的数据主键集合
     * @return 结果
     */
    int deleteWxUserByUserIdsReal(Long[] userIds);
}
