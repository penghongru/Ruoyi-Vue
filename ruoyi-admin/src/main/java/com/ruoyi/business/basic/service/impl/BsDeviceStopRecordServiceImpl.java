package com.ruoyi.business.basic.service.impl;

import java.util.List;
import java.util.Optional;

import com.ruoyi.common.utils.uuid.Seq;
import com.ruoyi.constants.BelongType;
import com.ruoyi.utils.Belong;
import com.ruoyi.utils.BelongUtil;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.business.basic.mapper.BsDeviceStopRecordMapper;
import com.ruoyi.business.basic.domain.BsDeviceStopRecord;
import com.ruoyi.business.basic.service.IBsDeviceStopRecordService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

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

    @Transactional
    @Override
    public int insertBsDeviceStopRecordBatch(List<BsDeviceStopRecord> bsDeviceStopRecordList) {
        return StreamUtil.of(bsDeviceStopRecordList)
                .mapToInt(this::insertBsDeviceStopRecord)
                .sum();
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
}
