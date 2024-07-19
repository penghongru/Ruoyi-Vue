package com.ruoyi.storage.mapper;

import com.ruoyi.business.domain.ReturnedStatisticsQuery;
import com.ruoyi.business.domain.ReturnedStatisticsRes;
import com.ruoyi.storage.domain.Returned;
import com.ruoyi.storage.domain.ReturnedDetail;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;

/**
 * 退货Mapper接口
 *
 * @author hongru
 * @date 2024-07-10
 */
public interface ReturnedMapper {
    /**
     * 查询退货
     *
     * @param id 退货主键
     * @return 退货
     */
    Returned selectReturnedById(Long id);

    /**
     * 查询退货列表
     *
     * @param returned 退货
     * @return 退货集合
     */
    List<Returned> selectReturnedList(Returned returned);

    /**
     * 新增退货
     *
     * @param returned 退货
     * @return 结果
     */
    int insertReturned(Returned returned);

    /**
     * 修改退货
     *
     * @param returned 退货
     * @return 结果
     */
    int updateReturned(Returned returned);

    /**
     * 删除退货
     *
     * @param id 退货主键
     * @return 结果
     */
    int deleteReturnedById(Long id);

    /**
     * 批量删除退货
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteReturnedByIds(Long[] ids);

    /**
     * 批量删除退货详情
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteReturnedDetailByReturnedIds(Long[] ids);

    /**
     * 批量新增退货详情
     *
     * @param returnedDetailList 退货详情列表
     * @return 结果
     */
    int batchReturnedDetail(List<ReturnedDetail> returnedDetailList);


    /**
     * 通过退货主键删除退货详情信息
     *
     * @param id 退货ID
     * @return 结果
     */
    int deleteReturnedDetailByReturnedId(Long id);

    int countIncrease(@Param("startDate") Date startDate, @Param("endDate") Date endDate);

    List<ReturnedStatisticsRes> returnedStatistics(ReturnedStatisticsQuery query);
}
