package com.ruoyi.business.service.impl;

import java.util.List;

import com.ruoyi.basic.service.IHwPlatformConfigService;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.business.mapper.WasteSourceMapper;
import com.ruoyi.business.domain.WasteSource;
import com.ruoyi.business.service.IWasteSourceService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 产废源Service业务层处理
 *
 * @author hongru
 * @date 2024-10-01
 */
@Service
public class WasteSourceServiceImpl implements IWasteSourceService {
    @Resource
    private WasteSourceMapper wasteSourceMapper;
    @Resource
    private IHwPlatformConfigService platformConfigService;

    /**
     * 查询产废源
     *
     * @param id 产废源主键
     * @return 产废源
     */
    @Override
    public WasteSource selectWasteSourceById(Long id) {
        return wasteSourceMapper.selectWasteSourceById(id);
    }

    /**
     * 查询产废源列表
     *
     * @param wasteSource 产废源
     * @return 产废源
     */
    @Override
    public List<WasteSource> selectWasteSourceList(WasteSource wasteSource) {
        return wasteSourceMapper.selectWasteSourceList(wasteSource);
    }

    /**
     * 新增产废源
     *
     * @param wasteSource 产废源
     * @return 结果
     */
    @Override
    public int insertWasteSource(WasteSource wasteSource) {
        wasteSource.setPlatformConfigId(platformConfigService.getCurrentPlatformId());
        return wasteSourceMapper.insertWasteSource(wasteSource);
    }

    @Transactional
    @Override
    public int insertWasteSourceBatch(List<WasteSource> wasteSourceList) {
        return StreamUtil.of(wasteSourceList)
                .mapToInt(this::insertWasteSource)
                .sum();
    }

    /**
     * 修改产废源
     *
     * @param wasteSource 产废源
     * @return 结果
     */
    @Override
    public int updateWasteSource(WasteSource wasteSource) {
        return wasteSourceMapper.updateWasteSource(wasteSource);
    }

    @Transactional
    @Override
    public int updateWasteSourceBatch(List<WasteSource> wasteSourceList) {
        return StreamUtil.of(wasteSourceList)
                .mapToInt(this::updateWasteSource)
                .sum();
    }

    /**
     * 批量删除产废源
     *
     * @param ids 需要删除的产废源主键
     * @return 结果
     */
    @Override
    public int deleteWasteSourceByIds(Long[] ids) {
        return wasteSourceMapper.deleteWasteSourceByIds(ids);
    }

    /**
     * 删除产废源信息
     *
     * @param id 产废源主键
     * @return 结果
     */
    @Override
    public int deleteWasteSourceById(Long id) {
        return wasteSourceMapper.deleteWasteSourceById(id);
    }
}
