package com.ruoyi.basic.service.impl;

import java.util.List;

import com.ruoyi.basic.domain.CompanyWrapper;
import com.ruoyi.basic.domain.SalesAreaWrapper;
import com.ruoyi.basic.service.ICompanyService;
import com.ruoyi.basic.service.IPortService;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.system.service.ISysUserService;
import org.springframework.stereotype.Service;
import com.ruoyi.basic.mapper.SalesAreaMapper;
import com.ruoyi.basic.domain.SalesArea;
import com.ruoyi.basic.service.ISalesAreaService;
import com.ruoyi.common.utils.RequestThreadLocalUtil;

import javax.annotation.Resource;

/**
 * 销售区域Service业务层处理
 * 
 * @author hongru
 * @date 2023-12-07
 */
@Service
public class SalesAreaServiceImpl implements ISalesAreaService {
    @Resource
    private SalesAreaMapper salesAreaMapper;

    @Resource
    private ISysUserService userService;

    @Resource
    private ICompanyService companyService;

    @Override
    public SalesAreaWrapper wrapper(SalesArea salesArea) {
        SalesAreaWrapper wrapper = new SalesAreaWrapper();
        wrapper.copySource(salesArea);
        wrapper.setPrincipalInfo(userService.selectUserById(wrapper.getPrincipal()));
        wrapper.setPortInfo(companyService.wrapper(companyService.selectCompanyById(wrapper.getPort())));
        return wrapper;
    }

    /**
     * 查询销售区域
     * 
     * @param id 销售区域主键
     * @return 销售区域
     */
    @Override
    public SalesArea selectSalesAreaById(Long id) {
        return salesAreaMapper.selectSalesAreaById(id);
    }

    /**
     * 查询销售区域列表
     * 
     * @param salesArea 销售区域
     * @return 销售区域
     */
    @Override
    public List<SalesArea> selectSalesAreaList(SalesArea salesArea) {
        return salesAreaMapper.selectSalesAreaList(salesArea);
    }

    /**
     * 新增销售区域
     * 
     * @param salesArea 销售区域
     * @return 结果
     */
    @Override
    public SalesArea insertSalesArea(SalesArea salesArea) {
        salesArea.setCreateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        salesArea.setCreateTime(DateUtils.getNowDate());
        salesArea.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        salesArea.setUpdateTime(DateUtils.getNowDate());
        salesAreaMapper.insertSalesArea(salesArea);
        return salesArea;
    }

    /**
     * 修改销售区域
     * 
     * @param salesArea 销售区域
     * @return 结果
     */
    @Override
    public SalesArea updateSalesArea(SalesArea salesArea) {
        salesArea.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        salesArea.setUpdateTime(DateUtils.getNowDate());
        salesAreaMapper.updateSalesArea(salesArea);
        return salesArea;
    }

    /**
     * 批量删除销售区域
     * 
     * @param ids 需要删除的销售区域主键
     * @return 结果
     */
    @Override
    public int deleteSalesAreaByIds(Long[] ids) {
        return salesAreaMapper.deleteSalesAreaByIds(ids);
    }

    /**
     * 删除销售区域信息
     * 
     * @param id 销售区域主键
     * @return 结果
     */
    @Override
    public int deleteSalesAreaById(Long id) {
        return salesAreaMapper.deleteSalesAreaById(id);
    }
}
