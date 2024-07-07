package com.ruoyi.business.service;

import java.util.List;

import com.ruoyi.business.domain.GwIoDetail;

/**
 * 收支明细Service接口
 *
 * @author hongru
 * @date 2024-07-08
 */
public interface IGwIoDetailService {
    /**
     * 查询收支明细
     *
     * @param ioDetailId 收支明细主键
     * @return 收支明细
     */
    GwIoDetail selectGwIoDetailByIoDetailId(Long ioDetailId);

    /**
     * 查询收支明细列表
     *
     * @param gwIoDetail 收支明细
     * @return 收支明细集合
     */
    List<GwIoDetail> selectGwIoDetailList(GwIoDetail gwIoDetail);

    /**
     * 新增收支明细
     *
     * @param gwIoDetail 收支明细
     * @return 结果
     */
    int insertGwIoDetail(GwIoDetail gwIoDetail);

    /**
     * 批量新增收支明细
     *
     * @param gwIoDetailList 收支明细集合
     * @return 结果
     */
    int insertGwIoDetailBatch(List<GwIoDetail> gwIoDetailList);

    /**
     * 修改收支明细
     *
     * @param gwIoDetail 收支明细
     * @return 结果
     */
    int updateGwIoDetail(GwIoDetail gwIoDetail);

    /**
     * 批量修改收支明细
     *
     * @param gwIoDetailList 收支明细集合
     * @return 结果
     */
    int updateGwIoDetailBatch(List<GwIoDetail> gwIoDetailList);

    /**
     * 批量删除收支明细
     *
     * @param ioDetailIds 需要删除的收支明细主键集合
     * @return 结果
     */
    int deleteGwIoDetailByIoDetailIds(Long[] ioDetailIds);

    /**
     * 删除收支明细信息
     *
     * @param ioDetailId 收支明细主键
     * @return 结果
     */
    int deleteGwIoDetailByIoDetailId(Long ioDetailId);
}
