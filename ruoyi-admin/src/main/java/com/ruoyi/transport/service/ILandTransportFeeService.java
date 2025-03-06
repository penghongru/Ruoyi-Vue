package com.ruoyi.transport.service;

import java.util.List;
import com.ruoyi.transport.domain.LandTransportFee;

/**
 * 陆运单费用Service接口
 * 
 * @author hongru
 * @date 2025-03-07
 */
public interface ILandTransportFeeService {
    /**
     * 查询陆运单费用
     * 
     * @param id 陆运单费用主键
     * @return 陆运单费用
     */
    LandTransportFee selectLandTransportFeeById(Long id);

    /**
     * 查询陆运单费用列表
     * 
     * @param landTransportFee 陆运单费用
     * @return 陆运单费用集合
     */
    List<LandTransportFee> selectLandTransportFeeList(LandTransportFee landTransportFee);

    /**
     * 新增陆运单费用
     * 
     * @param landTransportFee 陆运单费用
     * @return 结果
     */
    int insertLandTransportFee(LandTransportFee landTransportFee);

    /**
     * 批量新增陆运单费用
     *
     * @param landTransportFeeList 陆运单费用集合
     * @return 结果
     */
    int insertLandTransportFeeBatch(List<LandTransportFee> landTransportFeeList);

    /**
     * 修改陆运单费用
     * 
     * @param landTransportFee 陆运单费用
     * @return 结果
     */
    int updateLandTransportFee(LandTransportFee landTransportFee);

    /**
     * 批量修改陆运单费用
     * 
     * @param landTransportFeeList 陆运单费用集合
     * @return 结果
     */
    int updateLandTransportFeeBatch(List<LandTransportFee> landTransportFeeList);

    /**
     * 批量删除陆运单费用
     * 
     * @param ids 需要删除的陆运单费用主键集合
     * @return 结果
     */
    int deleteLandTransportFeeByIds(Long[] ids);

    /**
     * 删除陆运单费用信息
     * 
     * @param id 陆运单费用主键
     * @return 结果
     */
    int deleteLandTransportFeeById(Long id);
}
