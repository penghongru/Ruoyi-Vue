package com.ruoyi.business.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.business.mapper.WarehouseRecordMapper;
import com.ruoyi.business.domain.WarehouseRecord;
import com.ruoyi.business.service.IWarehouseRecordService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 入库记录Service业务层处理
 *
 * @author hongru
 * @date 2024-10-01
 */
@Service
public class WarehouseRecordServiceImpl implements IWarehouseRecordService {
    @Resource
    private WarehouseRecordMapper warehouseRecordMapper;

    /**
     * 查询入库记录
     *
     * @param id 入库记录主键
     * @return 入库记录
     */
    @Override
    public WarehouseRecord selectWarehouseRecordById(Long id) {
        return warehouseRecordMapper.selectWarehouseRecordById(id);
    }

    /**
     * 查询入库记录列表
     *
     * @param warehouseRecord 入库记录
     * @return 入库记录
     */
    @Override
    public List<WarehouseRecord> selectWarehouseRecordList(WarehouseRecord warehouseRecord) {
        return warehouseRecordMapper.selectWarehouseRecordList(warehouseRecord);
    }

    /**
     * 新增入库记录
     *
     * @param warehouseRecord 入库记录
     * @return 结果
     */
    @Override
    public int insertWarehouseRecord(WarehouseRecord warehouseRecord) {
        return warehouseRecordMapper.insertWarehouseRecord(warehouseRecord);
    }

    @Transactional
    @Override
    public int insertWarehouseRecordBatch(List<WarehouseRecord> warehouseRecordList) {
        return StreamUtil.of(warehouseRecordList)
                .mapToInt(this::insertWarehouseRecord)
                .sum();
    }

    /**
     * 修改入库记录
     *
     * @param warehouseRecord 入库记录
     * @return 结果
     */
    @Override
    public int updateWarehouseRecord(WarehouseRecord warehouseRecord) {
        return warehouseRecordMapper.updateWarehouseRecord(warehouseRecord);
    }

    @Transactional
    @Override
    public int updateWarehouseRecordBatch(List<WarehouseRecord> warehouseRecordList) {
        return StreamUtil.of(warehouseRecordList)
                .mapToInt(this::updateWarehouseRecord)
                .sum();
    }

    /**
     * 批量删除入库记录
     *
     * @param ids 需要删除的入库记录主键
     * @return 结果
     */
    @Override
    public int deleteWarehouseRecordByIds(Long[] ids) {
        return warehouseRecordMapper.deleteWarehouseRecordByIds(ids);
    }

    /**
     * 删除入库记录信息
     *
     * @param id 入库记录主键
     * @return 结果
     */
    @Override
    public int deleteWarehouseRecordById(Long id) {
        return warehouseRecordMapper.deleteWarehouseRecordById(id);
    }
}
