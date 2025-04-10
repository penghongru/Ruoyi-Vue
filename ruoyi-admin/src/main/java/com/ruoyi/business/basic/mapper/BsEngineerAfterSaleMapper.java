package com.ruoyi.business.basic.mapper;

import java.util.List;
import com.ruoyi.business.basic.domain.BsEngineerAfterSale;

/**
 * 售后工程师Mapper接口
 * 
 * @author hongru
 * @date 2025-04-11
 */
public interface BsEngineerAfterSaleMapper {
    /**
     * 查询售后工程师
     * 
     * @param id 售后工程师主键
     * @return 售后工程师
     */
    BsEngineerAfterSale selectBsEngineerAfterSaleById(Long id);

    /**
     * 查询售后工程师列表
     * 
     * @param bsEngineerAfterSale 售后工程师
     * @return 售后工程师集合
     */
    List<BsEngineerAfterSale> selectBsEngineerAfterSaleList(BsEngineerAfterSale bsEngineerAfterSale);

    /**
     * 新增售后工程师
     * 
     * @param bsEngineerAfterSale 售后工程师
     * @return 结果
     */
    int insertBsEngineerAfterSale(BsEngineerAfterSale bsEngineerAfterSale);

    /**
     * 修改售后工程师
     * 
     * @param bsEngineerAfterSale 售后工程师
     * @return 结果
     */
    int updateBsEngineerAfterSale(BsEngineerAfterSale bsEngineerAfterSale);

    /**
     * 删除售后工程师
     * 
     * @param id 售后工程师主键
     * @return 结果
     */
    int deleteBsEngineerAfterSaleById(Long id);

    /**
     * 批量删除售后工程师
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteBsEngineerAfterSaleByIds(Long[] ids);
}
