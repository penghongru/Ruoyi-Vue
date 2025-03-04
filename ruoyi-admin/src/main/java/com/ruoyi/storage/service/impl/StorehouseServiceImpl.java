package com.ruoyi.storage.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import java.util.ArrayList;
import com.ruoyi.common.utils.StringUtils;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.storage.domain.StorehouseContract;
import com.ruoyi.storage.mapper.StorehouseMapper;
import com.ruoyi.storage.domain.Storehouse;
import com.ruoyi.storage.service.IStorehouseService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 仓库管理Service业务层处理
 *
 * @author hongru
 * @date 2025-03-04
 */
@Service
public class StorehouseServiceImpl implements IStorehouseService {
    @Resource
    private StorehouseMapper storehouseMapper;

    /**
     * 查询仓库管理
     *
     * @param id 仓库管理主键
     * @return 仓库管理
     */
    @Override
    public Storehouse selectStorehouseById(Long id) {
        return storehouseMapper.selectStorehouseById(id);
    }

    /**
     * 查询仓库管理列表
     *
     * @param storehouse 仓库管理
     * @return 仓库管理
     */
    @Override
    public List<Storehouse> selectStorehouseList(Storehouse storehouse) {
        return storehouseMapper.selectStorehouseList(storehouse);
    }

    /**
     * 新增仓库管理
     *
     * @param storehouse 仓库管理
     * @return 结果
     */
    @Transactional
    @Override
    public int insertStorehouse(Storehouse storehouse) {
        int rows = storehouseMapper.insertStorehouse(storehouse);
        insertStorehouseContract(storehouse);
        return rows;
    }

    @Transactional
    @Override
    public int insertStorehouseBatch(List<Storehouse> storehouseList) {
        return StreamUtil.of(storehouseList)
                .mapToInt(this::insertStorehouse)
                .sum();
    }

    /**
     * 修改仓库管理
     *
     * @param storehouse 仓库管理
     * @return 结果
     */
    @Transactional
    @Override
    public int updateStorehouse(Storehouse storehouse) {
        storehouseMapper.deleteStorehouseContractByStorehouseId(storehouse.getId());
        insertStorehouseContract(storehouse);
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
     * 批量删除仓库管理
     *
     * @param ids 需要删除的仓库管理主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteStorehouseByIds(Long[] ids) {
        storehouseMapper.deleteStorehouseContractByStorehouseIds(ids);
        return storehouseMapper.deleteStorehouseByIds(ids);
    }

    /**
     * 删除仓库管理信息
     *
     * @param id 仓库管理主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteStorehouseById(Long id) {
        storehouseMapper.deleteStorehouseContractByStorehouseId(id);
        return storehouseMapper.deleteStorehouseById(id);
    }

    /**
     * 新增仓储协议信息
     *
     * @param storehouse 仓库管理对象
     */
    public void insertStorehouseContract(Storehouse storehouse) {
        List<StorehouseContract> storehouseContractList = storehouse.getStorehouseContractList();
        Long id = storehouse.getId();
        if (StringUtils.isNotNull(storehouseContractList)) {
            List<StorehouseContract> list = new ArrayList<StorehouseContract>();
            for (StorehouseContract storehouseContract : storehouseContractList) {
                storehouseContract.setStorehouseId(id);
                storehouseContract.setCreateBy(storehouse.getCreateBy());
                storehouseContract.setCreateTime(storehouse.getCreateTime());
                storehouseContract.setUpdateBy(storehouse.getUpdateBy());
                storehouseContract.setUpdateTime(storehouse.getUpdateTime());
                list.add(storehouseContract);
            }
            if (!list.isEmpty()) {
                storehouseMapper.batchStorehouseContract(list);
            }
        }
    }
}
