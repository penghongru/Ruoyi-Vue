package com.ruoyi.transport.service.impl;

import java.util.List;

import com.ruoyi.basic.domain.Port;
import com.ruoyi.basic.service.IAppendixService;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.system.service.ISysUserService;
import com.ruoyi.transport.domain.FleetWrapper;
import org.springframework.stereotype.Service;
import com.ruoyi.transport.mapper.FleetMapper;
import com.ruoyi.transport.domain.Fleet;
import com.ruoyi.transport.service.IFleetService;
import com.ruoyi.common.utils.RequestThreadLocalUtil;

import javax.annotation.Resource;

/**
 * 车队Service业务层处理
 * 
 * @author hongru
 * @date 2023-12-07
 */
@Service
public class FleetServiceImpl implements IFleetService {
    @Resource
    private FleetMapper fleetMapper;

    @Resource
    private IAppendixService appendixService;

    @Resource
    private ISysUserService userService;



    @Override
    public FleetWrapper wrapper(Fleet fleet) {
        FleetWrapper wrapper = appendixService.wrapper(fleet, new FleetWrapper());
        userService.selectUserById(wrapper.getPrincipal());
        wrapper.setPrincipalInfo(userService.selectUserById(wrapper.getPrincipal()));
        return wrapper;
    }

    /**
     * 查询车队
     * 
     * @param id 车队主键
     * @return 车队
     */
    @Override
    public Fleet selectFleetById(Long id) {
        return fleetMapper.selectFleetById(id);
    }

    /**
     * 查询车队列表
     * 
     * @param fleet 车队
     * @return 车队
     */
    @Override
    public List<Fleet> selectFleetList(Fleet fleet) {
        return fleetMapper.selectFleetList(fleet);
    }

    /**
     * 新增车队
     * 
     * @param fleet 车队
     * @return 结果
     */
    @Override
    public Fleet insertFleet(FleetWrapper fleet) {
        fleet.setCreateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        fleet.setCreateTime(DateUtils.getNowDate());
        fleet.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        fleet.setUpdateTime(DateUtils.getNowDate());
        fleetMapper.insertFleet(fleet);
        appendixService.insertAppendixList(fleet);
        return fleet;
    }

    /**
     * 修改车队
     * 
     * @param fleet 车队
     * @return 结果
     */
    @Override
    public Fleet updateFleet(FleetWrapper fleet) {
        fleet.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        fleet.setUpdateTime(DateUtils.getNowDate());
        fleetMapper.updateFleet(fleet);
        appendixService.deleteAppendixList(fleet);
        return fleet;
    }

    /**
     * 批量删除车队
     * 
     * @param ids 需要删除的车队主键
     * @return 结果
     */
    @Override
    public int deleteFleetByIds(Long[] ids) {
        for (Long id : ids) {
            appendixService.deleteAppendixList(wrapper(selectFleetById(id)));
        }
        return fleetMapper.deleteFleetByIds(ids);
    }

    /**
     * 删除车队信息
     * 
     * @param id 车队主键
     * @return 结果
     */
    @Override
    public int deleteFleetById(Long id) {
        appendixService.deleteAppendixList(wrapper(selectFleetById(id)));
        return fleetMapper.deleteFleetById(id);
    }
}
