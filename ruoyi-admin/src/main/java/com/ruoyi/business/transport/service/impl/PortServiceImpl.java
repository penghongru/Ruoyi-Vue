package com.ruoyi.business.transport.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.business.transport.mapper.PortMapper;
import com.ruoyi.business.transport.domain.Port;
import com.ruoyi.business.transport.service.IPortService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 港口Service业务层处理
 *
 * @author hongru
 * @date 2025-03-02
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
        return portMapper.insertPort(port);
    }

    @Transactional
    @Override
    public int insertPortBatch(List<Port> portList) {
        return StreamUtil.of(portList)
                .mapToInt(this::insertPort)
                .sum();
    }

    /**
     * 修改港口
     *
     * @param port 港口
     * @return 结果
     */
    @Override
    public int updatePort(Port port) {
        return portMapper.updatePort(port);
    }

    @Transactional
    @Override
    public int updatePortBatch(List<Port> portList) {
        return StreamUtil.of(portList)
                .mapToInt(this::updatePort)
                .sum();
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
