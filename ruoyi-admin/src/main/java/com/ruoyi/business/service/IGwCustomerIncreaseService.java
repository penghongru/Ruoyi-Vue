package com.ruoyi.business.service;

import java.util.List;
import com.ruoyi.business.domain.GwCustomerIncrease;

/**
 * 会员增长Service接口
 *
 * @author hongru
 * @date 2024-07-08
 */
public interface IGwCustomerIncreaseService {
    /**
     * 查询会员增长
     *
     * @param customerIncreaseId 会员增长主键
     * @return 会员增长
     */
    GwCustomerIncrease selectGwCustomerIncreaseByCustomerIncreaseId(Long customerIncreaseId);

    /**
     * 查询会员增长列表
     *
     * @param gwCustomerIncrease 会员增长
     * @return 会员增长集合
     */
    List<GwCustomerIncrease> selectGwCustomerIncreaseList(GwCustomerIncrease gwCustomerIncrease);

    /**
     * 新增会员增长
     *
     * @param gwCustomerIncrease 会员增长
     * @return 结果
     */
    int insertGwCustomerIncrease(GwCustomerIncrease gwCustomerIncrease);

    /**
     * 批量新增会员增长
     *
     * @param gwCustomerIncreaseList 会员增长集合
     * @return 结果
     */
    int insertGwCustomerIncreaseBatch(List<GwCustomerIncrease> gwCustomerIncreaseList);

    /**
     * 修改会员增长
     *
     * @param gwCustomerIncrease 会员增长
     * @return 结果
     */
    int updateGwCustomerIncrease(GwCustomerIncrease gwCustomerIncrease);

    /**
     * 批量修改会员增长
     *
     * @param gwCustomerIncreaseList 会员增长集合
     * @return 结果
     */
    int updateGwCustomerIncreaseBatch(List<GwCustomerIncrease> gwCustomerIncreaseList);

    /**
     * 批量删除会员增长
     *
     * @param customerIncreaseIds 需要删除的会员增长主键集合
     * @return 结果
     */
    int deleteGwCustomerIncreaseByCustomerIncreaseIds(Long[] customerIncreaseIds);

    /**
     * 删除会员增长信息
     *
     * @param customerIncreaseId 会员增长主键
     * @return 结果
     */
    int deleteGwCustomerIncreaseByCustomerIncreaseId(Long customerIncreaseId);

    Integer sumIncreaseTotal(GwCustomerIncrease gwCustomerIncrease);
}
