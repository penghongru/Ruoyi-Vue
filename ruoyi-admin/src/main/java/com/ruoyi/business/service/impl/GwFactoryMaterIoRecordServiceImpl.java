package com.ruoyi.business.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.business.mapper.GwFactoryMaterIoRecordMapper;
import com.ruoyi.business.domain.GwFactoryMaterIoRecord;
import com.ruoyi.business.service.IGwFactoryMaterIoRecordService;

import javax.annotation.Resource;

import org.springframework.transaction.annotation.Transactional;

/**
 * 工厂生产物料出入库记录Service业务层处理
 *
 * @author hongru
 * @date 2025-02-15
 */
@Service
public class GwFactoryMaterIoRecordServiceImpl implements IGwFactoryMaterIoRecordService {
    @Resource
    private GwFactoryMaterIoRecordMapper gwFactoryMaterIoRecordMapper;

    /**
     * 查询工厂生产物料出入库记录
     *
     * @param id 工厂生产物料出入库记录主键
     * @return 工厂生产物料出入库记录
     */
    @Override
    public GwFactoryMaterIoRecord selectGwFactoryMaterIoRecordById(Long id) {
        return gwFactoryMaterIoRecordMapper.selectGwFactoryMaterIoRecordById(id);
    }

    /**
     * 查询工厂生产物料出入库记录列表
     *
     * @param gwFactoryMaterIoRecord 工厂生产物料出入库记录
     * @return 工厂生产物料出入库记录
     */
    @Override
    public List<GwFactoryMaterIoRecord> selectGwFactoryMaterIoRecordList(GwFactoryMaterIoRecord gwFactoryMaterIoRecord) {
        return gwFactoryMaterIoRecordMapper.selectGwFactoryMaterIoRecordList(gwFactoryMaterIoRecord);
    }

    /**
     * 新增工厂生产物料出入库记录
     *
     * @param gwFactoryMaterIoRecord 工厂生产物料出入库记录
     * @return 结果
     */
    @Override
    public int insertGwFactoryMaterIoRecord(GwFactoryMaterIoRecord gwFactoryMaterIoRecord) {
        return gwFactoryMaterIoRecordMapper.insertGwFactoryMaterIoRecord(gwFactoryMaterIoRecord);
    }

    @Transactional
    @Override
    public int insertGwFactoryMaterIoRecordBatch(List<GwFactoryMaterIoRecord> gwFactoryMaterIoRecordList) {
        return StreamUtil.of(gwFactoryMaterIoRecordList)
                .mapToInt(this::insertGwFactoryMaterIoRecord)
                .sum();
    }

    /**
     * 修改工厂生产物料出入库记录
     *
     * @param gwFactoryMaterIoRecord 工厂生产物料出入库记录
     * @return 结果
     */
    @Override
    public int updateGwFactoryMaterIoRecord(GwFactoryMaterIoRecord gwFactoryMaterIoRecord) {
        return gwFactoryMaterIoRecordMapper.updateGwFactoryMaterIoRecord(gwFactoryMaterIoRecord);
    }

    @Transactional
    @Override
    public int updateGwFactoryMaterIoRecordBatch(List<GwFactoryMaterIoRecord> gwFactoryMaterIoRecordList) {
        return StreamUtil.of(gwFactoryMaterIoRecordList)
                .mapToInt(this::updateGwFactoryMaterIoRecord)
                .sum();
    }

    /**
     * 批量删除工厂生产物料出入库记录
     *
     * @param ids 需要删除的工厂生产物料出入库记录主键
     * @return 结果
     */
    @Override
    public int deleteGwFactoryMaterIoRecordByIds(Long[] ids) {
        return gwFactoryMaterIoRecordMapper.deleteGwFactoryMaterIoRecordByIds(ids);
    }

    /**
     * 删除工厂生产物料出入库记录信息
     *
     * @param id 工厂生产物料出入库记录主键
     * @return 结果
     */
    @Override
    public int deleteGwFactoryMaterIoRecordById(Long id) {
        return gwFactoryMaterIoRecordMapper.deleteGwFactoryMaterIoRecordById(id);
    }

    @Override
    public Double sumIncome(GwFactoryMaterIoRecord gwFactoryMaterIoRecord) {
        return gwFactoryMaterIoRecordMapper.sumIncome(gwFactoryMaterIoRecord);
    }

    @Override
    public Double sumOutgo(GwFactoryMaterIoRecord gwFactoryMaterIoRecord) {
        return gwFactoryMaterIoRecordMapper.sumOutgo(gwFactoryMaterIoRecord);
    }

    @Override
    public Double sumReturned(GwFactoryMaterIoRecord gwFactoryMaterIoRecord) {
        return gwFactoryMaterIoRecordMapper.sumReturned(gwFactoryMaterIoRecord);
    }

    @Override
    public Double sumStock(GwFactoryMaterIoRecord gwFactoryMaterIoRecord) {
        return gwFactoryMaterIoRecordMapper.sumStock(gwFactoryMaterIoRecord);
    }

    @Override
    public Double sumValue(GwFactoryMaterIoRecord gwFactoryMaterIoRecord) {
        return gwFactoryMaterIoRecordMapper.sumValue(gwFactoryMaterIoRecord);
    }

}
