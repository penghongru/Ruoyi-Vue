package com.ruoyi.business.basic.service;

import java.util.List;
import com.ruoyi.business.basic.domain.BsAgent;

/**
 * 代理商Service接口
 * 
 * @author hongru
 * @date 2025-04-11
 */
public interface IBsAgentService {
    /**
     * 查询代理商
     * 
     * @param id 代理商主键
     * @return 代理商
     */
    BsAgent selectBsAgentById(Long id);

    /**
     * 查询代理商列表
     * 
     * @param bsAgent 代理商
     * @return 代理商集合
     */
    List<BsAgent> selectBsAgentList(BsAgent bsAgent);

    /**
     * 新增代理商
     * 
     * @param bsAgent 代理商
     * @return 结果
     */
    int insertBsAgent(BsAgent bsAgent);

    /**
     * 批量新增代理商
     *
     * @param bsAgentList 代理商集合
     * @return 结果
     */
    int insertBsAgentBatch(List<BsAgent> bsAgentList);

    /**
     * 修改代理商
     * 
     * @param bsAgent 代理商
     * @return 结果
     */
    int updateBsAgent(BsAgent bsAgent);

    /**
     * 批量修改代理商
     * 
     * @param bsAgentList 代理商集合
     * @return 结果
     */
    int updateBsAgentBatch(List<BsAgent> bsAgentList);

    /**
     * 批量删除代理商
     * 
     * @param ids 需要删除的代理商主键集合
     * @return 结果
     */
    int deleteBsAgentByIds(Long[] ids);

    /**
     * 删除代理商信息
     * 
     * @param id 代理商主键
     * @return 结果
     */
    int deleteBsAgentById(Long id);

    boolean containsAgent(Long deptId);

    /**
     * 同步渠道伙伴的销售人员信息到下级数据
     * 包括：直属设备、终端客户、终端客户的设备
     *
     * @param agentId 渠道伙伴ID
     * @return 影响的记录数
     */
    int syncSalesToChildren(Long agentId);
}
