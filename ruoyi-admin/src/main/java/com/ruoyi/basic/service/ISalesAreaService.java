package com.ruoyi.basic.service;

import java.util.List;
import com.ruoyi.basic.domain.SalesArea;
import com.ruoyi.basic.domain.SalesAreaWrapper;

/**
 * 销售区域Service接口
 * 
 * @author hongru
 * @date 2023-12-07
 */
public interface ISalesAreaService {
    SalesAreaWrapper wrapper(SalesArea salesArea);

    /**
     * 查询销售区域
     * 
     * @param id 销售区域主键
     * @return 销售区域
     */
     SalesArea selectSalesAreaById(Long id);

    /**
     * 查询销售区域列表
     * 
     * @param salesArea 销售区域
     * @return 销售区域集合
     */
     List<SalesArea> selectSalesAreaList(SalesArea salesArea);

    /**
     * 新增销售区域
     * 
     * @param salesArea 销售区域
     * @return 结果
     */
     SalesArea insertSalesArea(SalesArea salesArea);

    /**
     * 修改销售区域
     * 
     * @param salesArea 销售区域
     * @return 结果
     */
     SalesArea updateSalesArea(SalesArea salesArea);

    /**
     * 批量删除销售区域
     * 
     * @param ids 需要删除的销售区域主键集合
     * @return 结果
     */
     int deleteSalesAreaByIds(Long[] ids);

    /**
     * 删除销售区域信息
     * 
     * @param id 销售区域主键
     * @return 结果
     */
     int deleteSalesAreaById(Long id);
}
