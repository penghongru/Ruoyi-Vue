package com.ruoyi.business.mapper;

import java.util.List;
import com.ruoyi.business.domain.GwCustomerIncrease;

/**
 * 会员增长Mapper接口
 *
 * @author hongru
 * @date 2024-07-08
 */
public interface GwCustomerIncreaseMapper {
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
     * 修改会员增长
     *
     * @param gwCustomerIncrease 会员增长
     * @return 结果
     */
    int updateGwCustomerIncrease(GwCustomerIncrease gwCustomerIncrease);

    /**
     * 删除会员增长
     *
     * @param customerIncreaseId 会员增长主键
     * @return 结果
     */
    int deleteGwCustomerIncreaseByCustomerIncreaseId(Long customerIncreaseId);

    /**
     * 批量删除会员增长
     *
     * @param customerIncreaseIds 需要删除的数据主键集合
     * @return 结果
     */
    int deleteGwCustomerIncreaseByCustomerIncreaseIds(Long[] customerIncreaseIds);

    Integer sumIncreaseTotal(GwCustomerIncrease gwCustomerIncrease);
}
