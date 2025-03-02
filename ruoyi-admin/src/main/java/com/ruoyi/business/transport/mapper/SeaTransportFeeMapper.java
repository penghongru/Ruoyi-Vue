package com.ruoyi.business.transport.mapper;

import java.util.List;
import com.ruoyi.business.transport.domain.SeaTransportFee;

/**
 * 海运公司启运港固定费用Mapper接口
 * 
 * @author hongru
 * @date 2025-03-02
 */
public interface SeaTransportFeeMapper {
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
     * 修改海运公司启运港固定费用
     * 
     * @param seaTransportFee 海运公司启运港固定费用
     * @return 结果
     */
    int updateSeaTransportFee(SeaTransportFee seaTransportFee);

    /**
     * 删除海运公司启运港固定费用
     * 
     * @param id 海运公司启运港固定费用主键
     * @return 结果
     */
    int deleteSeaTransportFeeById(Long id);

    /**
     * 批量删除海运公司启运港固定费用
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteSeaTransportFeeByIds(Long[] ids);
}
