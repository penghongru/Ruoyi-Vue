package com.ruoyi.business.storage.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import java.util.ArrayList;
import com.ruoyi.common.utils.StringUtils;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.business.storage.domain.HwTransferRecord;
import com.ruoyi.business.storage.mapper.HwStorageRecordMapper;
import com.ruoyi.business.storage.domain.HwStorageRecord;
import com.ruoyi.business.storage.service.IHwStorageRecordService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 入库记录Service业务层处理
 *
 * @author hongru
 * @date 2024-09-05
 */
@Service
public class HwStorageRecordServiceImpl implements IHwStorageRecordService {
    @Resource
    private HwStorageRecordMapper hwStorageRecordMapper;

    /**
     * 查询入库记录
     *
     * @param id 入库记录主键
     * @return 入库记录
     */
    @Override
    public HwStorageRecord selectHwStorageRecordById(Long id) {
        return hwStorageRecordMapper.selectHwStorageRecordById(id);
    }

    /**
     * 查询入库记录列表
     *
     * @param hwStorageRecord 入库记录
     * @return 入库记录
     */
    @Override
    public List<HwStorageRecord> selectHwStorageRecordList(HwStorageRecord hwStorageRecord) {
        return hwStorageRecordMapper.selectHwStorageRecordList(hwStorageRecord);
    }

    /**
     * 新增入库记录
     *
     * @param hwStorageRecord 入库记录
     * @return 结果
     */
    @Transactional
    @Override
    public int insertHwStorageRecord(HwStorageRecord hwStorageRecord) {
        int rows = hwStorageRecordMapper.insertHwStorageRecord(hwStorageRecord);
        insertHwTransferRecord(hwStorageRecord);
        return rows;
    }

    @Transactional
    @Override
    public int insertHwStorageRecordBatch(List<HwStorageRecord> hwStorageRecordList) {
        return StreamUtil.of(hwStorageRecordList)
                .mapToInt(this::insertHwStorageRecord)
                .sum();
    }

    /**
     * 修改入库记录
     *
     * @param hwStorageRecord 入库记录
     * @return 结果
     */
    @Transactional
    @Override
    public int updateHwStorageRecord(HwStorageRecord hwStorageRecord) {
        hwStorageRecordMapper.deleteHwTransferRecordByStorageReportId(hwStorageRecord.getId());
        insertHwTransferRecord(hwStorageRecord);
        return hwStorageRecordMapper.updateHwStorageRecord(hwStorageRecord);
    }

    @Transactional
    @Override
    public int updateHwStorageRecordBatch(List<HwStorageRecord> hwStorageRecordList) {
        return StreamUtil.of(hwStorageRecordList)
                .mapToInt(this::updateHwStorageRecord)
                .sum();
    }

    /**
     * 批量删除入库记录
     *
     * @param ids 需要删除的入库记录主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteHwStorageRecordByIds(Long[] ids) {
        hwStorageRecordMapper.deleteHwTransferRecordByStorageReportIds(ids);
        return hwStorageRecordMapper.deleteHwStorageRecordByIds(ids);
    }

    /**
     * 删除入库记录信息
     *
     * @param id 入库记录主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteHwStorageRecordById(Long id) {
        hwStorageRecordMapper.deleteHwTransferRecordByStorageReportId(id);
        return hwStorageRecordMapper.deleteHwStorageRecordById(id);
    }

    /**
     * 新增转移记录信息
     *
     * @param hwStorageRecord 入库记录对象
     */
    public void insertHwTransferRecord(HwStorageRecord hwStorageRecord) {
        List<HwTransferRecord> hwTransferRecordList = hwStorageRecord.getHwTransferRecordList();
        Long id = hwStorageRecord.getId();
        if (StringUtils.isNotNull(hwTransferRecordList)) {
            List<HwTransferRecord> list = new ArrayList<HwTransferRecord>();
            for (HwTransferRecord hwTransferRecord : hwTransferRecordList) {
                hwTransferRecord.setStorageReportId(id);
                hwTransferRecord.setCreateBy(hwStorageRecord.getCreateBy());
                hwTransferRecord.setCreateTime(hwStorageRecord.getCreateTime());
                hwTransferRecord.setUpdateBy(hwStorageRecord.getUpdateBy());
                hwTransferRecord.setUpdateTime(hwStorageRecord.getUpdateTime());
                list.add(hwTransferRecord);
            }
            if (!list.isEmpty()) {
                hwStorageRecordMapper.batchHwTransferRecord(list);
            }
        }
    }
}
