package com.ruoyi.business.basic.service.impl;

import com.ruoyi.business.basic.domain.BsDeviceStopRecord;
import com.ruoyi.business.basic.mapper.BsDeviceStopRecordMapper;
import com.ruoyi.business.basic.service.IBsDeviceStopRecordService;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.utils.uuid.Seq;
import com.ruoyi.constants.BelongType;
import com.ruoyi.utils.Belong;
import com.ruoyi.utils.BelongUtil;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.*;

/**
 * 设备停机记录Service业务层处理
 *
 * @author hongru
 * @date 2025-04-24
 */
@Service
public class BsDeviceStopRecordServiceImpl implements IBsDeviceStopRecordService {
    @Resource
    private BsDeviceStopRecordMapper bsDeviceStopRecordMapper;
    @Resource
    private BelongUtil belongUtil;

    /**
     * 查询设备停机记录
     *
     * @param id 设备停机记录主键
     * @return 设备停机记录
     */
    @Override
    public BsDeviceStopRecord selectBsDeviceStopRecordById(Long id) {
        return bsDeviceStopRecordMapper.selectBsDeviceStopRecordById(id);
    }

    /**
     * 查询设备停机记录列表
     *
     * @param bsDeviceStopRecord 设备停机记录
     * @return 设备停机记录
     */
    @Override
    public List<BsDeviceStopRecord> selectBsDeviceStopRecordList(BsDeviceStopRecord bsDeviceStopRecord) {
        return bsDeviceStopRecordMapper.selectBsDeviceStopRecordList(bsDeviceStopRecord);
    }

    /**
     * 新增设备停机记录
     *
     * @param bsDeviceStopRecord 设备停机记录
     * @return 结果
     */
    @Override
    public int insertBsDeviceStopRecord(BsDeviceStopRecord bsDeviceStopRecord) {
        Long customerId = null;
        Long agentId = null;
        Belong belong = belongUtil.getBelong();
        if (BelongType.END_CUSTOMER.equals(belong.getBelongType())) {
            customerId = belong.getEndCustomer().getId();
        } else if (BelongType.AGENT.equals(belong.getBelongType())) {
            agentId = belong.getAgent().getId();
        }
        bsDeviceStopRecord.setCustomerId(customerId);
        bsDeviceStopRecord.setAgentId(agentId);
        bsDeviceStopRecord.setCode(Seq.getId());
        return bsDeviceStopRecordMapper.insertBsDeviceStopRecord(bsDeviceStopRecord);
    }

    /**
     * 批量新增设备停机记录
     *
     * @param bsDeviceStopRecordList 设备停机记录集合
     * @return 结果
     */
    @Override
    public int insertBsDeviceStopRecordBatch(List<BsDeviceStopRecord> bsDeviceStopRecordList) {
        // 批量处理，统一设置归属信息
        Long customerId = null;
        Long agentId = null;
        Belong belong = belongUtil.getBelong();
        if (BelongType.END_CUSTOMER.equals(belong.getBelongType())) {
            customerId = belong.getEndCustomer().getId();
        } else if (BelongType.AGENT.equals(belong.getBelongType())) {
            agentId = belong.getAgent().getId();
        }

        // 批量设置基础信息
        int result = 0;
        for (BsDeviceStopRecord bsDeviceStopRecord : bsDeviceStopRecordList) {
            bsDeviceStopRecord.setCustomerId(customerId);
            bsDeviceStopRecord.setAgentId(agentId);
            bsDeviceStopRecord.setCode(Seq.getId());
            result += bsDeviceStopRecordMapper.insertBsDeviceStopRecord(bsDeviceStopRecord);
        }
        return result;
    }



    /**
     * 修改设备停机记录
     *
     * @param bsDeviceStopRecord 设备停机记录
     * @return 结果
     */
    @Override
    public int updateBsDeviceStopRecord(BsDeviceStopRecord bsDeviceStopRecord) {
        return bsDeviceStopRecordMapper.updateBsDeviceStopRecord(bsDeviceStopRecord);
    }

    @Transactional
    @Override
    public int updateBsDeviceStopRecordBatch(List<BsDeviceStopRecord> bsDeviceStopRecordList) {
        return StreamUtil.of(bsDeviceStopRecordList)
                .mapToInt(this::updateBsDeviceStopRecord)
                .sum();
    }

    /**
     * 批量删除设备停机记录
     *
     * @param ids 需要删除的设备停机记录主键
     * @return 结果
     */
    @Override
    public int deleteBsDeviceStopRecordByIds(Long[] ids) {
        return bsDeviceStopRecordMapper.deleteBsDeviceStopRecordByIds(ids);
    }

    /**
     * 删除设备停机记录信息
     *
     * @param id 设备停机记录主键
     * @return 结果
     */
    @Override
    public int deleteBsDeviceStopRecordById(Long id) {
        return bsDeviceStopRecordMapper.deleteBsDeviceStopRecordById(id);
    }

    @Override
    public Long getDeviceStopTime(List<Long> deviceIds, String timeStart, String timeEnd) {
        return Optional.ofNullable(bsDeviceStopRecordMapper.getDeviceStopTime(deviceIds, timeStart, timeEnd)).orElse(0L);
    }

    @Override
    public List<Map<String, String>> selectBsDeviceStopRecordByTimeRange(List<Long> deviceIds, String timeStart, String timeEnd) {
        List<BsDeviceStopRecord> records = bsDeviceStopRecordMapper.selectBsDeviceStopRecordByTimeRange(deviceIds, timeStart, timeEnd);
        Map<String, Long> stopTimeMap = new HashMap<>();
        for (BsDeviceStopRecord record : records) {
            String recordDay = DateUtils.parseDateToStr("yyyy-MM-dd", record.getRecordTime());
            if (!stopTimeMap.containsKey(recordDay)) {
                stopTimeMap.put(recordDay, 0L);
            }
            Long stopTime = stopTimeMap.get(recordDay);
            stopTime += (record.getEndTime().getTime() - record.getStartTime().getTime()) * (1 + Optional.of(record).map(BsDeviceStopRecord::getLinkCount).orElse(0L));
            stopTimeMap.put(recordDay, stopTime);
        }
        List<Map<String, String>> stopTimeResult = new ArrayList<>();
        for (Map.Entry<String, Long> data : stopTimeMap.entrySet()) {
            Map<String, String> map = new HashMap<>();
            map.put("time", data.getKey());
            map.put("value", String.valueOf(data.getValue() / 1000));
            stopTimeResult.add(map);
        }
        return stopTimeResult;
    }

    @Override
    public List<BsDeviceStopRecord> selectBsDeviceStopRecordByRange(List<Long> deviceIds, String start, String end) {
        return bsDeviceStopRecordMapper.selectBsDeviceStopRecordByTimeRange(deviceIds, start, end);
    }
}
