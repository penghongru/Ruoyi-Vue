package com.ruoyi.transport.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.transport.mapper.PortPoundMapper;
import com.ruoyi.transport.domain.PortPound;
import com.ruoyi.transport.service.IPortPoundService;
import com.ruoyi.common.utils.RequestThreadLocalUtil;

import javax.annotation.Resource;

/**
 * 港口过磅Service业务层处理
 * 
 * @author hongru
 * @date 2023-12-13
 */
@Service
public class PortPoundServiceImpl implements IPortPoundService {
    @Resource
    private PortPoundMapper portPoundMapper;

    /**
     * 查询港口过磅
     * 
     * @param id 港口过磅主键
     * @return 港口过磅
     */
    @Override
    public PortPound selectPortPoundById(Long id) {
        return portPoundMapper.selectPortPoundById(id);
    }

    /**
     * 查询港口过磅列表
     * 
     * @param portPound 港口过磅
     * @return 港口过磅
     */
    @Override
    public List<PortPound> selectPortPoundList(PortPound portPound) {
        return portPoundMapper.selectPortPoundList(portPound);
    }


    /**
     * 查询港口过磅列表
     *
     * @param  ids
     * @return 港口过磅集合
     */
    @Override
    public List<PortPound> selectPortPoundListByIds(Long[] ids){
        return portPoundMapper.selectPortPoundListByIds(ids);
    }

    /**
     * 新增港口过磅
     * 
     * @param portPound 港口过磅
     * @return 结果
     */
    @Override
    public PortPound insertPortPound(PortPound portPound) {
        portPound.setCreateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        portPound.setCreateTime(DateUtils.getNowDate());
        portPound.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        portPound.setUpdateTime(DateUtils.getNowDate());
        portPoundMapper.insertPortPound(portPound);
        return portPound;
    }

    /**
     * 修改港口过磅
     * 
     * @param portPound 港口过磅
     * @return 结果
     */
    @Override
    public PortPound updatePortPound(PortPound portPound) {
        portPound.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        portPound.setUpdateTime(DateUtils.getNowDate());
        portPoundMapper.updatePortPound(portPound);
        return portPound;
    }

    /**
     * 批量删除港口过磅
     * 
     * @param ids 需要删除的港口过磅主键
     * @return 结果
     */
    @Override
    public int deletePortPoundByIds(Long[] ids) {
        return portPoundMapper.deletePortPoundByIds(ids);
    }

    /**
     * 删除港口过磅信息
     * 
     * @param id 港口过磅主键
     * @return 结果
     */
    @Override
    public int deletePortPoundById(Long id) {
        return portPoundMapper.deletePortPoundById(id);
    }
}
