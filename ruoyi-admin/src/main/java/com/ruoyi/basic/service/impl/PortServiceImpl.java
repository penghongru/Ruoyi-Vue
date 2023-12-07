package com.ruoyi.basic.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import com.ruoyi.basic.domain.*;
import com.ruoyi.basic.mapper.AppendixMapper;
import com.ruoyi.basic.mapper.RelCompanyAppendixMapper;
import com.ruoyi.basic.service.IAppendixService;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.system.service.ISysUserService;
import org.springframework.stereotype.Service;
import com.ruoyi.basic.mapper.PortMapper;
import com.ruoyi.basic.service.IPortService;
import com.ruoyi.common.utils.RequestThreadLocalUtil;

import javax.annotation.Resource;

/**
 * 港口Service业务层处理
 * 
 * @author hongru
 * @date 2023-12-07
 */
@Service
public class PortServiceImpl implements IPortService {
    @Resource
    private PortMapper portMapper;

    @Resource
    private IAppendixService appendixService;

    @Resource
    private ISysUserService userService;

    /**
     * 查询港口
     * 
     * @param id 港口主键
     * @return 港口
     */
    @Override
    public Port selectPortById(Long id) {
        return portMapper.selectPortById(id);
    }

    /**
     * 查询港口列表
     * 
     * @param port 港口
     * @return 港口
     */
    @Override
    public List<Port> selectPortList(Port port) {
        return portMapper.selectPortList(port);
    }


    @Override
    public PortWrapper wrapper(Port port) {
        PortWrapper wrapper = appendixService.wrapper(port, new PortWrapper());
        userService.selectUserById(wrapper.getPrincipal());
        wrapper.setPrincipalInfo(userService.selectUserById(wrapper.getPrincipal()));
        return wrapper;
    }

    /**
     * 新增港口
     * 
     * @param port 港口
     * @return 结果
     */
    @Override
    public PortWrapper insertPort(PortWrapper port) {
        port.setCreateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        port.setCreateTime(DateUtils.getNowDate());
        port.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        port.setUpdateTime(DateUtils.getNowDate());
        portMapper.insertPort(port);
        appendixService.insertAppendixList(port);
        return port;
    }

    /**
     * 修改港口
     * 
     * @param port 港口
     * @return 结果
     */
    @Override
    public PortWrapper updatePort(PortWrapper port) {
        port.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        port.setUpdateTime(DateUtils.getNowDate());
        portMapper.updatePort(port);
        appendixService.updateAppendixList(port);
        return port;
    }

    /**
     * 批量删除港口
     * 
     * @param ids 需要删除的港口主键
     * @return 结果
     */
    @Override
    public int deletePortByIds(Long[] ids) {
        for (Long id : ids) {
            appendixService.deleteAppendixList(wrapper(selectPortById(id)));
        }
        return portMapper.deletePortByIds(ids);
    }

    /**
     * 删除港口信息
     * 
     * @param id 港口主键
     * @return 结果
     */
    @Override
    public int deletePortById(Long id) {
        appendixService.deleteAppendixList(wrapper(selectPortById(id)));
        return portMapper.deletePortById(id);
    }
}
