package com.ruoyi.basic.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.basic.mapper.TransportFleetMapper;
import com.ruoyi.basic.domain.TransportFleet;
import com.ruoyi.basic.service.ITransportFleetService;
import com.ruoyi.common.utils.RequestThreadLocalUtil;

import javax.annotation.Resource;

/**
 * 运输车队Service业务层处理
 * 
 * @author hongru
 * @date 2023-11-30
 */
@Service
public class TransportFleetServiceImpl implements ITransportFleetService {
    @Resource
    private TransportFleetMapper transportFleetMapper;

    /**
     * 查询运输车队
     * 
     * @param id 运输车队主键
     * @return 运输车队
     */
    @Override
    public TransportFleet selectTransportFleetById(Long id) {
        return transportFleetMapper.selectTransportFleetById(id);
    }

    /**
     * 查询运输车队列表
     * 
     * @param transportFleet 运输车队
     * @return 运输车队
     */
    @Override
    public List<TransportFleet> selectTransportFleetList(TransportFleet transportFleet) {
        return transportFleetMapper.selectTransportFleetList(transportFleet);
    }

    /**
     * 新增运输车队
     * 
     * @param transportFleet 运输车队
     * @return 结果
     */
    @Override
    public int insertTransportFleet(TransportFleet transportFleet) {
        transportFleet.setCreateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        transportFleet.setCreateTime(DateUtils.getNowDate());
        transportFleet.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        transportFleet.setUpdateTime(DateUtils.getNowDate());
        return transportFleetMapper.insertTransportFleet(transportFleet);
    }

    /**
     * 修改运输车队
     * 
     * @param transportFleet 运输车队
     * @return 结果
     */
    @Override
    public int updateTransportFleet(TransportFleet transportFleet) {
        transportFleet.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        transportFleet.setUpdateTime(DateUtils.getNowDate());
        return transportFleetMapper.updateTransportFleet(transportFleet);
    }

    /**
     * 批量删除运输车队
     * 
     * @param ids 需要删除的运输车队主键
     * @return 结果
     */
    @Override
    public int deleteTransportFleetByIds(Long[] ids) {
        return transportFleetMapper.deleteTransportFleetByIds(ids);
    }

    /**
     * 删除运输车队信息
     * 
     * @param id 运输车队主键
     * @return 结果
     */
    @Override
    public int deleteTransportFleetById(Long id) {
        return transportFleetMapper.deleteTransportFleetById(id);
    }
}
