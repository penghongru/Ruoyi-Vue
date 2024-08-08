package com.ruoyi.storage.service;

import com.ruoyi.storage.domain.Storage;
import com.ruoyi.storage.domain.StorageDetail;
import com.ruoyi.storage.domain.StorageImport;
import com.ruoyi.storage.domain.StorageProductImport;

import java.util.List;

/**
 * 入库Service接口
 *
 * @author hongru
 * @date 2024-07-10
 */
public interface IStorageService {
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
     * 批量新增入库
     *
     * @param storageList 入库集合
     * @return 结果
     */
    int insertStorageBatch(List<Storage> storageList);

    /**
     * 修改入库
     *
     * @param storage 入库
     * @return 结果
     */
    int updateStorage(Storage storage);

    /**
     * 批量修改入库
     *
     * @param storageList 入库集合
     * @return 结果
     */
    int updateStorageBatch(List<Storage> storageList);

    /**
     * 批量删除入库
     *
     * @param ids 需要删除的入库主键集合
     * @return 结果
     */
    int deleteStorageByIds(Long[] ids);

    /**
     * 删除入库信息
     *
     * @param id 入库主键
     * @return 结果
     */
    int deleteStorageById(Long id);

    List<Storage> reactImportData(List<StorageImport> importList);

    List<StorageDetail> reactProductImportData(List<StorageProductImport> importList);
}
