package com.ruoyi.business.doc.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.business.doc.mapper.HwGenerateSourceMapper;
import com.ruoyi.business.doc.domain.HwGenerateSource;
import com.ruoyi.business.doc.service.IHwGenerateSourceService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 产生源Service业务层处理
 *
 * @author hongru
 * @date 2024-09-05
 */
@Service
public class HwGenerateSourceServiceImpl implements IHwGenerateSourceService {
    @Resource
    private HwGenerateSourceMapper hwGenerateSourceMapper;

    /**
     * 查询产生源
     *
     * @param id 产生源主键
     * @return 产生源
     */
    @Override
    public HwGenerateSource selectHwGenerateSourceById(Long id) {
        return hwGenerateSourceMapper.selectHwGenerateSourceById(id);
    }

    /**
     * 查询产生源列表
     *
     * @param hwGenerateSource 产生源
     * @return 产生源
     */
    @Override
    public List<HwGenerateSource> selectHwGenerateSourceList(HwGenerateSource hwGenerateSource) {
        return hwGenerateSourceMapper.selectHwGenerateSourceList(hwGenerateSource);
    }

    /**
     * 新增产生源
     *
     * @param hwGenerateSource 产生源
     * @return 结果
     */
    @Override
    public int insertHwGenerateSource(HwGenerateSource hwGenerateSource) {
        return hwGenerateSourceMapper.insertHwGenerateSource(hwGenerateSource);
    }

    @Transactional
    @Override
    public int insertHwGenerateSourceBatch(List<HwGenerateSource> hwGenerateSourceList) {
        return StreamUtil.of(hwGenerateSourceList)
                .mapToInt(this::insertHwGenerateSource)
                .sum();
    }

    /**
     * 修改产生源
     *
     * @param hwGenerateSource 产生源
     * @return 结果
     */
    @Override
    public int updateHwGenerateSource(HwGenerateSource hwGenerateSource) {
        return hwGenerateSourceMapper.updateHwGenerateSource(hwGenerateSource);
    }

    @Transactional
    @Override
    public int updateHwGenerateSourceBatch(List<HwGenerateSource> hwGenerateSourceList) {
        return StreamUtil.of(hwGenerateSourceList)
                .mapToInt(this::updateHwGenerateSource)
                .sum();
    }

    /**
     * 批量删除产生源
     *
     * @param ids 需要删除的产生源主键
     * @return 结果
     */
    @Override
    public int deleteHwGenerateSourceByIds(Long[] ids) {
        return hwGenerateSourceMapper.deleteHwGenerateSourceByIds(ids);
    }

    /**
     * 删除产生源信息
     *
     * @param id 产生源主键
     * @return 结果
     */
    @Override
    public int deleteHwGenerateSourceById(Long id) {
        return hwGenerateSourceMapper.deleteHwGenerateSourceById(id);
    }
}
