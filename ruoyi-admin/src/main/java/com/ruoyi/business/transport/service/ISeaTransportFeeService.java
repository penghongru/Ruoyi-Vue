package com.ruoyi.business.transport.service;

import java.util.List;
import com.ruoyi.business.transport.domain.SeaTransportFee;

/**
 * 海运公司启运港固定费用Service接口
 * 
 * @author hongru
 * @date 2025-03-02
 */
public interface ISeaTransportFeeService {
    /**
     * 查询海运公司启运港固定费用
     * 
     * @param id 海运公司启运港固定费用主键
     * @return 海运公司启运港固定费用
     */
    SeaTransportFee selectSeaTransportFeeById(Long id);

    /**
     * 查询海运公司启运港固定费用列表
     * 
     * @param seaTransportFee 海运公司启运港固定费用
     * @return 海运公司启运港固定费用集合
     */
    List<SeaTransportFee> selectSeaTransportFeeList(SeaTransportFee seaTransportFee);

    /**
     * 新增海运公司启运港固定费用
     * 
     * @param seaTransportFee 海运公司启运港固定费用
     * @return 结果
     */
    int insertSeaTransportFee(SeaTransportFee seaTransportFee);

    /**
     * 批量新增海运公司启运港固定费用
     *
     * @param seaTransportFeeList 海运公司启运港固定费用集合
     * @return 结果
     */
    int insertSeaTransportFeeBatch(List<SeaTransportFee> seaTransportFeeList);

    /**
     * 修改海运公司启运港固定费用
     * 
     * @param seaTransportFee 海运公司启运港固定费用
     * @return 结果
     */
    int updateSeaTransportFee(SeaTransportFee seaTransportFee);

    /**
     * 批量修改海运公司启运港固定费用
     * 
     * @param seaTransportFeeList 海运公司启运港固定费用集合
     * @return 结果
     */
    int updateSeaTransportFeeBatch(List<SeaTransportFee> seaTransportFeeList);

    /**
     * 批量删除海运公司启运港固定费用
     * 
     * @param ids 需要删除的海运公司启运港固定费用主键集合
     * @return 结果
     */
    int deleteSeaTransportFeeByIds(Long[] ids);

    /**
     * 删除海运公司启运港固定费用信息
     * 
     * @param id 海运公司启运港固定费用主键
     * @return 结果
     */
    int deleteSeaTransportFeeById(Long id);
}
