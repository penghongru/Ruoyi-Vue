package com.ruoyi.business.basic.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.business.basic.mapper.CommonPartnerContractMapper;
import com.ruoyi.business.basic.domain.CommonPartnerContract;
import com.ruoyi.business.basic.service.ICommonPartnerContractService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 其他合作商协议Service业务层处理
 *
 * @author hongru
 * @date 2025-03-02
 */
@Service
public class CommonPartnerContractServiceImpl implements ICommonPartnerContractService {
    @Resource
    private CommonPartnerContractMapper commonPartnerContractMapper;

    /**
     * 查询其他合作商协议
     *
     * @param id 其他合作商协议主键
     * @return 其他合作商协议
     */
    @Override
    public CommonPartnerContract selectCommonPartnerContractById(Long id) {
        return commonPartnerContractMapper.selectCommonPartnerContractById(id);
    }

    /**
     * 查询其他合作商协议列表
     *
     * @param commonPartnerContract 其他合作商协议
     * @return 其他合作商协议
     */
    @Override
    public List<CommonPartnerContract> selectCommonPartnerContractList(CommonPartnerContract commonPartnerContract) {
        return commonPartnerContractMapper.selectCommonPartnerContractList(commonPartnerContract);
    }

    /**
     * 新增其他合作商协议
     *
     * @param commonPartnerContract 其他合作商协议
     * @return 结果
     */
    @Override
    public int insertCommonPartnerContract(CommonPartnerContract commonPartnerContract) {
        return commonPartnerContractMapper.insertCommonPartnerContract(commonPartnerContract);
    }

    @Transactional
    @Override
    public int insertCommonPartnerContractBatch(List<CommonPartnerContract> commonPartnerContractList) {
        return StreamUtil.of(commonPartnerContractList)
                .mapToInt(this::insertCommonPartnerContract)
                .sum();
    }

    /**
     * 修改其他合作商协议
     *
     * @param commonPartnerContract 其他合作商协议
     * @return 结果
     */
    @Override
    public int updateCommonPartnerContract(CommonPartnerContract commonPartnerContract) {
        return commonPartnerContractMapper.updateCommonPartnerContract(commonPartnerContract);
    }

    @Transactional
    @Override
    public int updateCommonPartnerContractBatch(List<CommonPartnerContract> commonPartnerContractList) {
        return StreamUtil.of(commonPartnerContractList)
                .mapToInt(this::updateCommonPartnerContract)
                .sum();
    }

    /**
     * 批量删除其他合作商协议
     *
     * @param ids 需要删除的其他合作商协议主键
     * @return 结果
     */
    @Override
    public int deleteCommonPartnerContractByIds(Long[] ids) {
        return commonPartnerContractMapper.deleteCommonPartnerContractByIds(ids);
    }

    /**
     * 删除其他合作商协议信息
     *
     * @param id 其他合作商协议主键
     * @return 结果
     */
    @Override
    public int deleteCommonPartnerContractById(Long id) {
        return commonPartnerContractMapper.deleteCommonPartnerContractById(id);
    }
}
