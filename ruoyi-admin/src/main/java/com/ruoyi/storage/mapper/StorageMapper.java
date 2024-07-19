package com.ruoyi.storage.mapper;

import com.ruoyi.business.domain.StorageStatisticsQuery;
import com.ruoyi.business.domain.StorageStatisticsRes;
import com.ruoyi.storage.domain.Storage;
import com.ruoyi.storage.domain.StorageDetail;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;

/**
 * 入库Mapper接口
 *
 * @author hongru
 * @date 2024-07-10
 */
public interface StorageMapper {
    /**
     * 查询入库
     *
     * @param id 入库主键
     * @return 入库
     */
    Storage selectStorageById(Long id);

    /**
     * 查询入库列表
     *
     * @param storage 入库
     * @return 入库集合
     */
    List<Storage> selectStorageList(Storage storage);

    /**
     * 新增入库
     *
     * @param storage 入库
     * @return 结果
     */
    int insertStorage(Storage storage);

    /**
     * 修改入库
     *
     * @param storage 入库
     * @return 结果
     */
    int updateStorage(Storage storage);

    /**
     * 删除入库
     *
     * @param id 入库主键
     * @return 结果
     */
    int deleteStorageById(Long id);

    /**
     * 批量删除入库
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteStorageByIds(Long[] ids);

    /**
     * 批量删除入库详情
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteStorageDetailByStorageIds(Long[] ids);

    /**
     * 批量新增入库详情
     *
     * @param storageDetailList 入库详情列表
     * @return 结果
     */
    int batchStorageDetail(List<StorageDetail> storageDetailList);


    /**
     * 通过入库主键删除入库详情信息
     *
     * @param id 入库ID
     * @return 结果
     */
    int deleteStorageDetailByStorageId(Long id);

    int countIncrease(@Param("startDate") Date startDate, @Param("endDate") Date endDate);

    Double sumProductStorage(@Param("productId") Long productId);

    List<StorageStatisticsRes> storageStatistics(StorageStatisticsQuery query);
}
