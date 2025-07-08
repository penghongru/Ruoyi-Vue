package com.ruoyi.order.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import java.util.ArrayList;
import com.ruoyi.common.utils.StringUtils;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.order.domain.CustomQuotationItem;
import com.ruoyi.order.mapper.CustomQuotationMapper;
import com.ruoyi.order.domain.CustomQuotation;
import com.ruoyi.order.service.ICustomQuotationService;

import javax.annotation.Resource;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

import com.ruoyi.common.core.service.BaseService;

import org.springframework.transaction.annotation.Transactional;

/**
 * 定制核价单明细Service业务层处理
 *
 * @author hongru.super@gmail.com
 * @date 2025-07-09
 */
@Service
public class CustomQuotationServiceImpl extends BaseService<CustomQuotation> implements ICustomQuotationService {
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

    /**
     * 查询定制核价单明细
     *
     * @param id 定制核价单明细主键
     * @return 定制核价单明细
     */
    @Override
    public CustomQuotation selectCustomQuotationById(Long id) {
        return customQuotationMapper.selectCustomQuotationById(id);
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
    public int insertCustomQuotation(CustomQuotation customQuotation) {
            int rows = customQuotationMapper.insertCustomQuotation(customQuotation);
            insertCustomQuotationItem(customQuotation);
            return rows;
    }

    @Transactional
    @Override
    public int insertCustomQuotationBatch(List<CustomQuotation> customQuotationList) {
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
    public int updateCustomQuotation(CustomQuotation customQuotation) {
        customQuotationMapper.deleteCustomQuotationItemByQuotationId(customQuotation.getId());
        insertCustomQuotationItem(customQuotation);
        customQuotation.setVersion(customQuotation.getVersion() + 1);
        return checkVersion(customQuotationMapper.updateCustomQuotation(customQuotation));
    }

    /**
     * 修改定制核价单明细 不包含子表数据
     *
     * @param customQuotation 定制核价单明细
     * @return 结果
     */
    @Transactional
    @Override
    public int updateCustomQuotationOrigin(CustomQuotation customQuotation) {
        customQuotation.setVersion(customQuotation.getVersion() + 1);
        return checkVersion(customQuotationMapper.updateCustomQuotation(customQuotation));
    }

    @Transactional
    @Override
    public int updateCustomQuotationBatch(List<CustomQuotation> customQuotationList) {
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
        Stream.of(ids).forEach(id -> {
            customQuotationMapper.deleteCustomQuotationItemByQuotationId(id);
        });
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
