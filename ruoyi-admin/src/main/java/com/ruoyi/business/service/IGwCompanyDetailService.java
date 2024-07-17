package com.ruoyi.business.service;

import java.util.List;
import java.util.Map;

import com.ruoyi.business.domain.GwCompanyDetail;

/**
 * 公司明细Service接口
 *
 * @author hongru
 * @date 2024-07-17
 */
public interface IGwCompanyDetailService {
    /**
     * 查询公司明细
     *
     * @param storageId 公司明细主键
     * @return 公司明细
     */
    GwCompanyDetail selectGwCompanyDetailByStorageId(Long storageId);

    /**
     * 查询公司明细列表
     *
     * @param gwCompanyDetail 公司明细
     * @return 公司明细集合
     */
    List<GwCompanyDetail> selectGwCompanyDetailList(GwCompanyDetail gwCompanyDetail);

    /**
     * 新增公司明细
     *
     * @param gwCompanyDetail 公司明细
     * @return 结果
     */
    int insertGwCompanyDetail(GwCompanyDetail gwCompanyDetail);

    /**
     * 批量新增公司明细
     *
     * @param gwCompanyDetailList 公司明细集合
     * @return 结果
     */
    int insertGwCompanyDetailBatch(List<GwCompanyDetail> gwCompanyDetailList);

    /**
     * 修改公司明细
     *
     * @param gwCompanyDetail 公司明细
     * @return 结果
     */
    int updateGwCompanyDetail(GwCompanyDetail gwCompanyDetail);

    /**
     * 批量修改公司明细
     *
     * @param gwCompanyDetailList 公司明细集合
     * @return 结果
     */
    int updateGwCompanyDetailBatch(List<GwCompanyDetail> gwCompanyDetailList);

    /**
     * 批量删除公司明细
     *
     * @param storageIds 需要删除的公司明细主键集合
     * @return 结果
     */
    int deleteGwCompanyDetailByStorageIds(Long[] storageIds);

    /**
     * 删除公司明细信息
     *
     * @param storageId 公司明细主键
     * @return 结果
     */
    int deleteGwCompanyDetailByStorageId(Long storageId);

    Map<String, Object> sumTotal(GwCompanyDetail gwCompanyDetail);

}
