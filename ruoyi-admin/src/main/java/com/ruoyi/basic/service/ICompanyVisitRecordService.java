package com.ruoyi.basic.service;

import java.util.List;
import com.ruoyi.basic.domain.CompanyVisitRecord;
import com.ruoyi.basic.domain.CompanyVisitRecordWrapper;

/**
 * 拜访记录Service接口
 * 
 * @author hongru
 * @date 2023-12-19
 */
public interface ICompanyVisitRecordService {
    CompanyVisitRecordWrapper wrapper(CompanyVisitRecord company);

    /**
     * 查询拜访记录
     * 
     * @param id 拜访记录主键
     * @return 拜访记录
     */
     CompanyVisitRecord selectCompanyVisitRecordById(Long id);

    /**
     * 查询拜访记录列表
     *
     * @param  ids
     * @return 拜访记录集合
     */
    List<CompanyVisitRecord> selectCompanyVisitRecordListByIds(Long[] ids);

    /**
     * 查询拜访记录列表
     * 
     * @param companyVisitRecord 拜访记录
     * @return 拜访记录集合
     */
     List<CompanyVisitRecord> selectCompanyVisitRecordList(CompanyVisitRecord companyVisitRecord);

    /**
     * 新增拜访记录
     * 
     * @param companyVisitRecord 拜访记录
     * @return 结果
     */
     CompanyVisitRecord insertCompanyVisitRecord(CompanyVisitRecord companyVisitRecord);

    /**
     * 修改拜访记录
     * 
     * @param companyVisitRecord 拜访记录
     * @return 结果
     */
     CompanyVisitRecord updateCompanyVisitRecord(CompanyVisitRecord companyVisitRecord);

    /**
     * 批量删除拜访记录
     * 
     * @param ids 需要删除的拜访记录主键集合
     * @return 结果
     */
     int deleteCompanyVisitRecordByIds(Long[] ids);

    /**
     * 删除拜访记录信息
     * 
     * @param id 拜访记录主键
     * @return 结果
     */
     int deleteCompanyVisitRecordById(Long id);
}
