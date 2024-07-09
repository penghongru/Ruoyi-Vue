package com.ruoyi.storage.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;

import java.util.ArrayList;

import com.ruoyi.common.utils.StringUtils;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.storage.domain.PackingDetail;
import com.ruoyi.storage.mapper.PackingMapper;
import com.ruoyi.storage.domain.Packing;
import com.ruoyi.storage.service.IPackingService;

import javax.annotation.Resource;

import org.springframework.transaction.annotation.Transactional;

/**
 * 装箱Service业务层处理
 *
 * @author hongru
 * @date 2024-07-10
 */
@Service
public class PackingServiceImpl implements IPackingService {
    @Resource
    private PackingMapper packingMapper;

    /**
     * 查询装箱
     *
     * @param id 装箱主键
     * @return 装箱
     */
    @Override
    public Packing selectPackingById(Long id) {
        return packingMapper.selectPackingById(id);
    }

    /**
     * 查询装箱列表
     *
     * @param packing 装箱
     * @return 装箱
     */
    @Override
    public List<Packing> selectPackingList(Packing packing) {
        return packingMapper.selectPackingList(packing);
    }

    /**
     * 新增装箱
     *
     * @param packing 装箱
     * @return 结果
     */
    @Transactional
    @Override
    public int insertPacking(Packing packing) {
        int rows = packingMapper.insertPacking(packing);
        insertPackingDetail(packing);
        return rows;
    }

    @Transactional
    @Override
    public int insertPackingBatch(List<Packing> packingList) {
        return StreamUtil.of(packingList)
                .mapToInt(this::insertPacking)
                .sum();
    }

    /**
     * 修改装箱
     *
     * @param packing 装箱
     * @return 结果
     */
    @Transactional
    @Override
    public int updatePacking(Packing packing) {
        packingMapper.deletePackingDetailByPackingId(packing.getId());
        insertPackingDetail(packing);
        return packingMapper.updatePacking(packing);
    }

    @Transactional
    @Override
    public int updatePackingBatch(List<Packing> packingList) {
        return StreamUtil.of(packingList)
                .mapToInt(this::updatePacking)
                .sum();
    }

    /**
     * 批量删除装箱
     *
     * @param ids 需要删除的装箱主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deletePackingByIds(Long[] ids) {
        packingMapper.deletePackingDetailByPackingIds(ids);
        return packingMapper.deletePackingByIds(ids);
    }

    /**
     * 删除装箱信息
     *
     * @param id 装箱主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deletePackingById(Long id) {
        packingMapper.deletePackingDetailByPackingId(id);
        return packingMapper.deletePackingById(id);
    }

    /**
     * 新增装箱详情信息
     *
     * @param packing 装箱对象
     */
    public void insertPackingDetail(Packing packing) {
        List<PackingDetail> packingDetailList = packing.getPackingDetailList();
        Long id = packing.getId();
        if (StringUtils.isNotNull(packingDetailList)) {
            List<PackingDetail> list = new ArrayList<PackingDetail>();
            for (PackingDetail packingDetail : packingDetailList) {
                packingDetail.setPackingId(id);
                list.add(packingDetail);
            }
            if (!list.isEmpty()) {
                packingMapper.batchPackingDetail(list);
            }
        }
    }
}
