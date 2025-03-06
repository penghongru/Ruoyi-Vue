package com.ruoyi.transport.mapper;

import java.util.List;
import com.ruoyi.transport.domain.LandTransportFee;

/**
 * 陆运单费用Mapper接口
 * 
 * @author hongru
 * @date 2025-03-07
 */
public interface LandTransportFeeMapper {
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
     * 修改陆运单费用
     * 
     * @param landTransportFee 陆运单费用
     * @return 结果
     */
    int updateLandTransportFee(LandTransportFee landTransportFee);

    /**
     * 删除陆运单费用
     * 
     * @param id 陆运单费用主键
     * @return 结果
     */
    int deleteLandTransportFeeById(Long id);

    /**
     * 批量删除陆运单费用
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteLandTransportFeeByIds(Long[] ids);
}
