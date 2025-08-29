package com.ruoyi.business.basic.mapper;

import java.util.List;
import com.ruoyi.business.basic.domain.BsAgent;
import org.apache.ibatis.annotations.Param;

/**
 * 代理商Mapper接口
 * 
 * @author hongru
 * @date 2025-04-11
 */
public interface BsAgentMapper {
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
     * 修改代理商
     * 
     * @param bsAgent 代理商
     * @return 结果
     */
    int updateBsAgent(BsAgent bsAgent);

    /**
     * 删除代理商
     * 
     * @param id 代理商主键
     * @return 结果
     */
    int deleteBsAgentById(Long id);

    /**
     * 批量删除代理商
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteBsAgentByIds(Long[] ids);

    /**
     * 查询指定范围内代理商的最大ID
     *
     * @param minId 最小ID
     * @param maxId 最大ID
     * @return 最大ID
     */
    Long selectMaxAgentIdInRange(@Param("minId") Long minId, @Param("maxId") Long maxId);

    /**
     * 根据用户ID查询代理商信息
     *
     * @param userId 用户ID
     * @return 代理商信息
     */
    BsAgent selectBsAgentByUserId(@Param("userId") Long userId);

    int countAgentByDeptId(Long deptId);
}
