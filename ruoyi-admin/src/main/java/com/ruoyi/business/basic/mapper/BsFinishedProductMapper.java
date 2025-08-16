package com.ruoyi.business.basic.mapper;

import java.util.List;
import com.ruoyi.business.basic.domain.BsFinishedProduct;

/**
 * 产成品库Mapper接口
 * 
 * @author hongru
 * @date 2025-08-09
 */
public interface BsFinishedProductMapper {
    /**
     * 查询产成品库
     * 
     * @param id 产成品库主键
     * @return 产成品库
     */
    BsFinishedProduct selectBsFinishedProductById(Long id);

    /**
     * 查询产成品库列表
     * 
     * @param bsFinishedProduct 产成品库
     * @return 产成品库集合
     */
    List<BsFinishedProduct> selectBsFinishedProductList(BsFinishedProduct bsFinishedProduct);

    /**
     * 新增产成品库
     * 
     * @param bsFinishedProduct 产成品库
     * @return 结果
     */
    int insertBsFinishedProduct(BsFinishedProduct bsFinishedProduct);

    /**
     * 修改产成品库
     * 
     * @param bsFinishedProduct 产成品库
     * @return 结果
     */
    int updateBsFinishedProduct(BsFinishedProduct bsFinishedProduct);

    /**
     * 删除产成品库
     * 
     * @param id 产成品库主键
     * @return 结果
     */
    int deleteBsFinishedProductById(Long id);

    /**
     * 批量删除产成品库
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteBsFinishedProductByIds(Long[] ids);

    /**
     * 检查产成品编号是否存在
     * 
     * @param code 产成品编号
     * @return 结果
     */
    int checkCodeExists(String code);

    /**
     * 根据编号查询产成品
     * 
     * @param code 产成品编号
     * @return 产成品库
     */
    BsFinishedProduct selectBsFinishedProductByCode(String code);

    /**
     * 批量新增产成品库
     * 
     * @param bsFinishedProductList 产成品库列表
     * @return 结果
     */
    int insertBsFinishedProductBatch(List<BsFinishedProduct> bsFinishedProductList);

    /**
     * 批量更新产成品库
     * 
     * @param bsFinishedProductList 产成品库列表
     * @return 结果
     */
    int updateBsFinishedProductBatch(List<BsFinishedProduct> bsFinishedProductList);

    /**
     * 根据客户ID查询产成品列表
     * 
     * @param customerId 客户ID
     * @return 产成品库集合
     */
    List<BsFinishedProduct> selectBsFinishedProductByCustomerId(Long customerId);

    /**
     * 根据代理商ID查询产成品列表
     *
     * @param agentId 代理商ID
     * @return 产成品库集合
     */
    List<BsFinishedProduct> selectBsFinishedProductByAgentId(Long agentId);

    /**
     * 根据编码列表批量查询产成品
     *
     * @param codes 产成品编码列表
     * @return 产成品库集合
     */
    List<BsFinishedProduct> selectBsFinishedProductByCodes(List<String> codes);
}
