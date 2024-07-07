package com.ruoyi.business.service;

import com.ruoyi.business.domain.Pound;

import java.util.List;

/**
 * 磅单Service接口
 *
 * @author hongru
 * @date 2024-03-12
 */
public interface IPoundService {
    /**
     * 查询磅单
     *
     * @param poundId 磅单主键
     * @return 磅单
     */
    Pound selectPoundByPoundId(Long poundId);

    /**
     * 查询磅单列表
     *
     * @param pound 磅单
     * @return 磅单集合
     */
    List<Pound> selectPoundList(Pound pound);

    /**
     * 新增磅单
     *
     * @param pound 磅单
     * @return 结果
     */
    int insertPound(Pound pound);

    /**
     * 批量新增磅单
     *
     * @param poundList 磅单集合
     * @return 结果
     */
    int insertPoundBatch(List<Pound> poundList);

    /**
     * 修改磅单
     *
     * @param pound 磅单
     * @return 结果
     */
    int updatePound(Pound pound);

    /**
     * 批量修改磅单
     *
     * @param poundList 磅单集合
     * @return 结果
     */
    int updatePoundBatch(List<Pound> poundList);

    /**
     * 批量删除磅单
     *
     * @param poundIds 需要删除的磅单主键集合
     * @return 结果
     */
    int deletePoundByPoundIds(Long[] poundIds);

    /**
     * 删除磅单信息
     *
     * @param poundId 磅单主键
     * @return 结果
     */
    int deletePoundByPoundId(Long poundId);

    int deletePoundByContainerIds(Long[] containerIds);
}
