package com.ruoyi.business.statistic.mapper;

import java.util.List;
import com.ruoyi.business.statistic.domain.BsStatisticAirCompress;

/**
 * 压缩空气能耗及质量统计报表Mapper接口
 * 
 * @author hongru
 * @date 2025-02-19
 */
public interface BsStatisticAirCompressMapper {
    /**
     * 查询压缩空气能耗及质量统计报表
     * 
     * @param id 压缩空气能耗及质量统计报表主键
     * @return 压缩空气能耗及质量统计报表
     */
    BsStatisticAirCompress selectBsStatisticAirCompressById(Long id);

    /**
     * 查询压缩空气能耗及质量统计报表列表
     * 
     * @param bsStatisticAirCompress 压缩空气能耗及质量统计报表
     * @return 压缩空气能耗及质量统计报表集合
     */
    List<BsStatisticAirCompress> selectBsStatisticAirCompressList(BsStatisticAirCompress bsStatisticAirCompress);

    /**
     * 新增压缩空气能耗及质量统计报表
     * 
     * @param bsStatisticAirCompress 压缩空气能耗及质量统计报表
     * @return 结果
     */
    int insertBsStatisticAirCompress(BsStatisticAirCompress bsStatisticAirCompress);

    /**
     * 修改压缩空气能耗及质量统计报表
     * 
     * @param bsStatisticAirCompress 压缩空气能耗及质量统计报表
     * @return 结果
     */
    int updateBsStatisticAirCompress(BsStatisticAirCompress bsStatisticAirCompress);

    /**
     * 删除压缩空气能耗及质量统计报表
     * 
     * @param id 压缩空气能耗及质量统计报表主键
     * @return 结果
     */
    int deleteBsStatisticAirCompressById(Long id);

    /**
     * 批量删除压缩空气能耗及质量统计报表
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteBsStatisticAirCompressByIds(Long[] ids);
}
