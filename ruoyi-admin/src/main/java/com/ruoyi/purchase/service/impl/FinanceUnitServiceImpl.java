package com.ruoyi.purchase.service.impl;

import java.util.List;

import com.ruoyi.basic.service.IAppendixService;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.purchase.domain.FinanceUnitWrapper;
import com.ruoyi.system.service.ISysUserService;
import org.springframework.stereotype.Service;
import com.ruoyi.purchase.mapper.FinanceUnitMapper;
import com.ruoyi.purchase.domain.FinanceUnit;
import com.ruoyi.purchase.service.IFinanceUnitService;
import com.ruoyi.common.utils.RequestThreadLocalUtil;

import javax.annotation.Resource;

/**
 * 融资单位Service业务层处理
 * 
 * @author hongru
 * @date 2023-12-07
 */
@Service
public class FinanceUnitServiceImpl implements IFinanceUnitService {
    @Resource
    private FinanceUnitMapper financeUnitMapper;

    @Resource
    private IAppendixService appendixService;

    @Resource
    private ISysUserService userService;


    @Override
    public FinanceUnitWrapper wrapper(FinanceUnit financeUnit) {
        FinanceUnitWrapper wrapper = appendixService.wrapper(financeUnit, new FinanceUnitWrapper());
        userService.selectUserById(wrapper.getPrincipal());
        wrapper.setPrincipalInfo(userService.selectUserById(wrapper.getPrincipal()));
        return wrapper;
    }
    /**
     * 查询融资单位
     * 
     * @param id 融资单位主键
     * @return 融资单位
     */
    @Override
    public FinanceUnit selectFinanceUnitById(Long id) {
        return financeUnitMapper.selectFinanceUnitById(id);
    }

    /**
     * 查询融资单位列表
     * 
     * @param financeUnit 融资单位
     * @return 融资单位
     */
    @Override
    public List<FinanceUnit> selectFinanceUnitList(FinanceUnit financeUnit) {
        return financeUnitMapper.selectFinanceUnitList(financeUnit);
    }

    /**
     * 新增融资单位
     * 
     * @param financeUnit 融资单位
     * @return 结果
     */
    @Override
    public FinanceUnitWrapper insertFinanceUnit(FinanceUnitWrapper financeUnit) {
        financeUnit.setCreateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        financeUnit.setCreateTime(DateUtils.getNowDate());
        financeUnit.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        financeUnit.setUpdateTime(DateUtils.getNowDate());
        financeUnitMapper.insertFinanceUnit(financeUnit);
        appendixService.insertAppendixList(financeUnit);
        return financeUnit;
    }

    /**
     * 修改融资单位
     * 
     * @param financeUnit 融资单位
     * @return 结果
     */
    @Override
    public FinanceUnitWrapper updateFinanceUnit(FinanceUnitWrapper financeUnit) {
        financeUnit.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        financeUnit.setUpdateTime(DateUtils.getNowDate());
        financeUnitMapper.updateFinanceUnit(financeUnit);
        appendixService.updateAppendixList(financeUnit);
        return financeUnit;
    }

    /**
     * 批量删除融资单位
     * 
     * @param ids 需要删除的融资单位主键
     * @return 结果
     */
    @Override
    public int deleteFinanceUnitByIds(Long[] ids) {
        for (Long id : ids) {
            appendixService.deleteAppendixList(wrapper(selectFinanceUnitById(id)));
        }
        return financeUnitMapper.deleteFinanceUnitByIds(ids);
    }

    /**
     * 删除融资单位信息
     * 
     * @param id 融资单位主键
     * @return 结果
     */
    @Override
    public int deleteFinanceUnitById(Long id) {
        appendixService.deleteAppendixList(wrapper(selectFinanceUnitById(id)));
        return financeUnitMapper.deleteFinanceUnitById(id);
    }
}
