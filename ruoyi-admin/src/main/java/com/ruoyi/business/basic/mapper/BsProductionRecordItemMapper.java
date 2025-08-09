package com.ruoyi.business.basic.mapper;

import java.util.List;
import com.ruoyi.business.basic.domain.BsProductionRecordItem;
import org.apache.ibatis.annotations.Param;

/**
 * 产值记录子表Mapper接口
 * 
 * @author hongru
 * @date 2025-08-09
 */
public interface BsProductionRecordItemMapper {
    /**
     * 查询产值记录子表
     * 
     * @param id 产值记录子表主键
     * @return 产值记录子表
     */
    BsProductionRecordItem selectBsProductionRecordItemById(Long id);

    /**
     * 查询产值记录子表列表
     * 
     * @param bsProductionRecordItem 产值记录子表
     * @return 产值记录子表集合
     */
    List<BsProductionRecordItem> selectBsProductionRecordItemList(BsProductionRecordItem bsProductionRecordItem);

    /**
     * 根据产值记录ID查询子表列表
     * 
     * @param productionRecordId 产值记录ID
     * @return 产值记录子表集合
     */
    List<BsProductionRecordItem> selectBsProductionRecordItemByRecordId(Long productionRecordId);

    /**
     * 新增产值记录子表
     * 
     * @param bsProductionRecordItem 产值记录子表
     * @return 结果
     */
    int insertBsProductionRecordItem(BsProductionRecordItem bsProductionRecordItem);

    /**
     * 批量新增产值记录子表
     * 
     * @param itemList 产值记录子表列表
     * @return 结果
     */
    int insertBsProductionRecordItemBatch(List<BsProductionRecordItem> itemList);

    /**
     * 修改产值记录子表
     * 
     * @param bsProductionRecordItem 产值记录子表
     * @return 结果
     */
    int updateBsProductionRecordItem(BsProductionRecordItem bsProductionRecordItem);

    /**
     * 删除产值记录子表
     * 
     * @param id 产值记录子表主键
     * @return 结果
     */
    int deleteBsProductionRecordItemById(Long id);

    /**
     * 批量删除产值记录子表
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteBsProductionRecordItemByIds(Long[] ids);

    /**
     * 根据产值记录ID删除子表数据
     * 
     * @param productionRecordId 产值记录ID
     * @return 结果
     */
    int deleteBsProductionRecordItemByRecordId(Long productionRecordId);

    /**
     * 检查产值记录下是否存在指定产成品
     * 
     * @param productionRecordId 产值记录ID
     * @param finishedProductId 产成品ID
     * @return 结果
     */
    int checkProductExists(@Param("productionRecordId") Long productionRecordId, @Param("finishedProductId") Long finishedProductId);

    /**
     * 根据产值记录ID和产成品ID查询子表记录
     * 
     * @param productionRecordId 产值记录ID
     * @param finishedProductId 产成品ID
     * @return 产值记录子表
     */
    BsProductionRecordItem selectByRecordIdAndProductId(@Param("productionRecordId") Long productionRecordId, @Param("finishedProductId") Long finishedProductId);

    /**
     * 计算产值记录的总金额
     * 
     * @param productionRecordId 产值记录ID
     * @return 总金额
     */
    Double calculateTotalValue(Long productionRecordId);
}
