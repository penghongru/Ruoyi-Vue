package com.ruoyi.business.basic.service;

import java.util.List;
import com.ruoyi.business.basic.domain.BsFqcRecordItem;

/**
 * FQC不良记录子表Service接口
 * 
 * @author ruoyi
 * @date 2025-09-30
 */
public interface IBsFqcRecordItemService {
    /**
     * 查询FQC不良记录子表
     * 
     * @param id FQC不良记录子表主键
     * @return FQC不良记录子表
     */
    BsFqcRecordItem selectBsFqcRecordItemById(Long id);

    /**
     * 查询FQC不良记录子表列表
     * 
     * @param bsFqcRecordItem FQC不良记录子表
     * @return FQC不良记录子表集合
     */
    List<BsFqcRecordItem> selectBsFqcRecordItemList(BsFqcRecordItem bsFqcRecordItem);

    /**
     * 根据FQC记录ID查询子表列表
     * 
     * @param fqcRecordId FQC记录ID
     * @return FQC不良记录子表集合
     */
    List<BsFqcRecordItem> selectBsFqcRecordItemByRecordId(Long fqcRecordId);

    /**
     * 新增FQC不良记录子表
     * 
     * @param bsFqcRecordItem FQC不良记录子表
     * @return 结果
     */
    int insertBsFqcRecordItem(BsFqcRecordItem bsFqcRecordItem);

    /**
     * 批量新增FQC不良记录子表
     *
     * @param itemList FQC不良记录子表集合
     * @return 结果
     */
    int insertBsFqcRecordItemBatch(List<BsFqcRecordItem> itemList);

    /**
     * 修改FQC不良记录子表
     * 
     * @param bsFqcRecordItem FQC不良记录子表
     * @return 结果
     */
    int updateBsFqcRecordItem(BsFqcRecordItem bsFqcRecordItem);

    /**
     * 批量删除FQC不良记录子表
     * 
     * @param ids 需要删除的FQC不良记录子表主键集合
     * @return 结果
     */
    int deleteBsFqcRecordItemByIds(Long[] ids);

    /**
     * 删除FQC不良记录子表信息
     * 
     * @param id FQC不良记录子表主键
     * @return 结果
     */
    int deleteBsFqcRecordItemById(Long id);

    /**
     * 根据FQC记录ID删除子表数据
     * 
     * @param fqcRecordId FQC记录ID
     * @return 结果
     */
    int deleteBsFqcRecordItemByRecordId(Long fqcRecordId);

    /**
     * 检查FQC记录下是否存在指定产成品
     * 
     * @param fqcRecordId FQC记录ID
     * @param finishedProductId 产成品ID
     * @return 结果
     */
    boolean checkProductExists(Long fqcRecordId, Long finishedProductId);

    /**
     * 根据FQC记录ID和产成品ID查询子表记录
     * 
     * @param fqcRecordId FQC记录ID
     * @param finishedProductId 产成品ID
     * @return FQC不良记录子表
     */
    BsFqcRecordItem selectByRecordIdAndProductId(Long fqcRecordId, Long finishedProductId);

    /**
     * 保存FQC不良记录子表数据（支持重复数据合并）
     * 
     * @param fqcRecordId FQC记录ID
     * @param itemList FQC不良记录子表集合
     * @param operName 操作人
     * @return 结果
     */
    int saveFqcRecordItems(Long fqcRecordId, List<BsFqcRecordItem> itemList, String operName);
}

