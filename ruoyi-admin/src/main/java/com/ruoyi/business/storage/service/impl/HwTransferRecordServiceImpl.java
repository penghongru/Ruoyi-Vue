package com.ruoyi.business.storage.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.business.storage.mapper.HwTransferRecordMapper;
import com.ruoyi.business.storage.domain.HwTransferRecord;
import com.ruoyi.business.storage.service.IHwTransferRecordService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 转移记录Service业务层处理
 *
 * @author hongru
 * @date 2024-09-05
 */
@Service
public class HwTransferRecordServiceImpl implements IHwTransferRecordService {
    @Resource
    private HwTransferRecordMapper hwTransferRecordMapper;

    /**
     * 查询转移记录
     *
     * @param id 转移记录主键
     * @return 转移记录
     */
    @Override
    public HwTransferRecord selectHwTransferRecordById(Long id) {
        return hwTransferRecordMapper.selectHwTransferRecordById(id);
    }

    /**
     * 查询转移记录列表
     *
     * @param hwTransferRecord 转移记录
     * @return 转移记录
     */
    @Override
    public List<HwTransferRecord> selectHwTransferRecordList(HwTransferRecord hwTransferRecord) {
        return hwTransferRecordMapper.selectHwTransferRecordList(hwTransferRecord);
    }

    /**
     * 新增转移记录
     *
     * @param hwTransferRecord 转移记录
     * @return 结果
     */
    @Override
    public int insertHwTransferRecord(HwTransferRecord hwTransferRecord) {
        return hwTransferRecordMapper.insertHwTransferRecord(hwTransferRecord);
    }

    @Transactional
    @Override
    public int insertHwTransferRecordBatch(List<HwTransferRecord> hwTransferRecordList) {
        return StreamUtil.of(hwTransferRecordList)
                .mapToInt(this::insertHwTransferRecord)
                .sum();
    }

    /**
     * 修改转移记录
     *
     * @param hwTransferRecord 转移记录
     * @return 结果
     */
    @Override
    public int updateHwTransferRecord(HwTransferRecord hwTransferRecord) {
        return hwTransferRecordMapper.updateHwTransferRecord(hwTransferRecord);
    }

    @Transactional
    @Override
    public int updateHwTransferRecordBatch(List<HwTransferRecord> hwTransferRecordList) {
        return StreamUtil.of(hwTransferRecordList)
                .mapToInt(this::updateHwTransferRecord)
                .sum();
    }

    /**
     * 批量删除转移记录
     *
     * @param ids 需要删除的转移记录主键
     * @return 结果
     */
    @Override
    public int deleteHwTransferRecordByIds(Long[] ids) {
        return hwTransferRecordMapper.deleteHwTransferRecordByIds(ids);
    }

    /**
     * 删除转移记录信息
     *
     * @param id 转移记录主键
     * @return 结果
     */
    @Override
    public int deleteHwTransferRecordById(Long id) {
        return hwTransferRecordMapper.deleteHwTransferRecordById(id);
    }
}
