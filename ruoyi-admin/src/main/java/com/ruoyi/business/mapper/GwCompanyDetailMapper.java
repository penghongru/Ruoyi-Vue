package com.ruoyi.business.mapper;

import java.util.List;

import com.ruoyi.business.domain.GwCompanyDetail;

/**
 * 公司明细Mapper接口
 *
 * @author hongru
 * @date 2024-07-17
 */
public interface GwCompanyDetailMapper {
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
     * 修改公司明细
     *
     * @param gwCompanyDetail 公司明细
     * @return 结果
     */
    int updateGwCompanyDetail(GwCompanyDetail gwCompanyDetail);

    /**
     * 删除公司明细
     *
     * @param storageId 公司明细主键
     * @return 结果
     */
    int deleteGwCompanyDetailByStorageId(Long storageId);

    /**
     * 批量删除公司明细
     *
     * @param storageIds 需要删除的数据主键集合
     * @return 结果
     */
    int deleteGwCompanyDetailByStorageIds(Long[] storageIds);

    Double sumReceive(GwCompanyDetail gwCompanyDetail);

    Double sumPay(GwCompanyDetail gwCompanyDetail);
}
