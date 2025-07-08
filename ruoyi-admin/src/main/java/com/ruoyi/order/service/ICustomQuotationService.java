package com.ruoyi.order.service;

import java.util.List;

import com.ruoyi.order.domain.CustomQuotation;

/**
 * 定制核价单明细Service接口
 *
 * @author hongru.super@gmail.com
 * @date 2025-07-09
 */
public interface ICustomQuotationService {

    /**
     * 检查编码是否重复
     * @return
     */
    boolean checkCodeUnique(String code);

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
     * 批量新增定制核价单明细
     *
     * @param customQuotationList 定制核价单明细集合
     * @return 结果
     */
    int insertCustomQuotationBatch(List<CustomQuotation> customQuotationList);

    /**
     * 修改定制核价单明细
     *
     * @param customQuotation 定制核价单明细
     * @return 结果
     */
    int updateCustomQuotation(CustomQuotation customQuotation);

    /**
     * 修改定制核价单明细 不包含子表数据
     *
     * @param customQuotation 定制核价单明细
     * @return 结果
     */
    int updateCustomQuotationOrigin(CustomQuotation customQuotation);

    /**
     * 批量修改定制核价单明细
     *
     * @param customQuotationList 定制核价单明细集合
     * @return 结果
     */
    int updateCustomQuotationBatch(List<CustomQuotation> customQuotationList);

    /**
     * 批量删除定制核价单明细 - (逻辑删除)
     *
     * @param ids 需要删除的定制核价单明细主键集合
     * @return 结果
     */
    int deleteCustomQuotationByIds(Long[] ids);

    /**
     * 批量删除定制核价单明细 - (物理删除)
     *
     * @param ids 需要删除的定制核价单明细主键集合
     * @return 结果
     */
    int deleteCustomQuotationByIdsReal(Long[] ids);

    /**
     * 删除定制核价单明细信息 - (逻辑删除)
     *
     * @param id 定制核价单明细主键
     * @return 结果
     */
    int deleteCustomQuotationById(Long id);

    /**
     * 删除定制核价单明细信息 - (物理删除)
     *
     * @param id 定制核价单明细主键
     * @return 结果
     */
    int deleteCustomQuotationByIdReal(Long id);
}
