package com.ruoyi.business.service.impl;

import com.ruoyi.business.domain.Pound;
import com.ruoyi.business.mapper.PoundMapper;
import com.ruoyi.business.service.IPoundService;
import com.ruoyi.common.utils.StreamUtil;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;

/**
 * 磅单Service业务层处理
 *
 * @author hongru
 * @date 2024-03-12
 */
@Service
public class PoundServiceImpl implements IPoundService {
    @Resource
    private PoundMapper poundMapper;

    /**
     * 查询磅单
     *
     * @param poundId 磅单主键
     * @return 磅单
     */
    @Override
    public Pound selectPoundByPoundId(Long poundId) {
        return poundMapper.selectPoundByPoundId(poundId);
    }

    /**
     * 查询磅单列表
     *
     * @param pound 磅单
     * @return 磅单
     */
    @Override
    public List<Pound> selectPoundList(Pound pound) {
        return poundMapper.selectPoundList(pound);
    }

    /**
     * 新增磅单
     *
     * @param pound 磅单
     * @return 结果
     */
    @Override
    public int insertPound(Pound pound) {
        return poundMapper.insertPound(pound);
    }

    @Transactional
    @Override
    public int insertPoundBatch(List<Pound> poundList) {
        return StreamUtil.of(poundList)
                .mapToInt(this::insertPound)
                .sum();
    }

    /**
     * 修改磅单
     *
     * @param pound 磅单
     * @return 结果
     */
    @Override
    public int updatePound(Pound pound) {
        return poundMapper.updatePound(pound);
    }

    @Transactional
    @Override
    public int updatePoundBatch(List<Pound> poundList) {
        return StreamUtil.of(poundList)
                .mapToInt(this::updatePound)
                .sum();
    }

    /**
     * 批量删除磅单
     *
     * @param poundIds 需要删除的磅单主键
     * @return 结果
     */
    @Override
    public int deletePoundByPoundIds(Long[] poundIds) {
        return poundMapper.deletePoundByPoundIds(poundIds);
    }

    /**
     * 删除磅单信息
     *
     * @param poundId 磅单主键
     * @return 结果
     */
    @Override
    public int deletePoundByPoundId(Long poundId) {
        return poundMapper.deletePoundByPoundId(poundId);
    }

    @Override
    public int deletePoundByContainerIds(Long[] containerIds) {
        return poundMapper.deletePoundByContainerIds(containerIds);
    }
}
