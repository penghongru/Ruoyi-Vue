package com.ruoyi.order.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.func.ServiceFunction;

import java.util.ArrayList;

import com.ruoyi.common.utils.StringUtils;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.order.domain.CustomQuotationItem;
import com.ruoyi.order.mapper.CustomQuotationMapper;
import com.ruoyi.order.domain.CustomQuotation;
import com.ruoyi.order.domain.wrapper.CustomQuotationWrapper;
import com.ruoyi.order.service.ICustomQuotationService;

import javax.annotation.Resource;
import java.util.List;
import java.util.Optional;

import com.ruoyi.common.core.service.BaseService;

import org.springframework.transaction.annotation.Transactional;

/**
 * 定制核价单明细Service业务层处理
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-15
 */
@Service
public class CustomQuotationServiceImpl extends BaseService<CustomQuotationWrapper> implements ICustomQuotationService {
    @Resource
    private CustomQuotationMapper customQuotationMapper;

    @Override
    public boolean checkCodeUnique(String code) {
        CustomQuotation query = new CustomQuotation();
        query.setCode(code);
        return Optional.of(query)
                .map(customQuotationMapper::selectCustomQuotationList)
                .map(List::size)
                .orElse(0) > 0;
    }

    @Override
    public CustomQuotationWrapper wrapper(CustomQuotation customQuotation) {
        CustomQuotationWrapper wrapper = new CustomQuotationWrapper(customQuotation);
        // todo 获取子表数据
        return wrapper;
    }

    @Override
    @Transactional
    public int addRel(CustomQuotationWrapper wrapper, ServiceFunction<CustomQuotationWrapper> function) {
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
     * 查询定制核价单明细
     *
     * @param id 定制核价单明细主键
     * @return 定制核价单明细
     */
    @Override
    public CustomQuotationWrapper selectCustomQuotationById(Long id) {
        return this.wrapper(customQuotationMapper.selectCustomQuotationById(id));
    }

    /**
     * 查询定制核价单明细列表
     *
     * @param customQuotation 定制核价单明细
     * @return 定制核价单明细
     */
    @Override
    public List<CustomQuotation> selectCustomQuotationList(CustomQuotation customQuotation) {
        return customQuotationMapper.selectCustomQuotationList(customQuotation);
    }

    /**
     * 新增定制核价单明细
     *
     * @param customQuotation 定制核价单明细
     * @return 结果
     */
    @Transactional
    @Override
    public int insertCustomQuotation(CustomQuotationWrapper customQuotation) {
        return this.addRel(customQuotation, wrapper -> {
            int rows = customQuotationMapper.insertCustomQuotation(customQuotation);
            insertCustomQuotationItem(customQuotation);
            return rows;
        });
    }

    @Transactional
    @Override
    public int insertCustomQuotationBatch(List<CustomQuotationWrapper> customQuotationList) {
        return StreamUtil.of(customQuotationList)
                .mapToInt(this::insertCustomQuotation)
                .sum();
    }

    /**
     * 修改定制核价单明细
     *
     * @param customQuotation 定制核价单明细
     * @return 结果
     */
    @Transactional
    @Override
    public int updateCustomQuotation(CustomQuotationWrapper customQuotation) {
        this.deleteRel(customQuotation.getId());
        customQuotationMapper.deleteCustomQuotationItemByQuotationId(customQuotation.getId());
        insertCustomQuotationItem(customQuotation);
        customQuotation.setVersion(customQuotation.getVersion() + 1);
        return checkVersion(this.addRel(customQuotation, customQuotationMapper::updateCustomQuotation));
    }

    /**
     * 修改定制核价单明细 不包含子表数据
     *
     * @param customQuotation 定制核价单明细
     * @return 结果
     */
    @Transactional
    @Override
    public int updateCustomQuotationOrigin(CustomQuotationWrapper customQuotation) {
        customQuotation.setVersion(customQuotation.getVersion() + 1);
        return checkVersion(customQuotationMapper.updateCustomQuotation(customQuotation));
    }

    @Transactional
    @Override
    public int updateCustomQuotationBatch(List<CustomQuotationWrapper> customQuotationList) {
        return StreamUtil.of(customQuotationList)
                .mapToInt(this::updateCustomQuotation)
                .sum();
    }

    /**
     * 批量删除定制核价单明细 - (逻辑删除)
     *
     * @param ids 需要删除的定制核价单明细主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteCustomQuotationByIds(Long[] ids) {
        for (Long id : ids) {
            this.deleteRel(id);
        }
        return customQuotationMapper.deleteCustomQuotationByIds(ids);
    }

    /**
     * 批量删除定制核价单明细 - (物理删除)
     *
     * @param ids 需要删除的定制核价单明细主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteCustomQuotationByIdsReal(Long[] ids) {
        customQuotationMapper.deleteCustomQuotationItemByQuotationIds(ids);
        for (Long id : ids) {
            this.deleteRel(id);
        }
        return customQuotationMapper.deleteCustomQuotationByIdsReal(ids);
    }

    /**
     * 删除定制核价单明细信息 - (逻辑删除)
     *
     * @param id 定制核价单明细主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteCustomQuotationById(Long id) {
        this.deleteRel(id);
        return customQuotationMapper.deleteCustomQuotationById(id);
    }

    /**
     * 删除定制核价单明细信息 - (物理删除)
     *
     * @param id 定制核价单明细主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteCustomQuotationByIdReal(Long id) {
        customQuotationMapper.deleteCustomQuotationItemByQuotationId(id);
        this.deleteRel(id);
        return customQuotationMapper.deleteCustomQuotationByIdReal(id);
    }

    /**
     * 新增定制核价单明细信息
     *
     * @param customQuotation 定制核价单明细对象
     */
    public void insertCustomQuotationItem(CustomQuotation customQuotation) {
        List<CustomQuotationItem> customQuotationItemList = customQuotation.getCustomQuotationItemList();
        Long id = customQuotation.getId();
        if (StringUtils.isNotNull(customQuotationItemList)) {
            List<CustomQuotationItem> list = new ArrayList<CustomQuotationItem>();
            for (CustomQuotationItem customQuotationItem : customQuotationItemList) {
                customQuotationItem.setQuotationId(id);
                customQuotationItem.setCreateBy(customQuotation.getCreateBy());
                customQuotationItem.setCreateTime(customQuotation.getCreateTime());
                customQuotationItem.setUpdateBy(customQuotation.getUpdateBy());
                customQuotationItem.setUpdateTime(customQuotation.getUpdateTime());
                list.add(customQuotationItem);
            }
            if (!list.isEmpty()) {
                customQuotationMapper.batchCustomQuotationItem(list);
            }
        }
    }
}
