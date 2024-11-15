package com.ruoyi.storage.service;

import com.ruoyi.storage.domain.Packing;
import com.ruoyi.storage.domain.PackingDetail;
import com.ruoyi.storage.domain.PackingImport;
import com.ruoyi.storage.domain.PackingProductImport;

import java.util.List;

/**
 * 装箱Service接口
 *
 * @author hongru
 * @date 2024-07-10
 */
public interface IPackingService {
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
     * 批量新增装箱
     *
     * @param packingList 装箱集合
     * @return 结果
     */
    int insertPackingBatch(List<Packing> packingList);

    /**
     * 修改装箱
     *
     * @param packing 装箱
     * @return 结果
     */
    int updatePacking(Packing packing);

    /**
     * 批量修改装箱
     *
     * @param packingList 装箱集合
     * @return 结果
     */
    int updatePackingBatch(List<Packing> packingList);

    /**
     * 批量删除装箱
     *
     * @param ids 需要删除的装箱主键集合
     * @return 结果
     */
    int deletePackingByIds(Long[] ids);

    /**
     * 删除装箱信息
     *
     * @param id 装箱主键
     * @return 结果
     */
    int deletePackingById(Long id);

    List<Packing> reactImportData(List<PackingImport> importList);

    List<PackingDetail> reactProductImportData(List<PackingProductImport> importList);

    int trans2Outbound(Long packingId);
}
