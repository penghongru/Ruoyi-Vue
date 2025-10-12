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
import com.ruoyi.business.basic.mapper.BsFqcRecordItemMapper;
import com.ruoyi.business.basic.domain.BsFqcRecordItem;
import com.ruoyi.business.basic.service.IBsFqcRecordItemService;

/**
 * FQC不良记录子表Service业务层处理
 *
 * @author ruoyi
 * @date 2025-09-30
 */
@Service
public class BsFqcRecordItemServiceImpl implements IBsFqcRecordItemService {
    @Resource
    private BsFqcRecordItemMapper bsFqcRecordItemMapper;

    /**
     * 查询FQC不良记录子表
     *
     * @param id FQC不良记录子表主键
     * @return FQC不良记录子表
     */
    @Override
    public BsFqcRecordItem selectBsFqcRecordItemById(Long id) {
        return bsFqcRecordItemMapper.selectBsFqcRecordItemById(id);
    }

    /**
     * 查询FQC不良记录子表列表
     *
     * @param bsFqcRecordItem FQC不良记录子表
     * @return FQC不良记录子表
     */
    @Override
    public List<BsFqcRecordItem> selectBsFqcRecordItemList(BsFqcRecordItem bsFqcRecordItem) {
        return bsFqcRecordItemMapper.selectBsFqcRecordItemList(bsFqcRecordItem);
    }

    /**
     * 根据FQC记录ID查询子表列表
     *
     * @param fqcRecordId FQC记录ID
     * @return FQC不良记录子表集合
     */
    @Override
    public List<BsFqcRecordItem> selectBsFqcRecordItemByRecordId(Long fqcRecordId) {
        return bsFqcRecordItemMapper.selectBsFqcRecordItemByRecordId(fqcRecordId);
    }

    /**
     * 新增FQC不良记录子表
     *
     * @param bsFqcRecordItem FQC不良记录子表
     * @return 结果
     */
    @Override
    public int insertBsFqcRecordItem(BsFqcRecordItem bsFqcRecordItem) {
        Date nowDate = DateUtils.getNowDate();
        bsFqcRecordItem.setCreateTime(nowDate);
        bsFqcRecordItem.setUpdateTime(nowDate);
        bsFqcRecordItem.setDelFlag("0");
        
        return bsFqcRecordItemMapper.insertBsFqcRecordItem(bsFqcRecordItem);
    }

    /**
     * 批量新增FQC不良记录子表
     *
     * @param itemList FQC不良记录子表集合
     * @return 结果
     */
    @Override
    @Transactional
    public int insertBsFqcRecordItemBatch(List<BsFqcRecordItem> itemList) {
        Date nowDate = DateUtils.getNowDate();
        for (BsFqcRecordItem item : itemList) {
            item.setCreateTime(nowDate);
            item.setUpdateTime(nowDate);
            item.setDelFlag("0");
        }
        return bsFqcRecordItemMapper.insertBsFqcRecordItemBatch(itemList);
    }

    /**
     * 修改FQC不良记录子表
     *
     * @param bsFqcRecordItem FQC不良记录子表
     * @return 结果
     */
    @Override
    public int updateBsFqcRecordItem(BsFqcRecordItem bsFqcRecordItem) {
        bsFqcRecordItem.setUpdateTime(DateUtils.getNowDate());
        return bsFqcRecordItemMapper.updateBsFqcRecordItem(bsFqcRecordItem);
    }

    /**
     * 批量删除FQC不良记录子表
     *
     * @param ids 需要删除的FQC不良记录子表主键
     * @return 结果
     */
    @Override
    public int deleteBsFqcRecordItemByIds(Long[] ids) {
        return bsFqcRecordItemMapper.deleteBsFqcRecordItemByIds(ids);
    }

    /**
     * 删除FQC不良记录子表信息
     *
     * @param id FQC不良记录子表主键
     * @return 结果
     */
    @Override
    public int deleteBsFqcRecordItemById(Long id) {
        return bsFqcRecordItemMapper.deleteBsFqcRecordItemById(id);
    }

    /**
     * 根据FQC记录ID删除子表数据
     *
     * @param fqcRecordId FQC记录ID
     * @return 结果
     */
    @Override
    public int deleteBsFqcRecordItemByRecordId(Long fqcRecordId) {
        return bsFqcRecordItemMapper.deleteBsFqcRecordItemByRecordId(fqcRecordId);
    }

    /**
     * 检查FQC记录下是否存在指定产成品
     *
     * @param fqcRecordId FQC记录ID
     * @param finishedProductId 产成品ID
     * @return 结果
     */
    @Override
    public boolean checkProductExists(Long fqcRecordId, Long finishedProductId) {
        return bsFqcRecordItemMapper.checkProductExists(fqcRecordId, finishedProductId) > 0;
    }

    /**
     * 根据FQC记录ID和产成品ID查询子表记录
     *
     * @param fqcRecordId FQC记录ID
     * @param finishedProductId 产成品ID
     * @return FQC不良记录子表
     */
    @Override
    public BsFqcRecordItem selectByRecordIdAndProductId(Long fqcRecordId, Long finishedProductId) {
        return bsFqcRecordItemMapper.selectByRecordIdAndProductId(fqcRecordId, finishedProductId);
    }

    /**
     * 保存FQC不良记录子表数据（支持重复数据合并）
     *
     * @param fqcRecordId FQC记录ID
     * @param itemList FQC不良记录子表集合
     * @param operName 操作人
     * @return 结果
     */
    @Override
    @Transactional
    public int saveFqcRecordItems(Long fqcRecordId, List<BsFqcRecordItem> itemList, String operName) {
        if (itemList == null || itemList.isEmpty()) {
            return 0;
        }

        Date nowDate = DateUtils.getNowDate();
        
        // 按产成品ID分组，实现重复数据合并
        Map<Long, List<BsFqcRecordItem>> groupedItems = itemList.stream()
                .collect(Collectors.groupingBy(BsFqcRecordItem::getFinishedProductId));

        int result = 0;
        for (Map.Entry<Long, List<BsFqcRecordItem>> entry : groupedItems.entrySet()) {
            Long finishedProductId = entry.getKey();
            List<BsFqcRecordItem> sameProductItems = entry.getValue();
            
            // 合并相同产成品的数量
            BigDecimal totalQuantity = sameProductItems.stream()
                    .map(BsFqcRecordItem::getQuantity)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);
            
            // 合并总数量
            BigDecimal totalValue = sameProductItems.stream()
                    .map(BsFqcRecordItem::getTotalValue)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);
            
            // 取第一个作为基础数据
            BsFqcRecordItem baseItem = sameProductItems.get(0);
            baseItem.setQuantity(totalQuantity);
            baseItem.setTotalValue(totalValue);
            
            // 检查是否已存在该产成品
            BsFqcRecordItem existItem = selectByRecordIdAndProductId(fqcRecordId, finishedProductId);
            
            if (existItem != null) {
                // 更新现有记录，数量累加
                BigDecimal newQuantity = existItem.getQuantity().add(totalQuantity);
                BigDecimal newTotalValue = existItem.getTotalValue().add(totalValue);
                existItem.setQuantity(newQuantity);
                existItem.setTotalValue(newTotalValue);
                existItem.setUpdateBy(operName);
                existItem.setUpdateTime(nowDate);
                result += updateBsFqcRecordItem(existItem);
            } else {
                // 新增记录
                baseItem.setFqcRecordId(fqcRecordId);
                baseItem.setCreateBy(operName);
                baseItem.setUpdateBy(operName);
                baseItem.setCreateTime(nowDate);
                baseItem.setUpdateTime(nowDate);
                baseItem.setDelFlag("0");
                result += insertBsFqcRecordItem(baseItem);
            }
        }
        
        return result;
    }
}

