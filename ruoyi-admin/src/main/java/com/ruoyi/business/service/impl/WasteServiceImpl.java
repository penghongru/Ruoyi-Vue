package com.ruoyi.business.service.impl;

import java.util.List;

import com.ruoyi.basic.service.IHwPlatformConfigService;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.business.mapper.WasteMapper;
import com.ruoyi.business.domain.Waste;
import com.ruoyi.business.service.IWasteService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 危废Service业务层处理
 *
 * @author hongru
 * @date 2024-10-01
 */
@Service
public class WasteServiceImpl implements IWasteService {
    @Resource
    private WasteMapper wasteMapper;
    @Resource
    private IHwPlatformConfigService platformConfigService;

    /**
     * 查询危废
     *
     * @param id 危废主键
     * @return 危废
     */
    @Override
    public Waste selectWasteById(Long id) {
        return wasteMapper.selectWasteById(id);
    }

    /**
     * 查询危废列表
     *
     * @param waste 危废
     * @return 危废
     */
    @Override
    public List<Waste> selectWasteList(Waste waste) {
        return wasteMapper.selectWasteList(waste);
    }

    /**
     * 新增危废
     *
     * @param waste 危废
     * @return 结果
     */
    @Override
    public int insertWaste(Waste waste) {
        waste.setPlatformConfigId(platformConfigService.getCurrentPlatformId());
        return wasteMapper.insertWaste(waste);
    }

    @Transactional
    @Override
    public int insertWasteBatch(List<Waste> wasteList) {
        return StreamUtil.of(wasteList)
                .mapToInt(this::insertWaste)
                .sum();
    }

    /**
     * 修改危废
     *
     * @param waste 危废
     * @return 结果
     */
    @Override
    public int updateWaste(Waste waste) {
        return wasteMapper.updateWaste(waste);
    }

    @Transactional
    @Override
    public int updateWasteBatch(List<Waste> wasteList) {
        return StreamUtil.of(wasteList)
                .mapToInt(this::updateWaste)
                .sum();
    }

    /**
     * 批量删除危废
     *
     * @param ids 需要删除的危废主键
     * @return 结果
     */
    @Override
    public int deleteWasteByIds(Long[] ids) {
        return wasteMapper.deleteWasteByIds(ids);
    }

    /**
     * 删除危废信息
     *
     * @param id 危废主键
     * @return 结果
     */
    @Override
    public int deleteWasteById(Long id) {
        return wasteMapper.deleteWasteById(id);
    }
}
