package com.ruoyi.business.storage.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.business.storage.mapper.StorehouseMapper;
import com.ruoyi.business.storage.domain.Storehouse;
import com.ruoyi.business.storage.service.IStorehouseService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 仓库Service业务层处理
 *
 * @author hongru
 * @date 2025-03-02
 */
@Service
public class StorehouseServiceImpl implements IStorehouseService {
    @Resource
    private StorehouseMapper storehouseMapper;

    /**
     * 查询仓库
     *
     * @param id 仓库主键
     * @return 仓库
     */
    @Override
    public Storehouse selectStorehouseById(Long id) {
        return storehouseMapper.selectStorehouseById(id);
    }

    /**
     * 查询仓库列表
     *
     * @param storehouse 仓库
     * @return 仓库
     */
    @Override
    public List<Storehouse> selectStorehouseList(Storehouse storehouse) {
        return storehouseMapper.selectStorehouseList(storehouse);
    }

    /**
     * 新增仓库
     *
     * @param storehouse 仓库
     * @return 结果
     */
    @Override
    public int insertStorehouse(Storehouse storehouse) {
        return storehouseMapper.insertStorehouse(storehouse);
    }

    @Transactional
    @Override
    public int insertStorehouseBatch(List<Storehouse> storehouseList) {
        return StreamUtil.of(storehouseList)
                .mapToInt(this::insertStorehouse)
                .sum();
    }

    /**
     * 修改仓库
     *
     * @param storehouse 仓库
     * @return 结果
     */
    @Override
    public int updateStorehouse(Storehouse storehouse) {
        return storehouseMapper.updateStorehouse(storehouse);
    }

    @Transactional
    @Override
    public int updateStorehouseBatch(List<Storehouse> storehouseList) {
        return StreamUtil.of(storehouseList)
                .mapToInt(this::updateStorehouse)
                .sum();
    }

    /**
     * 批量删除仓库
     *
     * @param ids 需要删除的仓库主键
     * @return 结果
     */
    @Override
    public int deleteStorehouseByIds(Long[] ids) {
        return storehouseMapper.deleteStorehouseByIds(ids);
    }

    /**
     * 删除仓库信息
     *
     * @param id 仓库主键
     * @return 结果
     */
    @Override
    public int deleteStorehouseById(Long id) {
        return storehouseMapper.deleteStorehouseById(id);
    }
}
