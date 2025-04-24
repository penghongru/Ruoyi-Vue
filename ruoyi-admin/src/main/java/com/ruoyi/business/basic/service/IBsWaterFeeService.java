package com.ruoyi.business.basic.service;

import java.util.List;
import com.ruoyi.business.basic.domain.BsWaterFee;

/**
 * 水费配置Service接口
 * 
 * @author hongru
 * @date 2025-04-24
 */
public interface IBsWaterFeeService {
    /**
     * 查询水费配置
     * 
     * @param id 水费配置主键
     * @return 水费配置
     */
    BsWaterFee selectBsWaterFeeById(Long id);

    /**
     * 查询水费配置列表
     * 
     * @param bsWaterFee 水费配置
     * @return 水费配置集合
     */
    List<BsWaterFee> selectBsWaterFeeList(BsWaterFee bsWaterFee);

    /**
     * 新增水费配置
     * 
     * @param bsWaterFee 水费配置
     * @return 结果
     */
    int insertBsWaterFee(BsWaterFee bsWaterFee);

    /**
     * 批量新增水费配置
     *
     * @param bsWaterFeeList 水费配置集合
     * @return 结果
     */
    int insertBsWaterFeeBatch(List<BsWaterFee> bsWaterFeeList);

    /**
     * 修改水费配置
     * 
     * @param bsWaterFee 水费配置
     * @return 结果
     */
    int updateBsWaterFee(BsWaterFee bsWaterFee);

    /**
     * 批量修改水费配置
     * 
     * @param bsWaterFeeList 水费配置集合
     * @return 结果
     */
    int updateBsWaterFeeBatch(List<BsWaterFee> bsWaterFeeList);

    /**
     * 批量删除水费配置
     * 
     * @param ids 需要删除的水费配置主键集合
     * @return 结果
     */
    int deleteBsWaterFeeByIds(Long[] ids);

    /**
     * 删除水费配置信息
     * 
     * @param id 水费配置主键
     * @return 结果
     */
    int deleteBsWaterFeeById(Long id);

    Double getWaterFee(Long agentId, Long customerId);
}
