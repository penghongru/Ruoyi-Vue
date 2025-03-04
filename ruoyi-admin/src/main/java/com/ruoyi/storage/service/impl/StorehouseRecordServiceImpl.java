package com.ruoyi.storage.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.storage.mapper.StorehouseRecordMapper;
import com.ruoyi.storage.domain.StorehouseRecord;
import com.ruoyi.storage.service.IStorehouseRecordService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 出入库明细Service业务层处理
 *
 * @author hongru
 * @date 2025-03-04
 */
@Service
public class StorehouseRecordServiceImpl implements IStorehouseRecordService {
    @Resource
    private StorehouseRecordMapper storehouseRecordMapper;

    /**
     * 查询出入库明细
     *
     * @param id 出入库明细主键
     * @return 出入库明细
     */
    @Override
    public StorehouseRecord selectStorehouseRecordById(Long id) {
        return storehouseRecordMapper.selectStorehouseRecordById(id);
    }

    /**
     * 查询出入库明细列表
     *
     * @param storehouseRecord 出入库明细
     * @return 出入库明细
     */
    @Override
    public List<StorehouseRecord> selectStorehouseRecordList(StorehouseRecord storehouseRecord) {
        return storehouseRecordMapper.selectStorehouseRecordList(storehouseRecord);
    }

    /**
     * 新增出入库明细
     *
     * @param storehouseRecord 出入库明细
     * @return 结果
     */
    @Override
    public int insertStorehouseRecord(StorehouseRecord storehouseRecord) {
        return storehouseRecordMapper.insertStorehouseRecord(storehouseRecord);
    }

    @Transactional
    @Override
    public int insertStorehouseRecordBatch(List<StorehouseRecord> storehouseRecordList) {
        return StreamUtil.of(storehouseRecordList)
                .mapToInt(this::insertStorehouseRecord)
                .sum();
    }

    /**
     * 修改出入库明细
     *
     * @param storehouseRecord 出入库明细
     * @return 结果
     */
    @Override
    public int updateStorehouseRecord(StorehouseRecord storehouseRecord) {
        return storehouseRecordMapper.updateStorehouseRecord(storehouseRecord);
    }

    @Transactional
    @Override
    public int updateStorehouseRecordBatch(List<StorehouseRecord> storehouseRecordList) {
        return StreamUtil.of(storehouseRecordList)
                .mapToInt(this::updateStorehouseRecord)
                .sum();
    }

    /**
     * 批量删除出入库明细
     *
     * @param ids 需要删除的出入库明细主键
     * @return 结果
     */
    @Override
    public int deleteStorehouseRecordByIds(Long[] ids) {
        return storehouseRecordMapper.deleteStorehouseRecordByIds(ids);
    }

    /**
     * 删除出入库明细信息
     *
     * @param id 出入库明细主键
     * @return 结果
     */
    @Override
    public int deleteStorehouseRecordById(Long id) {
        return storehouseRecordMapper.deleteStorehouseRecordById(id);
    }
}
