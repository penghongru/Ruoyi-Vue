package com.ruoyi.storage.service;

import com.ruoyi.storage.domain.Returned;
import com.ruoyi.storage.domain.ReturnedDetail;
import com.ruoyi.storage.domain.ReturnedImport;
import com.ruoyi.storage.domain.ReturnedProductImport;

import java.util.List;

/**
 * 退货Service接口
 *
 * @author hongru
 * @date 2024-07-10
 */
public interface IReturnedService {
    /**
     * 查询退货
     *
     * @param id 退货主键
     * @return 退货
     */
    Returned selectReturnedById(Long id);

    /**
     * 查询退货列表
     *
     * @param returned 退货
     * @return 退货集合
     */
    List<Returned> selectReturnedList(Returned returned);

    /**
     * 新增退货
     *
     * @param returned 退货
     * @return 结果
     */
    int insertReturned(Returned returned);

    /**
     * 批量新增退货
     *
     * @param returnedList 退货集合
     * @return 结果
     */
    int insertReturnedBatch(List<Returned> returnedList);

    /**
     * 修改退货
     *
     * @param returned 退货
     * @return 结果
     */
    int updateReturned(Returned returned);

    /**
     * 批量修改退货
     *
     * @param returnedList 退货集合
     * @return 结果
     */
    int updateReturnedBatch(List<Returned> returnedList);

    /**
     * 批量删除退货
     *
     * @param ids 需要删除的退货主键集合
     * @return 结果
     */
    int deleteReturnedByIds(Long[] ids);

    /**
     * 删除退货信息
     *
     * @param id 退货主键
     * @return 结果
     */
    int deleteReturnedById(Long id);

    List<Returned> reactImportData(List<ReturnedImport> importList);

    List<ReturnedDetail> reactReturnImportData(List<ReturnedProductImport> importList);
}
