package com.ruoyi.order.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.func.ServiceFunction;
import com.ruoyi.order.mapper.CustomQuotationItemMapper;
import com.ruoyi.order.domain.CustomQuotationItem;
import com.ruoyi.order.domain.wrapper.CustomQuotationItemWrapper;
import com.ruoyi.order.service.ICustomQuotationItemService;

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
public class CustomQuotationItemServiceImpl extends BaseService<CustomQuotationItemWrapper> implements ICustomQuotationItemService {
    @Resource
    private CustomQuotationItemMapper customQuotationItemMapper;

    @Override
    public boolean checkCodeUnique(String code) {
        CustomQuotationItem query = new CustomQuotationItem();
        query.setCode(code);
        return Optional.of(query)
                .map(customQuotationItemMapper::selectCustomQuotationItemList)
                .map(List::size)
                .orElse(0) > 0;
    }

    @Override
    public CustomQuotationItemWrapper wrapper(CustomQuotationItem customQuotationItem) {
        CustomQuotationItemWrapper wrapper = new CustomQuotationItemWrapper(customQuotationItem);
        // todo 获取子表数据
        return wrapper;
    }

    @Override
    @Transactional
    public int addRel(CustomQuotationItemWrapper wrapper, ServiceFunction<CustomQuotationItemWrapper> function) {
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
    public CustomQuotationItemWrapper selectCustomQuotationItemById(Long id) {
        return this.wrapper(customQuotationItemMapper.selectCustomQuotationItemById(id));
    }

    /**
     * 查询定制核价单明细列表
     *
     * @param customQuotationItem 定制核价单明细
     * @return 定制核价单明细
     */
    @Override
    public List<CustomQuotationItem> selectCustomQuotationItemList(CustomQuotationItem customQuotationItem) {
        return customQuotationItemMapper.selectCustomQuotationItemList(customQuotationItem);
    }

    /**
     * 新增定制核价单明细
     *
     * @param customQuotationItem 定制核价单明细
     * @return 结果
     */
    @Transactional
    @Override
    public int insertCustomQuotationItem(CustomQuotationItemWrapper customQuotationItem) {
        customQuotationItem.setTenantId(getTenantId());
        return this.addRel(customQuotationItem, customQuotationItemMapper::insertCustomQuotationItem);
    }

    @Transactional
    @Override
    public int insertCustomQuotationItemBatch(List<CustomQuotationItemWrapper> customQuotationItemList) {
        return StreamUtil.of(customQuotationItemList)
                .mapToInt(this::insertCustomQuotationItem)
                .sum();
    }

    /**
     * 修改定制核价单明细
     *
     * @param customQuotationItem 定制核价单明细
     * @return 结果
     */
    @Transactional
    @Override
    public int updateCustomQuotationItem(CustomQuotationItemWrapper customQuotationItem) {
        this.deleteRel(customQuotationItem.getId());
        customQuotationItem.setVersion(customQuotationItem.getVersion() + 1);
        return checkVersion(this.addRel(customQuotationItem, customQuotationItemMapper::updateCustomQuotationItem));
    }

    /**
     * 修改定制核价单明细 不包含子表数据
     *
     * @param customQuotationItem 定制核价单明细
     * @return 结果
     */
    @Transactional
    @Override
    public int updateCustomQuotationItemOrigin(CustomQuotationItemWrapper customQuotationItem) {
        customQuotationItem.setVersion(customQuotationItem.getVersion() + 1);
        return checkVersion(customQuotationItemMapper.updateCustomQuotationItem(customQuotationItem));
    }

    @Transactional
    @Override
    public int updateCustomQuotationItemBatch(List<CustomQuotationItemWrapper> customQuotationItemList) {
        return StreamUtil.of(customQuotationItemList)
                .mapToInt(this::updateCustomQuotationItem)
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
    public int deleteCustomQuotationItemByIds(Long[] ids) {
        for (Long id : ids) {
            this.deleteRel(id);
        }
        return customQuotationItemMapper.deleteCustomQuotationItemByIds(ids);
    }

    /**
     * 批量删除定制核价单明细 - (物理删除)
     *
     * @param ids 需要删除的定制核价单明细主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteCustomQuotationItemByIdsReal(Long[] ids) {
        for (Long id : ids) {
            this.deleteRel(id);
        }
        return customQuotationItemMapper.deleteCustomQuotationItemByIdsReal(ids);
    }

    /**
     * 删除定制核价单明细信息 - (逻辑删除)
     *
     * @param id 定制核价单明细主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteCustomQuotationItemById(Long id) {
        this.deleteRel(id);
        return customQuotationItemMapper.deleteCustomQuotationItemById(id);
    }

    /**
     * 删除定制核价单明细信息 - (物理删除)
     *
     * @param id 定制核价单明细主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteCustomQuotationItemByIdReal(Long id) {
        this.deleteRel(id);
        return customQuotationItemMapper.deleteCustomQuotationItemByIdReal(id);
    }
}
