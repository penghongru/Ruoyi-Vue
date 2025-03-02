package com.ruoyi.business.transport.mapper;

import java.util.List;
import com.ruoyi.business.transport.domain.SeaTransport;
import com.ruoyi.business.transport.domain.SeaTransportFee;

/**
 * 海运公司Mapper接口
 * 
 * @author hongru
 * @date 2025-03-02
 */
public interface SeaTransportMapper {
    /**
     * 查询海运公司
     * 
     * @param id 海运公司主键
     * @return 海运公司
     */
    SeaTransport selectSeaTransportById(Long id);

    /**
     * 查询海运公司列表
     * 
     * @param seaTransport 海运公司
     * @return 海运公司集合
     */
    List<SeaTransport> selectSeaTransportList(SeaTransport seaTransport);

    /**
     * 新增海运公司
     * 
     * @param seaTransport 海运公司
     * @return 结果
     */
    int insertSeaTransport(SeaTransport seaTransport);

    /**
     * 修改海运公司
     * 
     * @param seaTransport 海运公司
     * @return 结果
     */
    int updateSeaTransport(SeaTransport seaTransport);

    /**
     * 删除海运公司
     * 
     * @param id 海运公司主键
     * @return 结果
     */
    int deleteSeaTransportById(Long id);

    /**
     * 批量删除海运公司
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteSeaTransportByIds(Long[] ids);

    /**
     * 批量删除海运公司启运港固定费用
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteSeaTransportFeeBySeaTransportIds(Long[] ids);
    
    /**
     * 批量新增海运公司启运港固定费用
     * 
     * @param seaTransportFeeList 海运公司启运港固定费用列表
     * @return 结果
     */
    int batchSeaTransportFee(List<SeaTransportFee> seaTransportFeeList);
    

    /**
     * 通过海运公司主键删除海运公司启运港固定费用信息
     * 
     * @param id 海运公司ID
     * @return 结果
     */
    int deleteSeaTransportFeeBySeaTransportId(Long id);
}
