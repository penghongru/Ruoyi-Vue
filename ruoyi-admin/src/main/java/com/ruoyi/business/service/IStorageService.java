package com.ruoyi.business.service;

import java.util.List;
import com.ruoyi.business.domain.Storage;

/**
 * 贮存Service接口
 * 
 * @author hongru
 * @date 2024-10-01
 */
public interface IStorageService {
    /**
     * 查询贮存
     * 
     * @param id 贮存主键
     * @return 贮存
     */
    Storage selectStorageById(Long id);

    /**
     * 查询贮存列表
     * 
     * @param storage 贮存
     * @return 贮存集合
     */
    List<Storage> selectStorageList(Storage storage);

    /**
     * 新增贮存
     * 
     * @param storage 贮存
     * @return 结果
     */
    int insertStorage(Storage storage);

    /**
     * 批量新增贮存
     *
     * @param storageList 贮存集合
     * @return 结果
     */
    int insertStorageBatch(List<Storage> storageList);

    /**
     * 修改贮存
     * 
     * @param storage 贮存
     * @return 结果
     */
    int updateStorage(Storage storage);

    /**
     * 批量修改贮存
     * 
     * @param storageList 贮存集合
     * @return 结果
     */
    int updateStorageBatch(List<Storage> storageList);

    /**
     * 批量删除贮存
     * 
     * @param ids 需要删除的贮存主键集合
     * @return 结果
     */
    int deleteStorageByIds(Long[] ids);

    /**
     * 删除贮存信息
     * 
     * @param id 贮存主键
     * @return 结果
     */
    int deleteStorageById(Long id);
}
