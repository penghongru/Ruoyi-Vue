package com.ruoyi.business.basic.service;

import java.util.List;
import com.ruoyi.business.basic.domain.BsSales;

/**
 * 销售人员Service接口
 * 
 * @author hongru
 * @date 2025-04-11
 */
public interface IBsSalesService {
    /**
     * 查询销售人员
     * 
     * @param id 销售人员主键
     * @return 销售人员
     */
    BsSales selectBsSalesById(Long id);

    /**
     * 查询销售人员列表
     * 
     * @param bsSales 销售人员
     * @return 销售人员集合
     */
    List<BsSales> selectBsSalesList(BsSales bsSales);

    /**
     * 新增销售人员
     * 
     * @param bsSales 销售人员
     * @return 结果
     */
    int insertBsSales(BsSales bsSales);

    /**
     * 批量新增销售人员
     *
     * @param bsSalesList 销售人员集合
     * @return 结果
     */
    int insertBsSalesBatch(List<BsSales> bsSalesList);

    /**
     * 修改销售人员
     * 
     * @param bsSales 销售人员
     * @return 结果
     */
    int updateBsSales(BsSales bsSales);

    /**
     * 批量修改销售人员
     * 
     * @param bsSalesList 销售人员集合
     * @return 结果
     */
    int updateBsSalesBatch(List<BsSales> bsSalesList);

    /**
     * 批量删除销售人员
     * 
     * @param ids 需要删除的销售人员主键集合
     * @return 结果
     */
    int deleteBsSalesByIds(Long[] ids);

    /**
     * 删除销售人员信息
     * 
     * @param id 销售人员主键
     * @return 结果
     */
    int deleteBsSalesById(Long id);
}
