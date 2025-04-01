package com.ruoyi.shipping.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.func.ServiceFunction;
import com.ruoyi.shipping.mapper.ShippingManagementDetailMapper;
import com.ruoyi.shipping.domain.ShippingManagementDetail;
import com.ruoyi.shipping.domain.wrapper.ShippingManagementDetailWrapper;
import com.ruoyi.shipping.service.IShippingManagementDetailService;

import javax.annotation.Resource;
import java.util.List;
import java.util.Optional;

import com.ruoyi.common.core.service.BaseService;

import org.springframework.transaction.annotation.Transactional;

/**
 * 出货管理明细Service业务层处理
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-15
 */
@Service
public class ShippingManagementDetailServiceImpl extends BaseService<ShippingManagementDetailWrapper> implements IShippingManagementDetailService {
    @Resource
    private ShippingManagementDetailMapper shippingManagementDetailMapper;

    @Override
    public boolean checkCodeUnique(String code) {
        ShippingManagementDetail query = new ShippingManagementDetail();
        query.setCode(code);
        return Optional.of(query)
                .map(shippingManagementDetailMapper::selectShippingManagementDetailList)
                .map(List::size)
                .orElse(0) > 0;
    }

    @Override
    public ShippingManagementDetailWrapper wrapper(ShippingManagementDetail shippingManagementDetail) {
        ShippingManagementDetailWrapper wrapper = new ShippingManagementDetailWrapper(shippingManagementDetail);
        // todo 获取子表数据
        return wrapper;
    }

    @Override
    @Transactional
    public int addRel(ShippingManagementDetailWrapper wrapper, ServiceFunction<ShippingManagementDetailWrapper> function) {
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
     * 查询出货管理明细
     *
     * @param id 出货管理明细主键
     * @return 出货管理明细
     */
    @Override
    public ShippingManagementDetailWrapper selectShippingManagementDetailById(Long id) {
        return this.wrapper(shippingManagementDetailMapper.selectShippingManagementDetailById(id));
    }

    /**
     * 查询出货管理明细列表
     *
     * @param shippingManagementDetail 出货管理明细
     * @return 出货管理明细
     */
    @Override
    public List<ShippingManagementDetail> selectShippingManagementDetailList(ShippingManagementDetail shippingManagementDetail) {
        return shippingManagementDetailMapper.selectShippingManagementDetailList(shippingManagementDetail);
    }

    /**
     * 新增出货管理明细
     *
     * @param shippingManagementDetail 出货管理明细
     * @return 结果
     */
    @Transactional
    @Override
    public int insertShippingManagementDetail(ShippingManagementDetailWrapper shippingManagementDetail) {
        shippingManagementDetail.setTenantId(getTenantId());
        return this.addRel(shippingManagementDetail, shippingManagementDetailMapper::insertShippingManagementDetail);
    }

    @Transactional
    @Override
    public int insertShippingManagementDetailBatch(List<ShippingManagementDetailWrapper> shippingManagementDetailList) {
        return StreamUtil.of(shippingManagementDetailList)
                .mapToInt(this::insertShippingManagementDetail)
                .sum();
    }

    /**
     * 修改出货管理明细
     *
     * @param shippingManagementDetail 出货管理明细
     * @return 结果
     */
    @Transactional
    @Override
    public int updateShippingManagementDetail(ShippingManagementDetailWrapper shippingManagementDetail) {
        this.deleteRel(shippingManagementDetail.getId());
        shippingManagementDetail.setVersion(shippingManagementDetail.getVersion() + 1);
        return checkVersion(this.addRel(shippingManagementDetail, shippingManagementDetailMapper::updateShippingManagementDetail));
    }

    /**
     * 修改出货管理明细 不包含子表数据
     *
     * @param shippingManagementDetail 出货管理明细
     * @return 结果
     */
    @Transactional
    @Override
    public int updateShippingManagementDetailOrigin(ShippingManagementDetailWrapper shippingManagementDetail) {
        shippingManagementDetail.setVersion(shippingManagementDetail.getVersion() + 1);
        return checkVersion(shippingManagementDetailMapper.updateShippingManagementDetail(shippingManagementDetail));
    }

    @Transactional
    @Override
    public int updateShippingManagementDetailBatch(List<ShippingManagementDetailWrapper> shippingManagementDetailList) {
        return StreamUtil.of(shippingManagementDetailList)
                .mapToInt(this::updateShippingManagementDetail)
                .sum();
    }

    /**
     * 批量删除出货管理明细 - (逻辑删除)
     *
     * @param ids 需要删除的出货管理明细主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteShippingManagementDetailByIds(Long[] ids) {
        for (Long id : ids) {
            this.deleteRel(id);
        }
        return shippingManagementDetailMapper.deleteShippingManagementDetailByIds(ids);
    }

    /**
     * 批量删除出货管理明细 - (物理删除)
     *
     * @param ids 需要删除的出货管理明细主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteShippingManagementDetailByIdsReal(Long[] ids) {
        for (Long id : ids) {
            this.deleteRel(id);
        }
        return shippingManagementDetailMapper.deleteShippingManagementDetailByIdsReal(ids);
    }

    /**
     * 删除出货管理明细信息 - (逻辑删除)
     *
     * @param id 出货管理明细主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteShippingManagementDetailById(Long id) {
        this.deleteRel(id);
        return shippingManagementDetailMapper.deleteShippingManagementDetailById(id);
    }

    /**
     * 删除出货管理明细信息 - (物理删除)
     *
     * @param id 出货管理明细主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteShippingManagementDetailByIdReal(Long id) {
        this.deleteRel(id);
        return shippingManagementDetailMapper.deleteShippingManagementDetailByIdReal(id);
    }
}
