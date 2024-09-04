package com.ruoyi.business.doc.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.business.doc.mapper.HwStorehouseMapper;
import com.ruoyi.business.doc.domain.HwStorehouse;
import com.ruoyi.business.doc.service.IHwStorehouseService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 贮存点Service业务层处理
 *
 * @author hongru
 * @date 2024-09-05
 */
@Service
public class HwStorehouseServiceImpl implements IHwStorehouseService {
    @Resource
    private HwStorehouseMapper hwStorehouseMapper;

    /**
     * 查询贮存点
     *
     * @param id 贮存点主键
     * @return 贮存点
     */
    @Override
    public HwStorehouse selectHwStorehouseById(Long id) {
        return hwStorehouseMapper.selectHwStorehouseById(id);
    }

    /**
     * 查询贮存点列表
     *
     * @param hwStorehouse 贮存点
     * @return 贮存点
     */
    @Override
    public List<HwStorehouse> selectHwStorehouseList(HwStorehouse hwStorehouse) {
        return hwStorehouseMapper.selectHwStorehouseList(hwStorehouse);
    }

    /**
     * 新增贮存点
     *
     * @param hwStorehouse 贮存点
     * @return 结果
     */
    @Override
    public int insertHwStorehouse(HwStorehouse hwStorehouse) {
        return hwStorehouseMapper.insertHwStorehouse(hwStorehouse);
    }

    @Transactional
    @Override
    public int insertHwStorehouseBatch(List<HwStorehouse> hwStorehouseList) {
        return StreamUtil.of(hwStorehouseList)
                .mapToInt(this::insertHwStorehouse)
                .sum();
    }

    /**
     * 修改贮存点
     *
     * @param hwStorehouse 贮存点
     * @return 结果
     */
    @Override
    public int updateHwStorehouse(HwStorehouse hwStorehouse) {
        return hwStorehouseMapper.updateHwStorehouse(hwStorehouse);
    }

    @Transactional
    @Override
    public int updateHwStorehouseBatch(List<HwStorehouse> hwStorehouseList) {
        return StreamUtil.of(hwStorehouseList)
                .mapToInt(this::updateHwStorehouse)
                .sum();
    }

    /**
     * 批量删除贮存点
     *
     * @param ids 需要删除的贮存点主键
     * @return 结果
     */
    @Override
    public int deleteHwStorehouseByIds(Long[] ids) {
        return hwStorehouseMapper.deleteHwStorehouseByIds(ids);
    }

    /**
     * 删除贮存点信息
     *
     * @param id 贮存点主键
     * @return 结果
     */
    @Override
    public int deleteHwStorehouseById(Long id) {
        return hwStorehouseMapper.deleteHwStorehouseById(id);
    }
}
