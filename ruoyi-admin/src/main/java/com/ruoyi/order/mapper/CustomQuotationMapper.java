package com.ruoyi.order.mapper;

import java.util.List;
import com.ruoyi.order.domain.CustomQuotation;
import com.ruoyi.order.domain.CustomQuotationItem;

/**
 * 定制核价单明细Mapper接口
 * 
 * @author hongru.super@gmail.com
 * @date 2025-07-09
 */
public interface CustomQuotationMapper {
    /**
     * 查询定制核价单明细
     * 
     * @param id 定制核价单明细主键
     * @return 定制核价单明细
     */
    CustomQuotation selectCustomQuotationById(Long id);

    /**
     * 查询定制核价单明细列表
     * 
     * @param customQuotation 定制核价单明细
     * @return 定制核价单明细集合
     */
    List<CustomQuotation> selectCustomQuotationList(CustomQuotation customQuotation);

    /**
     * 新增定制核价单明细
     * 
     * @param customQuotation 定制核价单明细
     * @return 结果
     */
    int insertCustomQuotation(CustomQuotation customQuotation);

    /**
     * 修改定制核价单明细
     * 
     * @param customQuotation 定制核价单明细
     * @return 结果
     */
    int updateCustomQuotation(CustomQuotation customQuotation);

    /**
     * 删除定制核价单明细 - (逻辑删除)
     * 
     * @param id 定制核价单明细主键
     * @return 结果
     */
    int deleteCustomQuotationById(Long id);

    /**
     * 删除定制核价单明细 - (物理删除)
     *
     * @param id 定制核价单明细主键
     * @return 结果
     */
    int deleteCustomQuotationByIdReal(Long id);

    /**
     * 批量删除定制核价单明细 - (逻辑删除)
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteCustomQuotationByIds(Long[] ids);

    /**
     * 批量删除定制核价单明细 - (物理删除)
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteCustomQuotationByIdsReal(Long[] ids);

    /**
     * 批量删除定制核价单明细
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteCustomQuotationItemByQuotationIds(Long[] ids);

    /**
     * 批量新增定制核价单明细
     * 
     * @param customQuotationItemList 定制核价单明细列表
     * @return 结果
     */
    int batchCustomQuotationItem(List<CustomQuotationItem> customQuotationItemList);


    /**
     * 通过定制核价单明细主键删除定制核价单明细信息
     * 
     * @param id 定制核价单明细ID
     * @return 结果
     */
    int deleteCustomQuotationItemByQuotationId(Long id);
}
