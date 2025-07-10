package com.ruoyi.production.service;

import java.util.List;

import com.ruoyi.production.domain.CyDesignOrder;

/**
 * 设计单Service接口
 *
 * @author hongru.super@gmail.com
 * @date 2025-07-10
 */
public interface ICyDesignOrderService {

    /**
     * 检查编码是否重复
     *
     * @return
     */
    boolean checkCodeUnique(String code);

    /**
     * 查询设计单
     *
     * @param id 设计单主键
     * @return 设计单
     */
    CyDesignOrder selectCyDesignOrderById(Long id);

    /**
     * 查询设计单列表
     *
     * @param cyDesignOrder 设计单
     * @return 设计单集合
     */
    List<CyDesignOrder> selectCyDesignOrderList(CyDesignOrder cyDesignOrder);

    /**
     * 新增设计单
     *
     * @param cyDesignOrder 设计单
     * @return 结果
     */
    int insertCyDesignOrder(CyDesignOrder cyDesignOrder);

    /**
     * 批量新增设计单
     *
     * @param cyDesignOrderList 设计单集合
     * @return 结果
     */
    int insertCyDesignOrderBatch(List<CyDesignOrder> cyDesignOrderList);

    /**
     * 修改设计单
     *
     * @param cyDesignOrder 设计单
     * @return 结果
     */
    int updateCyDesignOrder(CyDesignOrder cyDesignOrder);

    /**
     * 修改设计单 不包含子表数据
     *
     * @param cyDesignOrder 设计单
     * @return 结果
     */
    int updateCyDesignOrderOrigin(CyDesignOrder cyDesignOrder);

    /**
     * 批量修改设计单
     *
     * @param cyDesignOrderList 设计单集合
     * @return 结果
     */
    int updateCyDesignOrderBatch(List<CyDesignOrder> cyDesignOrderList);

    /**
     * 批量删除设计单 - (逻辑删除)
     *
     * @param ids 需要删除的设计单主键集合
     * @return 结果
     */
    int deleteCyDesignOrderByIds(Long[] ids);

    /**
     * 批量删除设计单 - (物理删除)
     *
     * @param ids 需要删除的设计单主键集合
     * @return 结果
     */
    int deleteCyDesignOrderByIdsReal(Long[] ids);

    /**
     * 删除设计单信息 - (逻辑删除)
     *
     * @param id 设计单主键
     * @return 结果
     */
    int deleteCyDesignOrderById(Long id);

    /**
     * 删除设计单信息 - (物理删除)
     *
     * @param id 设计单主键
     * @return 结果
     */
    int deleteCyDesignOrderByIdReal(Long id);

    /**
     * 根据定制核价单创建设计单
     *
     * @param quotationId  定制核价单ID
     * @param businessUser 业务员
     * @return 结果
     */
    int createDesignOrderFromQuotation(Long quotationId, String businessUser);

    /**
     * 根据定制核价单ID查询设计单
     *
     * @param quotationId 定制核价单ID
     * @return 设计单
     */
    CyDesignOrder selectCyDesignOrderByQuotationId(Long quotationId);

    /**
     * 从设计单创建生产单
     *
     * @param designOrderId 设计单ID
     * @param operator      操作人
     * @return 结果
     */
    int createProductionOrderFromDesign(Long designOrderId, String operator);
}
