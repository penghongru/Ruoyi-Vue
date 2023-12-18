package com.ruoyi.basic.service.impl;

import java.util.List;

import com.ruoyi.basic.domain.CompanyVisitRecordWrapper;
import com.ruoyi.basic.service.ICompanyService;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.system.service.ISysUserService;
import org.springframework.stereotype.Service;
import com.ruoyi.basic.mapper.CompanyVisitRecordMapper;
import com.ruoyi.basic.domain.CompanyVisitRecord;
import com.ruoyi.basic.service.ICompanyVisitRecordService;
import com.ruoyi.common.utils.RequestThreadLocalUtil;

import javax.annotation.Resource;

/**
 * 拜访记录Service业务层处理
 * 
 * @author hongru
 * @date 2023-12-19
 */
@Service
public class CompanyVisitRecordServiceImpl implements ICompanyVisitRecordService {
    @Resource
    private CompanyVisitRecordMapper companyVisitRecordMapper;

    @Resource
    private ICompanyService companyService;

    @Resource
    private ISysUserService sysUserService;

    @Override
    public CompanyVisitRecordWrapper wrapper(CompanyVisitRecord company) {
        CompanyVisitRecordWrapper wrapper = new CompanyVisitRecordWrapper();
        wrapper.copySource(company);
        if (wrapper.getCompanyId() != null && wrapper.getCompanyId() != 0) {
            wrapper.setCompanyInfo(companyService.wrapper(companyService.selectCompanyById(wrapper.getCompanyId())));
        }
        if (wrapper.getPrincipal() != null) {
            wrapper.setPrincipalInfo(sysUserService.selectUserById(wrapper.getPrincipal()));
        }
        return wrapper;
    }

    /**
     * 查询拜访记录
     * 
     * @param id 拜访记录主键
     * @return 拜访记录
     */
    @Override
    public CompanyVisitRecord selectCompanyVisitRecordById(Long id) {
        return companyVisitRecordMapper.selectCompanyVisitRecordById(id);
    }

    /**
     * 查询拜访记录列表
     * 
     * @param companyVisitRecord 拜访记录
     * @return 拜访记录
     */
    @Override
    public List<CompanyVisitRecord> selectCompanyVisitRecordList(CompanyVisitRecord companyVisitRecord) {
        return companyVisitRecordMapper.selectCompanyVisitRecordList(companyVisitRecord);
    }


    /**
     * 查询拜访记录列表
     *
     * @param  ids
     * @return 拜访记录集合
     */
    @Override
    public List<CompanyVisitRecord> selectCompanyVisitRecordListByIds(Long[] ids){
        return companyVisitRecordMapper.selectCompanyVisitRecordListByIds(ids);
    }

    /**
     * 新增拜访记录
     * 
     * @param companyVisitRecord 拜访记录
     * @return 结果
     */
    @Override
    public CompanyVisitRecord insertCompanyVisitRecord(CompanyVisitRecord companyVisitRecord) {
        companyVisitRecord.setCreateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        companyVisitRecord.setCreateTime(DateUtils.getNowDate());
        companyVisitRecord.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        companyVisitRecord.setUpdateTime(DateUtils.getNowDate());
        companyVisitRecordMapper.insertCompanyVisitRecord(companyVisitRecord);
        return companyVisitRecord;
    }

    /**
     * 修改拜访记录
     * 
     * @param companyVisitRecord 拜访记录
     * @return 结果
     */
    @Override
    public CompanyVisitRecord updateCompanyVisitRecord(CompanyVisitRecord companyVisitRecord) {
        companyVisitRecord.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        companyVisitRecord.setUpdateTime(DateUtils.getNowDate());
        companyVisitRecordMapper.updateCompanyVisitRecord(companyVisitRecord);
        return companyVisitRecord;
    }

    /**
     * 批量删除拜访记录
     * 
     * @param ids 需要删除的拜访记录主键
     * @return 结果
     */
    @Override
    public int deleteCompanyVisitRecordByIds(Long[] ids) {
        return companyVisitRecordMapper.deleteCompanyVisitRecordByIds(ids);
    }

    /**
     * 删除拜访记录信息
     * 
     * @param id 拜访记录主键
     * @return 结果
     */
    @Override
    public int deleteCompanyVisitRecordById(Long id) {
        return companyVisitRecordMapper.deleteCompanyVisitRecordById(id);
    }
}
