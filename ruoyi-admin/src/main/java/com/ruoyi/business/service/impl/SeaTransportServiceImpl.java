package com.ruoyi.business.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import java.util.ArrayList;
import com.ruoyi.common.utils.StringUtils;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.business.domain.SeaTransportFee;
import com.ruoyi.business.mapper.SeaTransportMapper;
import com.ruoyi.business.domain.SeaTransport;
import com.ruoyi.business.service.ISeaTransportService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 海运公司Service业务层处理
 *
 * @author hongru
 * @date 2025-03-02
 */
@Service
public class SeaTransportServiceImpl implements ISeaTransportService {
    @Resource
    private SeaTransportMapper seaTransportMapper;

    /**
     * 查询海运公司
     *
     * @param id 海运公司主键
     * @return 海运公司
     */
    @Override
    public SeaTransport selectSeaTransportById(Long id) {
        return seaTransportMapper.selectSeaTransportById(id);
    }

    /**
     * 查询海运公司列表
     *
     * @param seaTransport 海运公司
     * @return 海运公司
     */
    @Override
    public List<SeaTransport> selectSeaTransportList(SeaTransport seaTransport) {
        return seaTransportMapper.selectSeaTransportList(seaTransport);
    }

    /**
     * 新增海运公司
     *
     * @param seaTransport 海运公司
     * @return 结果
     */
    @Transactional
    @Override
    public int insertSeaTransport(SeaTransport seaTransport) {
        int rows = seaTransportMapper.insertSeaTransport(seaTransport);
        insertSeaTransportFee(seaTransport);
        return rows;
    }

    @Transactional
    @Override
    public int insertSeaTransportBatch(List<SeaTransport> seaTransportList) {
        return StreamUtil.of(seaTransportList)
                .mapToInt(this::insertSeaTransport)
                .sum();
    }

    /**
     * 修改海运公司
     *
     * @param seaTransport 海运公司
     * @return 结果
     */
    @Transactional
    @Override
    public int updateSeaTransport(SeaTransport seaTransport) {
        seaTransportMapper.deleteSeaTransportFeeBySeaTransportId(seaTransport.getId());
        insertSeaTransportFee(seaTransport);
        return seaTransportMapper.updateSeaTransport(seaTransport);
    }

    @Transactional
    @Override
    public int updateSeaTransportBatch(List<SeaTransport> seaTransportList) {
        return StreamUtil.of(seaTransportList)
                .mapToInt(this::updateSeaTransport)
                .sum();
    }

    /**
     * 批量删除海运公司
     *
     * @param ids 需要删除的海运公司主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteSeaTransportByIds(Long[] ids) {
        seaTransportMapper.deleteSeaTransportFeeBySeaTransportIds(ids);
        return seaTransportMapper.deleteSeaTransportByIds(ids);
    }

    /**
     * 删除海运公司信息
     *
     * @param id 海运公司主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteSeaTransportById(Long id) {
        seaTransportMapper.deleteSeaTransportFeeBySeaTransportId(id);
        return seaTransportMapper.deleteSeaTransportById(id);
    }

    /**
     * 新增海运公司启运港固定费用信息
     *
     * @param seaTransport 海运公司对象
     */
    public void insertSeaTransportFee(SeaTransport seaTransport) {
        List<SeaTransportFee> seaTransportFeeList = seaTransport.getSeaTransportFeeList();
        Long id = seaTransport.getId();
        if (StringUtils.isNotNull(seaTransportFeeList)) {
            List<SeaTransportFee> list = new ArrayList<SeaTransportFee>();
            for (SeaTransportFee seaTransportFee : seaTransportFeeList) {
                seaTransportFee.setSeaTransportId(id);
                seaTransportFee.setCreateBy(seaTransport.getCreateBy());
                seaTransportFee.setCreateTime(seaTransport.getCreateTime());
                seaTransportFee.setUpdateBy(seaTransport.getUpdateBy());
                seaTransportFee.setUpdateTime(seaTransport.getUpdateTime());
                list.add(seaTransportFee);
            }
            if (!list.isEmpty()) {
                seaTransportMapper.batchSeaTransportFee(list);
            }
        }
    }
}
