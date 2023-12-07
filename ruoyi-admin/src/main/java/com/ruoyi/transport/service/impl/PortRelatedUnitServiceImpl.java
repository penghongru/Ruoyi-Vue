package com.ruoyi.transport.service.impl;

import java.util.List;

import com.ruoyi.basic.service.IAppendixService;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.system.service.ISysUserService;
import com.ruoyi.transport.domain.PortRelatedUnitWrapper;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import com.ruoyi.common.utils.StringUtils;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.transport.domain.PortRelatedUnitFee;
import com.ruoyi.transport.mapper.PortRelatedUnitMapper;
import com.ruoyi.transport.domain.PortRelatedUnit;
import com.ruoyi.transport.service.IPortRelatedUnitService;
import com.ruoyi.common.utils.RequestThreadLocalUtil;

import javax.annotation.Resource;

/**
 * 港口相关单位Service业务层处理
 * 
 * @author hongru
 * @date 2023-12-07
 */
@Service
public class PortRelatedUnitServiceImpl implements IPortRelatedUnitService {
    @Resource
    private PortRelatedUnitMapper portRelatedUnitMapper;

    @Resource
    private IAppendixService appendixService;

    @Resource
    private ISysUserService userService;

    @Override
    public PortRelatedUnitWrapper wrapper(PortRelatedUnit port) {
        PortRelatedUnitWrapper wrapper = appendixService.wrapper(port, new PortRelatedUnitWrapper());
        userService.selectUserById(wrapper.getPrincipal());
        wrapper.setPrincipalInfo(userService.selectUserById(wrapper.getPrincipal()));
        return wrapper;
    }

    /**
     * 查询港口相关单位
     * 
     * @param id 港口相关单位主键
     * @return 港口相关单位
     */
    @Override
    public PortRelatedUnit selectPortRelatedUnitById(Long id) {
        return portRelatedUnitMapper.selectPortRelatedUnitById(id);
    }

    /**
     * 查询港口相关单位列表
     * 
     * @param portRelatedUnit 港口相关单位
     * @return 港口相关单位
     */
    @Override
    public List<PortRelatedUnit> selectPortRelatedUnitList(PortRelatedUnit portRelatedUnit) {
        return portRelatedUnitMapper.selectPortRelatedUnitList(portRelatedUnit);
    }

    /**
     * 新增港口相关单位
     * 
     * @param portRelatedUnit 港口相关单位
     * @return 结果
     */
    @Transactional
    @Override
    public PortRelatedUnitWrapper insertPortRelatedUnit(PortRelatedUnitWrapper portRelatedUnit) {
        portRelatedUnit.setCreateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        portRelatedUnit.setCreateTime(DateUtils.getNowDate());
        portRelatedUnit.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        portRelatedUnit.setUpdateTime(DateUtils.getNowDate());
        int rows = portRelatedUnitMapper.insertPortRelatedUnit(portRelatedUnit);
        insertPortRelatedUnitFee(portRelatedUnit);
        appendixService.insertAppendixList(portRelatedUnit);
        return portRelatedUnit;
    }

    /**
     * 修改港口相关单位
     * 
     * @param portRelatedUnit 港口相关单位
     * @return 结果
     */
    @Transactional
    @Override
    public PortRelatedUnitWrapper updatePortRelatedUnit(PortRelatedUnitWrapper portRelatedUnit) {
        portRelatedUnit.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        portRelatedUnit.setUpdateTime(DateUtils.getNowDate());
        portRelatedUnitMapper.deletePortRelatedUnitFeeByUnitId(portRelatedUnit.getId());
        insertPortRelatedUnitFee(portRelatedUnit);
        portRelatedUnitMapper.updatePortRelatedUnit(portRelatedUnit);
        appendixService.updateAppendixList(portRelatedUnit);
        return portRelatedUnit;
    }

    /**
     * 批量删除港口相关单位
     * 
     * @param ids 需要删除的港口相关单位主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deletePortRelatedUnitByIds(Long[] ids) {
        portRelatedUnitMapper.deletePortRelatedUnitFeeByUnitIds(ids);
        for (Long id : ids) {
            appendixService.deleteAppendixList(wrapper(selectPortRelatedUnitById(id)));
        }
        return portRelatedUnitMapper.deletePortRelatedUnitByIds(ids);
    }

    /**
     * 删除港口相关单位信息
     * 
     * @param id 港口相关单位主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deletePortRelatedUnitById(Long id) {
        portRelatedUnitMapper.deletePortRelatedUnitFeeByUnitId(id);
        appendixService.deleteAppendixList(wrapper(selectPortRelatedUnitById(id)));
        return portRelatedUnitMapper.deletePortRelatedUnitById(id);
    }

    /**
     * 新增港口相关单位费用信息
     * 
     * @param portRelatedUnit 港口相关单位对象
     */
    public void insertPortRelatedUnitFee(PortRelatedUnit portRelatedUnit) {
        List<PortRelatedUnitFee> portRelatedUnitFeeList = portRelatedUnit.getPortRelatedUnitFeeList();
        Long id = portRelatedUnit.getId();
        if (StringUtils.isNotNull(portRelatedUnitFeeList)) {
            List<PortRelatedUnitFee> list = new ArrayList<PortRelatedUnitFee>();
            for (PortRelatedUnitFee portRelatedUnitFee : portRelatedUnitFeeList){
                portRelatedUnitFee.setUnitId(id);
                list.add(portRelatedUnitFee);
            }
            if (list.size() > 0) {
                portRelatedUnitMapper.batchPortRelatedUnitFee(list);
            }
        }
    }
}
