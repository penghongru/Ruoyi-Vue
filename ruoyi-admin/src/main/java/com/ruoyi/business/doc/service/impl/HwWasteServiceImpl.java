package com.ruoyi.business.doc.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.business.doc.mapper.HwWasteMapper;
import com.ruoyi.business.doc.domain.HwWaste;
import com.ruoyi.business.doc.service.IHwWasteService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 危废Service业务层处理
 *
 * @author hongru
 * @date 2024-09-05
 */
@Service
public class HwWasteServiceImpl implements IHwWasteService {
    @Resource
    private HwWasteMapper hwWasteMapper;

    /**
     * 查询危废
     *
     * @param id 危废主键
     * @return 危废
     */
    @Override
    public HwWaste selectHwWasteById(Long id) {
        return hwWasteMapper.selectHwWasteById(id);
    }

    /**
     * 查询危废列表
     *
     * @param hwWaste 危废
     * @return 危废
     */
    @Override
    public List<HwWaste> selectHwWasteList(HwWaste hwWaste) {
        return hwWasteMapper.selectHwWasteList(hwWaste);
    }

    /**
     * 新增危废
     *
     * @param hwWaste 危废
     * @return 结果
     */
    @Override
    public int insertHwWaste(HwWaste hwWaste) {
        return hwWasteMapper.insertHwWaste(hwWaste);
    }

    @Transactional
    @Override
    public int insertHwWasteBatch(List<HwWaste> hwWasteList) {
        return StreamUtil.of(hwWasteList)
                .mapToInt(this::insertHwWaste)
                .sum();
    }

    /**
     * 修改危废
     *
     * @param hwWaste 危废
     * @return 结果
     */
    @Override
    public int updateHwWaste(HwWaste hwWaste) {
        return hwWasteMapper.updateHwWaste(hwWaste);
    }

    @Transactional
    @Override
    public int updateHwWasteBatch(List<HwWaste> hwWasteList) {
        return StreamUtil.of(hwWasteList)
                .mapToInt(this::updateHwWaste)
                .sum();
    }

    /**
     * 批量删除危废
     *
     * @param ids 需要删除的危废主键
     * @return 结果
     */
    @Override
    public int deleteHwWasteByIds(Long[] ids) {
        return hwWasteMapper.deleteHwWasteByIds(ids);
    }

    /**
     * 删除危废信息
     *
     * @param id 危废主键
     * @return 结果
     */
    @Override
    public int deleteHwWasteById(Long id) {
        return hwWasteMapper.deleteHwWasteById(id);
    }
}
