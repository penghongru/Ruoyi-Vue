package com.ruoyi.production.mapper;

import java.util.List;

import com.ruoyi.production.domain.CyDesignOrder;
import com.ruoyi.production.domain.CyDesignOrderItem;

/**
 * 设计单Mapper接口
 *
 * @author hongru.super@gmail.com
 * @date 2025-07-10
 */
public interface CyDesignOrderMapper {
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
     * 修改设计单
     *
     * @param cyDesignOrder 设计单
     * @return 结果
     */
    int updateCyDesignOrder(CyDesignOrder cyDesignOrder);

    /**
     * 删除设计单 - (逻辑删除)
     *
     * @param id 设计单主键
     * @return 结果
     */
    int deleteCyDesignOrderById(Long id);

    /**
     * 删除设计单 - (物理删除)
     *
     * @param id 设计单主键
     * @return 结果
     */
    int deleteCyDesignOrderByIdReal(Long id);

    /**
     * 批量删除设计单 - (逻辑删除)
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteCyDesignOrderByIds(Long[] ids);

    /**
     * 批量删除设计单 - (物理删除)
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteCyDesignOrderByIdsReal(Long[] ids);

    /**
     * 批量删除设计单明细
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteCyDesignOrderItemByDesignOrderIds(Long[] ids);

    /**
     * 批量新增设计单明细
     *
     * @param cyDesignOrderItemList 设计单明细列表
     * @return 结果
     */
    int batchCyDesignOrderItem(List<CyDesignOrderItem> cyDesignOrderItemList);


    /**
     * 通过设计单主键删除设计单明细信息
     *
     * @param id 设计单ID
     * @return 结果
     */
    int deleteCyDesignOrderItemByDesignOrderId(Long id);

    /**
     * 根据定制核价单ID查询设计单
     *
     * @param quotationId 定制核价单ID
     * @return 设计单
     */
    CyDesignOrder selectCyDesignOrderByQuotationId(Long quotationId);
}
