package com.ruoyi.basic.service;

import java.util.List;
import com.ruoyi.basic.domain.RelCompanyAppendix;

/**
 * 公司附件关联Service接口
 * 
 * @author hongru
 * @date 2023-12-06
 */
public interface IRelCompanyAppendixService {
    /**
     * 查询公司附件关联
     * 
     * @param companyId 公司附件关联主键
     * @return 公司附件关联
     */
     RelCompanyAppendix selectRelCompanyAppendixByCompanyId(Long companyId);

    /**
     * 查询公司附件关联列表
     * 
     * @param relCompanyAppendix 公司附件关联
     * @return 公司附件关联集合
     */
     List<RelCompanyAppendix> selectRelCompanyAppendixList(RelCompanyAppendix relCompanyAppendix);

    /**
     * 新增公司附件关联
     * 
     * @param relCompanyAppendix 公司附件关联
     * @return 结果
     */
     int insertRelCompanyAppendix(RelCompanyAppendix relCompanyAppendix);

    /**
     * 修改公司附件关联
     * 
     * @param relCompanyAppendix 公司附件关联
     * @return 结果
     */
     int updateRelCompanyAppendix(RelCompanyAppendix relCompanyAppendix);

    /**
     * 批量删除公司附件关联
     * 
     * @param companyIds 需要删除的公司附件关联主键集合
     * @return 结果
     */
     int deleteRelCompanyAppendixByCompanyIds(Long[] companyIds);

    /**
     * 删除公司附件关联信息
     * 
     * @param companyId 公司附件关联主键
     * @return 结果
     */
     int deleteRelCompanyAppendixByCompanyId(Long companyId);
}
