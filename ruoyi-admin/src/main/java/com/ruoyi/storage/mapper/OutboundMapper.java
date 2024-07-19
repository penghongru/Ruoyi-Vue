package com.ruoyi.storage.mapper;

import com.ruoyi.business.domain.OutboundStatisticsQuery;
import com.ruoyi.business.domain.OutboundStatisticsRes;
import com.ruoyi.storage.domain.Outbound;
import com.ruoyi.storage.domain.OutboundDetail;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;

/**
 * 出库Mapper接口
 *
 * @author hongru
 * @date 2024-07-10
 */
public interface OutboundMapper {
    /**
     * 查询出库
     *
     * @param id 出库主键
     * @return 出库
     */
    Outbound selectOutboundById(Long id);

    /**
     * 查询出库列表
     *
     * @param outbound 出库
     * @return 出库集合
     */
    List<Outbound> selectOutboundList(Outbound outbound);

    /**
     * 新增出库
     *
     * @param outbound 出库
     * @return 结果
     */
    int insertOutbound(Outbound outbound);

    /**
     * 修改出库
     *
     * @param outbound 出库
     * @return 结果
     */
    int updateOutbound(Outbound outbound);

    /**
     * 删除出库
     *
     * @param id 出库主键
     * @return 结果
     */
    int deleteOutboundById(Long id);

    /**
     * 批量删除出库
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteOutboundByIds(Long[] ids);

    /**
     * 批量删除入库详情
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteOutboundDetailByOutboundIds(Long[] ids);

    /**
     * 批量新增入库详情
     *
     * @param outboundDetailList 入库详情列表
     * @return 结果
     */
    int batchOutboundDetail(List<OutboundDetail> outboundDetailList);


    /**
     * 通过出库主键删除入库详情信息
     *
     * @param id 出库ID
     * @return 结果
     */
    int deleteOutboundDetailByOutboundId(Long id);

    int countIncrease(@Param("startDate") Date startDate, @Param("endDate") Date endDate);

    Double sumProductOutbound(@Param("productId") Long productId);

    List<OutboundStatisticsRes> outboundStatistics(OutboundStatisticsQuery query);
}
