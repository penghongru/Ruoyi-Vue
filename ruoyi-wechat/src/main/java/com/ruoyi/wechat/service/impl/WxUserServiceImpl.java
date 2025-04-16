package com.ruoyi.wechat.service.impl;

import com.ruoyi.common.core.service.BaseService;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.wechat.domain.WxUser;
import com.ruoyi.wechat.mapper.WxUserMapper;
import com.ruoyi.wechat.service.IWxUserService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;
import java.util.Optional;

/**
 * 微信用户Service业务层处理
 *
 * @author hongru.super@gmail.com
 * @date 2025-04-16
 */
@Service
public class WxUserServiceImpl extends BaseService<WxUser> implements IWxUserService {
    @Resource
    private WxUserMapper wxUserMapper;

    @Override
    public boolean checkCodeUnique(String code) {
        WxUser query = new WxUser();
        query.setCode(code);
        return Optional.of(query)
                .map(wxUserMapper::selectWxUserList)
                .map(List::size)
                .orElse(0) > 0;
    }

    /**
     * 查询微信用户
     *
     * @param userId 微信用户主键
     * @return 微信用户
     */
    @Override
    public WxUser selectWxUserByUserId(Long userId) {
        return wxUserMapper.selectWxUserByUserId(userId);
    }

    /**
     * 查询微信用户列表
     *
     * @param wxUser 微信用户
     * @return 微信用户
     */
    @Override
    public List<WxUser> selectWxUserList(WxUser wxUser) {
        return wxUserMapper.selectWxUserList(wxUser);
    }

    /**
     * 新增微信用户
     *
     * @param wxUser 微信用户
     * @return 结果
     */
    @Transactional
    @Override
    public int insertWxUser(WxUser wxUser) {
        wxUser.setTenantId(getTenantId());
        return wxUserMapper.insertWxUser(wxUser);
    }

    @Transactional
    @Override
    public int insertWxUserBatch(List<WxUser> wxUserList) {
        return StreamUtil.of(wxUserList)
                .mapToInt(this::insertWxUser)
                .sum();
    }

    /**
     * 修改微信用户
     *
     * @param wxUser 微信用户
     * @return 结果
     */
    @Transactional
    @Override
    public int updateWxUser(WxUser wxUser) {
        wxUser.setVersion(wxUser.getVersion() + 1);
        return checkVersion(wxUserMapper.updateWxUser(wxUser));
    }

    /**
     * 修改微信用户 不包含子表数据
     *
     * @param wxUser 微信用户
     * @return 结果
     */
    @Transactional
    @Override
    public int updateWxUserOrigin(WxUser wxUser) {
        wxUser.setVersion(wxUser.getVersion() + 1);
        return checkVersion(wxUserMapper.updateWxUser(wxUser));
    }

    @Transactional
    @Override
    public int updateWxUserBatch(List<WxUser> wxUserList) {
        return StreamUtil.of(wxUserList)
                .mapToInt(this::updateWxUser)
                .sum();
    }

    /**
     * 批量删除微信用户 - (逻辑删除)
     *
     * @param userIds 需要删除的微信用户主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteWxUserByUserIds(Long[] userIds) {
        return wxUserMapper.deleteWxUserByUserIds(userIds);
    }

    /**
     * 批量删除微信用户 - (物理删除)
     *
     * @param userIds 需要删除的微信用户主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteWxUserByUserIdsReal(Long[] userIds) {
        return wxUserMapper.deleteWxUserByUserIdsReal(userIds);
    }

    /**
     * 删除微信用户信息 - (逻辑删除)
     *
     * @param userId 微信用户主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteWxUserByUserId(Long userId) {
        return wxUserMapper.deleteWxUserByUserId(userId);
    }

    /**
     * 删除微信用户信息 - (物理删除)
     *
     * @param userId 微信用户主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteWxUserByUserIdReal(Long userId) {
        return wxUserMapper.deleteWxUserByUserIdReal(userId);
    }
}
