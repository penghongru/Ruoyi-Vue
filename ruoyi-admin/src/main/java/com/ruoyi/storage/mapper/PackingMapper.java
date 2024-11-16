package com.ruoyi.storage.mapper;

import com.ruoyi.business.domain.OutboundStatisticsQuery;
import com.ruoyi.business.domain.OutboundStatisticsRes;
import com.ruoyi.storage.domain.Packing;
import com.ruoyi.storage.domain.PackingDetail;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;

/**
 * 装箱Mapper接口
 *
 * @author hongru
 * @date 2024-07-10
 */
public interface PackingMapper {
    /**
     * 查询装箱
     *
     * @param id 装箱主键
     * @return 装箱
     */
    Packing selectPackingById(Long id);

    /**
     * 查询装箱列表
     *
     * @param packing 装箱
     * @return 装箱集合
     */
    List<Packing> selectPackingList(Packing packing);

    /**
     * 新增装箱
     *
     * @param packing 装箱
     * @return 结果
     */
    int insertPacking(Packing packing);

    /**
     * 修改装箱
     *
     * @param packing 装箱
     * @return 结果
     */
    int updatePacking(Packing packing);

    /**
     * 删除装箱
     *
     * @param id 装箱主键
     * @return 结果
     */
    int deletePackingById(Long id);

    /**
     * 批量删除装箱
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deletePackingByIds(Long[] ids);

    /**
     * 批量删除装箱详情
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deletePackingDetailByPackingIds(Long[] ids);

    /**
     * 批量新增装箱详情
     *
     * @param packingDetailList 装箱详情列表
     * @return 结果
     */
    int batchPackingDetail(List<PackingDetail> packingDetailList);


    /**
     * 通过装箱主键删除装箱详情信息
     *
     * @param id 装箱ID
     * @return 结果
     */
    int deletePackingDetailByPackingId(Long id);

    int countIncrease(@Param("startDate") Date startDate, @Param("endDate") Date endDate);

    List<OutboundStatisticsRes> packingStatistic(OutboundStatisticsQuery query);
}
