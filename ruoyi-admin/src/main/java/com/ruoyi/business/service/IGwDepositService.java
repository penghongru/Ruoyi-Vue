package com.ruoyi.business.service;

import java.util.List;
import com.ruoyi.business.domain.GwDeposit;

/**
 * 押金Service接口
 * 
 * @author hongru
 * @date 2024-07-08
 */
public interface IGwDepositService {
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
     * 批量新增押金
     *
     * @param gwDepositList 押金集合
     * @return 结果
     */
    int insertGwDepositBatch(List<GwDeposit> gwDepositList);

    /**
     * 修改押金
     * 
     * @param gwDeposit 押金
     * @return 结果
     */
    int updateGwDeposit(GwDeposit gwDeposit);

    /**
     * 批量修改押金
     * 
     * @param gwDepositList 押金集合
     * @return 结果
     */
    int updateGwDepositBatch(List<GwDeposit> gwDepositList);

    /**
     * 批量删除押金
     * 
     * @param depositIds 需要删除的押金主键集合
     * @return 结果
     */
    int deleteGwDepositByDepositIds(Long[] depositIds);

    /**
     * 删除押金信息
     * 
     * @param depositId 押金主键
     * @return 结果
     */
    int deleteGwDepositByDepositId(Long depositId);
}
