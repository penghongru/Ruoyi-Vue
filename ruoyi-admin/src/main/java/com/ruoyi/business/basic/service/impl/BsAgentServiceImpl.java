package com.ruoyi.business.basic.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.business.basic.mapper.BsAgentMapper;
import com.ruoyi.business.basic.domain.BsAgent;
import com.ruoyi.business.basic.service.IBsAgentService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 代理商Service业务层处理
 *
 * @author hongru
 * @date 2025-04-11
 */
@Service
public class BsAgentServiceImpl implements IBsAgentService {
    @Resource
    private BsAgentMapper bsAgentMapper;

    /**
     * 查询代理商
     *
     * @param id 代理商主键
     * @return 代理商
     */
    @Override
    public BsAgent selectBsAgentById(Long id) {
        return bsAgentMapper.selectBsAgentById(id);
    }

    /**
     * 查询代理商列表
     *
     * @param bsAgent 代理商
     * @return 代理商
     */
    @Override
    public List<BsAgent> selectBsAgentList(BsAgent bsAgent) {
        return bsAgentMapper.selectBsAgentList(bsAgent);
    }

    /**
     * 新增代理商
     *
     * @param bsAgent 代理商
     * @return 结果
     */
    @Override
    public int insertBsAgent(BsAgent bsAgent) {
        return bsAgentMapper.insertBsAgent(bsAgent);
    }

    @Transactional
    @Override
    public int insertBsAgentBatch(List<BsAgent> bsAgentList) {
        return StreamUtil.of(bsAgentList)
                .mapToInt(this::insertBsAgent)
                .sum();
    }

    /**
     * 修改代理商
     *
     * @param bsAgent 代理商
     * @return 结果
     */
    @Override
    public int updateBsAgent(BsAgent bsAgent) {
        return bsAgentMapper.updateBsAgent(bsAgent);
    }

    @Transactional
    @Override
    public int updateBsAgentBatch(List<BsAgent> bsAgentList) {
        return StreamUtil.of(bsAgentList)
                .mapToInt(this::updateBsAgent)
                .sum();
    }

    /**
     * 批量删除代理商
     *
     * @param ids 需要删除的代理商主键
     * @return 结果
     */
    @Override
    public int deleteBsAgentByIds(Long[] ids) {
        return bsAgentMapper.deleteBsAgentByIds(ids);
    }

    /**
     * 删除代理商信息
     *
     * @param id 代理商主键
     * @return 结果
     */
    @Override
    public int deleteBsAgentById(Long id) {
        return bsAgentMapper.deleteBsAgentById(id);
    }
}
