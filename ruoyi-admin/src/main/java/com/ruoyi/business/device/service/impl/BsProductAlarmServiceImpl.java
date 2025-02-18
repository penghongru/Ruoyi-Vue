package com.ruoyi.business.device.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.business.device.mapper.BsProductAlarmMapper;
import com.ruoyi.business.device.domain.BsProductAlarm;
import com.ruoyi.business.device.service.IBsProductAlarmService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 产品报警Service业务层处理
 *
 * @author hongru
 * @date 2025-02-18
 */
@Service
public class BsProductAlarmServiceImpl implements IBsProductAlarmService {
    @Resource
    private BsProductAlarmMapper bsProductAlarmMapper;

    /**
     * 查询产品报警
     *
     * @param id 产品报警主键
     * @return 产品报警
     */
    @Override
    public BsProductAlarm selectBsProductAlarmById(Long id) {
        return bsProductAlarmMapper.selectBsProductAlarmById(id);
    }

    /**
     * 查询产品报警列表
     *
     * @param bsProductAlarm 产品报警
     * @return 产品报警
     */
    @Override
    public List<BsProductAlarm> selectBsProductAlarmList(BsProductAlarm bsProductAlarm) {
        return bsProductAlarmMapper.selectBsProductAlarmList(bsProductAlarm);
    }

    /**
     * 新增产品报警
     *
     * @param bsProductAlarm 产品报警
     * @return 结果
     */
    @Override
    public int insertBsProductAlarm(BsProductAlarm bsProductAlarm) {
        return bsProductAlarmMapper.insertBsProductAlarm(bsProductAlarm);
    }

    @Transactional
    @Override
    public int insertBsProductAlarmBatch(List<BsProductAlarm> bsProductAlarmList) {
        return StreamUtil.of(bsProductAlarmList)
                .mapToInt(this::insertBsProductAlarm)
                .sum();
    }

    /**
     * 修改产品报警
     *
     * @param bsProductAlarm 产品报警
     * @return 结果
     */
    @Override
    public int updateBsProductAlarm(BsProductAlarm bsProductAlarm) {
        return bsProductAlarmMapper.updateBsProductAlarm(bsProductAlarm);
    }

    @Transactional
    @Override
    public int updateBsProductAlarmBatch(List<BsProductAlarm> bsProductAlarmList) {
        return StreamUtil.of(bsProductAlarmList)
                .mapToInt(this::updateBsProductAlarm)
                .sum();
    }

    /**
     * 批量删除产品报警
     *
     * @param ids 需要删除的产品报警主键
     * @return 结果
     */
    @Override
    public int deleteBsProductAlarmByIds(Long[] ids) {
        return bsProductAlarmMapper.deleteBsProductAlarmByIds(ids);
    }

    /**
     * 删除产品报警信息
     *
     * @param id 产品报警主键
     * @return 结果
     */
    @Override
    public int deleteBsProductAlarmById(Long id) {
        return bsProductAlarmMapper.deleteBsProductAlarmById(id);
    }
}
