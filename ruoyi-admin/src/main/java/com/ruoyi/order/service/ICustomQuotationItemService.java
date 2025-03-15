package com.ruoyi.order.service;

import java.util.List;

import com.ruoyi.common.func.ServiceFunction;
import com.ruoyi.order.domain.CustomQuotationItem;
import com.ruoyi.order.domain.wrapper.CustomQuotationItemWrapper;

/**
 * 定制核价单明细Service接口
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-15
 */
public interface ICustomQuotationItemService {

    /**
     * 检查编码是否重复
     *
     * @return
     */
    boolean checkCodeUnique(String code);

    /**
     * 获取定制核价单明细包装数据
     *
     * @return
     */
    CustomQuotationItemWrapper wrapper(CustomQuotationItem customQuotationItem);

    /**
     * 保存子表数据
     *
     * @param wrapper
     * @param function
     * @return
     */
    int addRel(CustomQuotationItemWrapper wrapper, ServiceFunction<CustomQuotationItemWrapper> function);

    /**
     * 删除子表数据
     *
     * @param id
     */
    void deleteRel(Long id);

    /**
     * 查询定制核价单明细
     *
     * @param id 定制核价单明细主键
     * @return 定制核价单明细
     */
    CustomQuotationItemWrapper selectCustomQuotationItemById(Long id);

    /**
     * 查询定制核价单明细列表
     *
     * @param customQuotationItem 定制核价单明细
     * @return 定制核价单明细集合
     */
    List<CustomQuotationItem> selectCustomQuotationItemList(CustomQuotationItem customQuotationItem);

    /**
     * 新增定制核价单明细
     *
     * @param customQuotationItem 定制核价单明细
     * @return 结果
     */
    int insertCustomQuotationItem(CustomQuotationItemWrapper customQuotationItem);

    /**
     * 批量新增定制核价单明细
     *
     * @param customQuotationItemList 定制核价单明细集合
     * @return 结果
     */
    int insertCustomQuotationItemBatch(List<CustomQuotationItemWrapper> customQuotationItemList);

    /**
     * 修改定制核价单明细
     *
     * @param customQuotationItem 定制核价单明细
     * @return 结果
     */
    int updateCustomQuotationItem(CustomQuotationItemWrapper customQuotationItem);

    /**
     * 修改定制核价单明细 不包含子表数据
     *
     * @param customQuotationItem 定制核价单明细
     * @return 结果
     */
    int updateCustomQuotationItemOrigin(CustomQuotationItemWrapper customQuotationItem);

    /**
     * 批量修改定制核价单明细
     *
     * @param customQuotationItemList 定制核价单明细集合
     * @return 结果
     */
    int updateCustomQuotationItemBatch(List<CustomQuotationItemWrapper> customQuotationItemList);

    /**
     * 批量删除定制核价单明细 - (逻辑删除)
     *
     * @param ids 需要删除的定制核价单明细主键集合
     * @return 结果
     */
    int deleteCustomQuotationItemByIds(Long[] ids);

    /**
     * 批量删除定制核价单明细 - (物理删除)
     *
     * @param ids 需要删除的定制核价单明细主键集合
     * @return 结果
     */
    int deleteCustomQuotationItemByIdsReal(Long[] ids);

    /**
     * 删除定制核价单明细信息 - (逻辑删除)
     *
     * @param id 定制核价单明细主键
     * @return 结果
     */
    int deleteCustomQuotationItemById(Long id);

    /**
     * 删除定制核价单明细信息 - (物理删除)
     *
     * @param id 定制核价单明细主键
     * @return 结果
     */
    int deleteCustomQuotationItemByIdReal(Long id);
}
