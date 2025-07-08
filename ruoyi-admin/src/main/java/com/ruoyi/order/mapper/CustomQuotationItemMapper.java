package com.ruoyi.order.mapper;

import java.util.List;
import com.ruoyi.order.domain.CustomQuotationItem;

/**
 * 定制核价单明细Mapper接口
 * 
 * @author hongru.super@gmail.com
 * @date 2025-07-09
 */
public interface CustomQuotationItemMapper {
    /**
     * 查询定制核价单明细
     * 
     * @param id 定制核价单明细主键
     * @return 定制核价单明细
     */
    CustomQuotationItem selectCustomQuotationItemById(Long id);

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
    int insertCustomQuotationItem(CustomQuotationItem customQuotationItem);

    /**
     * 修改定制核价单明细
     * 
     * @param customQuotationItem 定制核价单明细
     * @return 结果
     */
    int updateCustomQuotationItem(CustomQuotationItem customQuotationItem);

    /**
     * 删除定制核价单明细 - (逻辑删除)
     * 
     * @param id 定制核价单明细主键
     * @return 结果
     */
    int deleteCustomQuotationItemById(Long id);

    /**
     * 删除定制核价单明细 - (物理删除)
     *
     * @param id 定制核价单明细主键
     * @return 结果
     */
    int deleteCustomQuotationItemByIdReal(Long id);

    /**
     * 批量删除定制核价单明细 - (逻辑删除)
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteCustomQuotationItemByIds(Long[] ids);

    /**
     * 批量删除定制核价单明细 - (物理删除)
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteCustomQuotationItemByIdsReal(Long[] ids);
}
