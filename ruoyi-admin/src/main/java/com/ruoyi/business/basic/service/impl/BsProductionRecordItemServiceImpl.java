package com.ruoyi.business.basic.service.impl;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import javax.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.business.basic.mapper.BsProductionRecordItemMapper;
import com.ruoyi.business.basic.domain.BsProductionRecordItem;
import com.ruoyi.business.basic.service.IBsProductionRecordItemService;

/**
 * 产值记录子表Service业务层处理
 *
 * @author hongru
 * @date 2025-08-09
 */
@Service
public class BsProductionRecordItemServiceImpl implements IBsProductionRecordItemService {
    @Resource
    private BsProductionRecordItemMapper bsProductionRecordItemMapper;

    /**
     * 查询产值记录子表
     *
     * @param id 产值记录子表主键
     * @return 产值记录子表
     */
    @Override
    public BsProductionRecordItem selectBsProductionRecordItemById(Long id) {
        return bsProductionRecordItemMapper.selectBsProductionRecordItemById(id);
    }

    /**
     * 查询产值记录子表列表
     *
     * @param bsProductionRecordItem 产值记录子表
     * @return 产值记录子表
     */
    @Override
    public List<BsProductionRecordItem> selectBsProductionRecordItemList(BsProductionRecordItem bsProductionRecordItem) {
        return bsProductionRecordItemMapper.selectBsProductionRecordItemList(bsProductionRecordItem);
    }

    /**
     * 根据产值记录ID查询子表列表
     *
     * @param productionRecordId 产值记录ID
     * @return 产值记录子表集合
     */
    @Override
    public List<BsProductionRecordItem> selectBsProductionRecordItemByRecordId(Long productionRecordId) {
        return bsProductionRecordItemMapper.selectBsProductionRecordItemByRecordId(productionRecordId);
    }

    /**
     * 新增产值记录子表
     *
     * @param bsProductionRecordItem 产值记录子表
     * @return 结果
     */
    @Override
    public int insertBsProductionRecordItem(BsProductionRecordItem bsProductionRecordItem) {
        // 计算小计金额
        bsProductionRecordItem.calculateTotalValue();
        
        Date nowDate = DateUtils.getNowDate();
        bsProductionRecordItem.setCreateTime(nowDate);
        bsProductionRecordItem.setUpdateTime(nowDate);
        bsProductionRecordItem.setDelFlag("0");
        
        return bsProductionRecordItemMapper.insertBsProductionRecordItem(bsProductionRecordItem);
    }

    /**
     * 批量新增产值记录子表
     *
     * @param itemList 产值记录子表集合
     * @return 结果
     */
    @Override
    @Transactional
    public int insertBsProductionRecordItemBatch(List<BsProductionRecordItem> itemList) {
        Date nowDate = DateUtils.getNowDate();
        for (BsProductionRecordItem item : itemList) {
            // 计算小计金额
            item.calculateTotalValue();
            item.setCreateTime(nowDate);
            item.setUpdateTime(nowDate);
            item.setDelFlag("0");
        }
        return bsProductionRecordItemMapper.insertBsProductionRecordItemBatch(itemList);
    }

    /**
     * 修改产值记录子表
     *
     * @param bsProductionRecordItem 产值记录子表
     * @return 结果
     */
    @Override
    public int updateBsProductionRecordItem(BsProductionRecordItem bsProductionRecordItem) {
        // 计算小计金额
        bsProductionRecordItem.calculateTotalValue();
        bsProductionRecordItem.setUpdateTime(DateUtils.getNowDate());
        return bsProductionRecordItemMapper.updateBsProductionRecordItem(bsProductionRecordItem);
    }

    /**
     * 批量删除产值记录子表
     *
     * @param ids 需要删除的产值记录子表主键
     * @return 结果
     */
    @Override
    public int deleteBsProductionRecordItemByIds(Long[] ids) {
        return bsProductionRecordItemMapper.deleteBsProductionRecordItemByIds(ids);
    }

    /**
     * 删除产值记录子表信息
     *
     * @param id 产值记录子表主键
     * @return 结果
     */
    @Override
    public int deleteBsProductionRecordItemById(Long id) {
        return bsProductionRecordItemMapper.deleteBsProductionRecordItemById(id);
    }

    /**
     * 根据产值记录ID删除子表数据
     *
     * @param productionRecordId 产值记录ID
     * @return 结果
     */
    @Override
    public int deleteBsProductionRecordItemByRecordId(Long productionRecordId) {
        return bsProductionRecordItemMapper.deleteBsProductionRecordItemByRecordId(productionRecordId);
    }

    /**
     * 检查产值记录下是否存在指定产成品
     *
     * @param productionRecordId 产值记录ID
     * @param finishedProductId 产成品ID
     * @return 结果
     */
    @Override
    public boolean checkProductExists(Long productionRecordId, Long finishedProductId) {
        return bsProductionRecordItemMapper.checkProductExists(productionRecordId, finishedProductId) > 0;
    }

    /**
     * 根据产值记录ID和产成品ID查询子表记录
     *
     * @param productionRecordId 产值记录ID
     * @param finishedProductId 产成品ID
     * @return 产值记录子表
     */
    @Override
    public BsProductionRecordItem selectByRecordIdAndProductId(Long productionRecordId, Long finishedProductId) {
        return bsProductionRecordItemMapper.selectByRecordIdAndProductId(productionRecordId, finishedProductId);
    }

    /**
     * 计算产值记录的总金额
     *
     * @param productionRecordId 产值记录ID
     * @return 总金额
     */
    @Override
    public Double calculateTotalValue(Long productionRecordId) {
        return bsProductionRecordItemMapper.calculateTotalValue(productionRecordId);
    }

    /**
     * 保存产值记录子表数据（支持重复数据合并）
     *
     * @param productionRecordId 产值记录ID
     * @param itemList 产值记录子表集合
     * @param operName 操作人
     * @return 结果
     */
    @Override
    @Transactional
    public int saveProductionRecordItems(Long productionRecordId, List<BsProductionRecordItem> itemList, String operName) {
        if (itemList == null || itemList.isEmpty()) {
            return 0;
        }

        Date nowDate = DateUtils.getNowDate();
        
        // 按产成品ID分组，实现重复数据合并
        Map<Long, List<BsProductionRecordItem>> groupedItems = itemList.stream()
                .collect(Collectors.groupingBy(BsProductionRecordItem::getFinishedProductId));

        int result = 0;
        for (Map.Entry<Long, List<BsProductionRecordItem>> entry : groupedItems.entrySet()) {
            Long finishedProductId = entry.getKey();
            List<BsProductionRecordItem> sameProductItems = entry.getValue();
            
            // 合并相同产成品的数量
            BigDecimal totalQuantity = sameProductItems.stream()
                    .map(BsProductionRecordItem::getQuantity)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);
            
            // 取第一个作为基础数据
            BsProductionRecordItem baseItem = sameProductItems.get(0);
            baseItem.setQuantity(totalQuantity);
            baseItem.calculateTotalValue(); // 重新计算小计金额
            
            // 检查是否已存在该产成品
            BsProductionRecordItem existItem = selectByRecordIdAndProductId(productionRecordId, finishedProductId);
            
            if (existItem != null) {
                // 更新现有记录，数量累加
                BigDecimal newQuantity = existItem.getQuantity().add(totalQuantity);
                existItem.setQuantity(newQuantity);
                existItem.calculateTotalValue();
                existItem.setUpdateBy(operName);
                existItem.setUpdateTime(nowDate);
                result += updateBsProductionRecordItem(existItem);
            } else {
                // 新增记录
                baseItem.setProductionRecordId(productionRecordId);
                baseItem.setCreateBy(operName);
                baseItem.setUpdateBy(operName);
                baseItem.setCreateTime(nowDate);
                baseItem.setUpdateTime(nowDate);
                baseItem.setDelFlag("0");
                result += insertBsProductionRecordItem(baseItem);
            }
        }
        
        return result;
    }
}
