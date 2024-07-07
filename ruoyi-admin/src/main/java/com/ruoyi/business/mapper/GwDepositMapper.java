package com.ruoyi.business.mapper;

import java.util.List;
import com.ruoyi.business.domain.GwDeposit;

/**
 * 押金Mapper接口
 * 
 * @author hongru
 * @date 2024-07-08
 */
public interface GwDepositMapper {
    /**
     * 查询押金
     * 
     * @param depositId 押金主键
     * @return 押金
     */
    GwDeposit selectGwDepositByDepositId(Long depositId);

    /**
     * 查询押金列表
     * 
     * @param gwDeposit 押金
     * @return 押金集合
     */
    List<GwDeposit> selectGwDepositList(GwDeposit gwDeposit);

    /**
     * 新增押金
     * 
     * @param gwDeposit 押金
     * @return 结果
     */
    int insertGwDeposit(GwDeposit gwDeposit);

    /**
     * 修改押金
     * 
     * @param gwDeposit 押金
     * @return 结果
     */
    int updateGwDeposit(GwDeposit gwDeposit);

    /**
     * 删除押金
     * 
     * @param depositId 押金主键
     * @return 结果
     */
    int deleteGwDepositByDepositId(Long depositId);

    /**
     * 批量删除押金
     * 
     * @param depositIds 需要删除的数据主键集合
     * @return 结果
     */
    int deleteGwDepositByDepositIds(Long[] depositIds);
}
