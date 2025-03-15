package com.ruoyi.order.service;

import java.util.List;

import com.ruoyi.common.func.ServiceFunction;
import com.ruoyi.order.domain.CustomQuotation;
import com.ruoyi.order.domain.wrapper.CustomQuotationWrapper;

/**
 * 定制核价单明细Service接口
 *
 * @author hongru.super@gmail.com
 * @date 2025-03-15
 */
public interface ICustomQuotationService {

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
    CustomQuotationWrapper wrapper(CustomQuotation customQuotation);

    /**
     * 保存子表数据
     *
     * @param wrapper
     * @param function
     * @return
     */
    int addRel(CustomQuotationWrapper wrapper, ServiceFunction<CustomQuotationWrapper> function);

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
    CustomQuotationWrapper selectCustomQuotationById(Long id);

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
    int insertCustomQuotation(CustomQuotationWrapper customQuotation);

    /**
     * 批量新增定制核价单明细
     *
     * @param customQuotationList 定制核价单明细集合
     * @return 结果
     */
    int insertCustomQuotationBatch(List<CustomQuotationWrapper> customQuotationList);

    /**
     * 修改定制核价单明细
     *
     * @param customQuotation 定制核价单明细
     * @return 结果
     */
    int updateCustomQuotation(CustomQuotationWrapper customQuotation);

    /**
     * 修改定制核价单明细 不包含子表数据
     *
     * @param customQuotation 定制核价单明细
     * @return 结果
     */
    int updateCustomQuotationOrigin(CustomQuotationWrapper customQuotation);

    /**
     * 批量修改定制核价单明细
     *
     * @param customQuotationList 定制核价单明细集合
     * @return 结果
     */
    int updateCustomQuotationBatch(List<CustomQuotationWrapper> customQuotationList);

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
