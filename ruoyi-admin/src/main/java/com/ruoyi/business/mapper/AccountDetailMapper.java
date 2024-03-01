package com.ruoyi.business.mapper;

import com.ruoyi.business.domain.AccountDetail;

import java.util.List;

/**
 * 账户明细Mapper接口
 * 
 * @author hongru
 * @date 2024-03-01
 */
public interface AccountDetailMapper {
    /**
     * 查询账户明细
     * 
     * @param accountDetailId 账户明细主键
     * @return 账户明细
     */
    AccountDetail selectAccountDetailByAccountDetailId(Long accountDetailId);

    /**
     * 查询账户明细列表
     * 
     * @param accountDetail 账户明细
     * @return 账户明细集合
     */
    List<AccountDetail> selectAccountDetailList(AccountDetail accountDetail);

    /**
     * 新增账户明细
     * 
     * @param accountDetail 账户明细
     * @return 结果
     */
    int insertAccountDetail(AccountDetail accountDetail);

    /**
     * 修改账户明细
     * 
     * @param accountDetail 账户明细
     * @return 结果
     */
    int updateAccountDetail(AccountDetail accountDetail);

    /**
     * 删除账户明细
     * 
     * @param accountDetailId 账户明细主键
     * @return 结果
     */
    int deleteAccountDetailByAccountDetailId(Long accountDetailId);

    /**
     * 批量删除账户明细
     * 
     * @param accountDetailIds 需要删除的数据主键集合
     * @return 结果
     */
    int deleteAccountDetailByAccountDetailIds(Long[] accountDetailIds);
}
