package com.ruoyi.shipping.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.func.ServiceFunction;

import java.util.ArrayList;

import com.ruoyi.common.utils.StringUtils;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.shipping.domain.ShippingManagementDetail;
import com.ruoyi.shipping.mapper.ShippingManagementMapper;
import com.ruoyi.shipping.domain.ShippingManagement;
import com.ruoyi.shipping.domain.wrapper.ShippingManagementWrapper;
import com.ruoyi.shipping.service.IShippingManagementService;

import javax.annotation.Resource;
import java.util.List;
import java.util.Optional;

import com.ruoyi.common.core.service.BaseService;

import org.springframework.transaction.annotation.Transactional;

/**
 * 出货管理Service业务层处理
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-15
 */
@Service
public class ShippingManagementServiceImpl extends BaseService<ShippingManagementWrapper> implements IShippingManagementService {
    @Resource
    private ShippingManagementMapper shippingManagementMapper;

    @Override
    public boolean checkCodeUnique(String code) {
        ShippingManagement query = new ShippingManagement();
        query.setCode(code);
        return Optional.of(query)
                .map(shippingManagementMapper::selectShippingManagementList)
                .map(List::size)
                .orElse(0) > 0;
    }

    @Override
    public ShippingManagementWrapper wrapper(ShippingManagement shippingManagement) {
        ShippingManagementWrapper wrapper = new ShippingManagementWrapper(shippingManagement);
        // todo 获取子表数据
        return wrapper;
    }

    @Override
    @Transactional
    public int addRel(ShippingManagementWrapper wrapper, ServiceFunction<ShippingManagementWrapper> function) {
        int result = function.apply(wrapper);
        // todo 保存子表数据
        return result;
    }

    @Override
    @Transactional
    public void deleteRel(Long id) {
        // todo 删除子表数据
    }

    /**
     * 查询出货管理
     *
     * @param id 出货管理主键
     * @return 出货管理
     */
    @Override
    public ShippingManagementWrapper selectShippingManagementById(Long id) {
        return this.wrapper(shippingManagementMapper.selectShippingManagementById(id));
    }

    /**
     * 查询出货管理列表
     *
     * @param shippingManagement 出货管理
     * @return 出货管理
     */
    @Override
    public List<ShippingManagement> selectShippingManagementList(ShippingManagement shippingManagement) {
        return shippingManagementMapper.selectShippingManagementList(shippingManagement);
    }

    /**
     * 新增出货管理
     *
     * @param shippingManagement 出货管理
     * @return 结果
     */
    @Transactional
    @Override
    public int insertShippingManagement(ShippingManagementWrapper shippingManagement) {
        return this.addRel(shippingManagement, wrapper -> {
            int rows = shippingManagementMapper.insertShippingManagement(shippingManagement);
            insertShippingManagementDetail(shippingManagement);
            return rows;
        });
    }

    @Transactional
    @Override
    public int insertShippingManagementBatch(List<ShippingManagementWrapper> shippingManagementList) {
        return StreamUtil.of(shippingManagementList)
                .mapToInt(this::insertShippingManagement)
                .sum();
    }

    /**
     * 修改出货管理
     *
     * @param shippingManagement 出货管理
     * @return 结果
     */
    @Transactional
    @Override
    public int updateShippingManagement(ShippingManagementWrapper shippingManagement) {
        this.deleteRel(shippingManagement.getId());
        shippingManagementMapper.deleteShippingManagementDetailByManagementId(shippingManagement.getId());
        insertShippingManagementDetail(shippingManagement);
        shippingManagement.setVersion(shippingManagement.getVersion() + 1);
        return checkVersion(this.addRel(shippingManagement, shippingManagementMapper::updateShippingManagement));
    }

    /**
     * 修改出货管理 不包含子表数据
     *
     * @param shippingManagement 出货管理
     * @return 结果
     */
    @Transactional
    @Override
    public int updateShippingManagementOrigin(ShippingManagementWrapper shippingManagement) {
        shippingManagement.setVersion(shippingManagement.getVersion() + 1);
        return checkVersion(shippingManagementMapper.updateShippingManagement(shippingManagement));
    }

    @Transactional
    @Override
    public int updateShippingManagementBatch(List<ShippingManagementWrapper> shippingManagementList) {
        return StreamUtil.of(shippingManagementList)
                .mapToInt(this::updateShippingManagement)
                .sum();
    }

    /**
     * 批量删除出货管理 - (逻辑删除)
     *
     * @param ids 需要删除的出货管理主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteShippingManagementByIds(Long[] ids) {
        for (Long id : ids) {
            this.deleteRel(id);
        }
        return shippingManagementMapper.deleteShippingManagementByIds(ids);
    }

    /**
     * 批量删除出货管理 - (物理删除)
     *
     * @param ids 需要删除的出货管理主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteShippingManagementByIdsReal(Long[] ids) {
        shippingManagementMapper.deleteShippingManagementDetailByManagementIds(ids);
        for (Long id : ids) {
            this.deleteRel(id);
        }
        return shippingManagementMapper.deleteShippingManagementByIdsReal(ids);
    }

    /**
     * 删除出货管理信息 - (逻辑删除)
     *
     * @param id 出货管理主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteShippingManagementById(Long id) {
        this.deleteRel(id);
        return shippingManagementMapper.deleteShippingManagementById(id);
    }

    /**
     * 删除出货管理信息 - (物理删除)
     *
     * @param id 出货管理主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteShippingManagementByIdReal(Long id) {
        shippingManagementMapper.deleteShippingManagementDetailByManagementId(id);
        this.deleteRel(id);
        return shippingManagementMapper.deleteShippingManagementByIdReal(id);
    }

    /**
     * 新增出货管理明细信息
     *
     * @param shippingManagement 出货管理对象
     */
    public void insertShippingManagementDetail(ShippingManagement shippingManagement) {
        List<ShippingManagementDetail> shippingManagementDetailList = shippingManagement.getShippingManagementDetailList();
        Long id = shippingManagement.getId();
        if (StringUtils.isNotNull(shippingManagementDetailList)) {
            List<ShippingManagementDetail> list = new ArrayList<ShippingManagementDetail>();
            for (ShippingManagementDetail shippingManagementDetail : shippingManagementDetailList) {
                shippingManagementDetail.setManagementId(id);
                shippingManagementDetail.setCreateBy(shippingManagement.getCreateBy());
                shippingManagementDetail.setCreateTime(shippingManagement.getCreateTime());
                shippingManagementDetail.setUpdateBy(shippingManagement.getUpdateBy());
                shippingManagementDetail.setUpdateTime(shippingManagement.getUpdateTime());
                list.add(shippingManagementDetail);
            }
            if (!list.isEmpty()) {
                shippingManagementMapper.batchShippingManagementDetail(list);
            }
        }
    }
}
