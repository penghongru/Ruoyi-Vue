package com.ruoyi.business.service.impl;

import com.ruoyi.basic.service.IHwPlatformConfigService;
import com.ruoyi.basic.service.PlatformActionService;
import com.ruoyi.business.domain.OutboundRecord;
import com.ruoyi.business.domain.WarehouseRecord;
import com.ruoyi.business.domain.WarehouseRecordWrapper;
import com.ruoyi.business.mapper.OutboundRecordMapper;
import com.ruoyi.business.mapper.WarehouseRecordMapper;
import com.ruoyi.business.service.IWarehouseRecordService;
import com.ruoyi.common.utils.StreamUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * 入库记录Service业务层处理
 *
 * @author hongru
 * @date 2024-10-01
 */
@Service
public class WarehouseRecordServiceImpl implements IWarehouseRecordService {
    private static final Logger log = LoggerFactory.getLogger(WarehouseRecordServiceImpl.class);

    @Resource
    private WarehouseRecordMapper warehouseRecordMapper;
    @Resource
    private OutboundRecordMapper outboundRecordMapper;
    @Resource
    private PlatformActionService platformActionService;
    @Resource
    private IHwPlatformConfigService platformConfigService;

    /**
     * 查询入库记录
     *
     * @param id 入库记录主键
     * @return 入库记录
     */
    @Override
    public WarehouseRecordWrapper selectWarehouseRecordById(Long id) {
        WarehouseRecordWrapper wrapper = new WarehouseRecordWrapper(warehouseRecordMapper.selectWarehouseRecordById(id));
        OutboundRecord query = new OutboundRecord();
        query.setRecordId(wrapper.getId());
        List<OutboundRecord> outboundRecords = outboundRecordMapper.selectOutboundRecordList(query);
        wrapper.setOutbound(outboundRecords != null && !outboundRecords.isEmpty());
        return wrapper;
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
        warehouseRecord.setPlatformConfigId(platformConfigService.getCurrentPlatformId());

        // 先保存本地数据（在事务中）
        int row = insertWarehouseRecordToDb(warehouseRecord);

        // 省平台上报（如果失败会删除本地数据并抛出异常给前端）
        if (row == 1 && "0".equals(warehouseRecord.getType())) {
            try {
                platformActionService.uploadWeightInfo(warehouseRecord.getId());
            } catch (Exception e) {
                // 上报失败，删除刚才保存的数据，避免用户使用上报失败的数据打印标签
                log.error("省平台上报失败，删除入库记录ID: {}, 错误: {}", warehouseRecord.getId(), e.getMessage());
                warehouseRecordMapper.deleteWarehouseRecordById(warehouseRecord.getId());
                // 重新抛出异常给前端
                throw e;
            }
        }
        return row;
    }

    /**
     * 保存入库记录到数据库（事务方法）
     *
     * @param warehouseRecord 入库记录
     * @return 结果
     */
    @Transactional
    public int insertWarehouseRecordToDb(WarehouseRecord warehouseRecord) {
        return warehouseRecordMapper.insertWarehouseRecord(warehouseRecord);
    }
    @Override
    public WarehouseRecord insertWarehouseRecordAndReturn(WarehouseRecord warehouseRecord) {
        warehouseRecord.setPlatformConfigId(platformConfigService.getCurrentPlatformId());

        // 先保存本地数据（在事务中）
        int row = insertWarehouseRecordToDb(warehouseRecord);

        // 省平台上报（如果失败会删除本地数据并抛出异常给前端）
        if (row == 1 && "0".equals(warehouseRecord.getType())) {
            try {
                platformActionService.uploadWeightInfo(warehouseRecord.getId());
            } catch (Exception e) {
                // 上报失败，删除刚才保存的数据，避免用户使用上报失败的数据打印标签
                log.error("省平台上报失败，删除入库记录ID: {}, 错误: {}", warehouseRecord.getId(), e.getMessage());
                warehouseRecordMapper.deleteWarehouseRecordById(warehouseRecord.getId());
                // 重新抛出异常给前端
                throw e;
            }
        }
        return warehouseRecord;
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

    @Override
    public List<Map<String, Object>> realTimeStorage(Long currentPlatformId) {
        return warehouseRecordMapper.realTimeStorage(currentPlatformId);
    }

    @Override
    public List<Map<String, Object>> sumGenerate(Date start, Date end, long platformConfigId) {
        return warehouseRecordMapper.sumGenerate(start, end, platformConfigId);
    }

    @Override
    public List<Map<String, Object>> sumWarehouse(Date start, Date end, long platformConfigId) {
        return warehouseRecordMapper.sumWarehouse(start, end, platformConfigId);
    }

    @Override
    public List<Map<String, Object>> sumStorage(Date start, Date end, long platformConfigId) {
        return warehouseRecordMapper.sumStorage(start, end, platformConfigId);
    }

}
