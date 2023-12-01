package com.ruoyi.basic.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.basic.mapper.PortMapper;
import com.ruoyi.basic.domain.Port;
import com.ruoyi.basic.service.IPortService;
import com.ruoyi.common.utils.RequestThreadLocalUtil;

import javax.annotation.Resource;

/**
 * 港口Service业务层处理
 * 
 * @author hongru
 * @date 2023-12-01
 */
@Service
public class PortServiceImpl implements IPortService {
    @Resource
    private PortMapper portMapper;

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

    /**
     * 新增港口
     * 
     * @param port 港口
     * @return 结果
     */
    @Override
    public int insertPort(Port port) {
        port.setCreateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        port.setCreateTime(DateUtils.getNowDate());
        port.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        port.setUpdateTime(DateUtils.getNowDate());
        return portMapper.insertPort(port);
    }

    /**
     * 修改港口
     * 
     * @param port 港口
     * @return 结果
     */
    @Override
    public int updatePort(Port port) {
        port.setUpdateBy(RequestThreadLocalUtil.getLoginUser().getUsername());
        port.setUpdateTime(DateUtils.getNowDate());
        return portMapper.updatePort(port);
    }

    /**
     * 批量删除港口
     * 
     * @param ids 需要删除的港口主键
     * @return 结果
     */
    @Override
    public int deletePortByIds(Long[] ids) {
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
        return portMapper.deletePortById(id);
    }
}
