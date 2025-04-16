package com.ruoyi.wechat.service;

import java.util.List;

import com.ruoyi.wechat.domain.WxUser;

/**
 * 微信用户Service接口
 *
 * @author hongru.super@gmail.com
 * @date 2025-04-16
 */
public interface IWxUserService {

    /**
     * 检查编码是否重复
     * @return
     */
     boolean checkCodeUnique(String code);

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
     * 批量新增微信用户
     *
     * @param wxUserList 微信用户集合
     * @return 结果
     */
    int insertWxUserBatch(List<WxUser> wxUserList);

    /**
     * 修改微信用户
     *
     * @param wxUser 微信用户
     * @return 结果
     */
    int updateWxUser(WxUser wxUser);

    /**
     * 修改微信用户 不包含子表数据
     *
     * @param wxUser 微信用户
     * @return 结果
     */
    int updateWxUserOrigin(WxUser wxUser);

    /**
     * 批量修改微信用户
     *
     * @param wxUserList 微信用户集合
     * @return 结果
     */
    int updateWxUserBatch(List<WxUser> wxUserList);

    /**
     * 批量删除微信用户 - (逻辑删除)
     *
     * @param userIds 需要删除的微信用户主键集合
     * @return 结果
     */
    int deleteWxUserByUserIds(Long[] userIds);

    /**
     * 批量删除微信用户 - (物理删除)
     *
     * @param userIds 需要删除的微信用户主键集合
     * @return 结果
     */
    int deleteWxUserByUserIdsReal(Long[] userIds);

    /**
     * 删除微信用户信息 - (逻辑删除)
     *
     * @param userId 微信用户主键
     * @return 结果
     */
    int deleteWxUserByUserId(Long userId);

    /**
     * 删除微信用户信息 - (物理删除)
     *
     * @param userId 微信用户主键
     * @return 结果
     */
    int deleteWxUserByUserIdReal(Long userId);
}
