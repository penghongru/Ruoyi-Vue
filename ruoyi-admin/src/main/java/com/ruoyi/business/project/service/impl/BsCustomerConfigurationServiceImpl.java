package com.ruoyi.business.project.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.common.utils.uuid.Seq;
import com.ruoyi.business.project.mapper.BsCustomerConfigurationMapper;
import com.ruoyi.business.project.domain.BsCustomerConfiguration;
import com.ruoyi.business.project.service.IBsCustomerConfigurationService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 组态管理Service业务层处理
 *
 * @author hongru
 * @date 2025-04-04
 */
@Service
public class BsCustomerConfigurationServiceImpl implements IBsCustomerConfigurationService {
    @Resource
    private BsCustomerConfigurationMapper bsCustomerConfigurationMapper;

    /**
     * 查询组态管理
     *
     * @param id 组态管理主键
     * @return 组态管理
     */
    @Override
    public BsCustomerConfiguration selectBsCustomerConfigurationById(Long id) {
        return bsCustomerConfigurationMapper.selectBsCustomerConfigurationById(id);
    }

    /**
     * 查询组态管理列表
     *
     * @param bsCustomerConfiguration 组态管理
     * @return 组态管理
     */
    @Override
    public List<BsCustomerConfiguration> selectBsCustomerConfigurationList(BsCustomerConfiguration bsCustomerConfiguration) {
        return bsCustomerConfigurationMapper.selectBsCustomerConfigurationList(bsCustomerConfiguration);
    }

    /**
     * 新增组态管理
     *
     * @param bsCustomerConfiguration 组态管理
     * @return 结果
     */
    @Override
    public int insertBsCustomerConfiguration(BsCustomerConfiguration bsCustomerConfiguration) {
        // 自动生成组态编号
        bsCustomerConfiguration.setCode(Seq.getId());
        return bsCustomerConfigurationMapper.insertBsCustomerConfiguration(bsCustomerConfiguration);
    }

    @Transactional
    @Override
    public int insertBsCustomerConfigurationBatch(List<BsCustomerConfiguration> bsCustomerConfigurationList) {
        return StreamUtil.of(bsCustomerConfigurationList)
                .mapToInt(this::insertBsCustomerConfiguration)
                .sum();
    }

    /**
     * 修改组态管理
     *
     * @param bsCustomerConfiguration 组态管理
     * @return 结果
     */
    @Override
    public int updateBsCustomerConfiguration(BsCustomerConfiguration bsCustomerConfiguration) {
        return bsCustomerConfigurationMapper.updateBsCustomerConfiguration(bsCustomerConfiguration);
    }

    @Transactional
    @Override
    public int updateBsCustomerConfigurationBatch(List<BsCustomerConfiguration> bsCustomerConfigurationList) {
        return StreamUtil.of(bsCustomerConfigurationList)
                .mapToInt(this::updateBsCustomerConfiguration)
                .sum();
    }

    /**
     * 批量删除组态管理
     *
     * @param ids 需要删除的组态管理主键
     * @return 结果
     */
    @Override
    public int deleteBsCustomerConfigurationByIds(Long[] ids) {
        return bsCustomerConfigurationMapper.deleteBsCustomerConfigurationByIds(ids);
    }

    /**
     * 删除组态管理信息
     *
     * @param id 组态管理主键
     * @return 结果
     */
    @Override
    public int deleteBsCustomerConfigurationById(Long id) {
        return bsCustomerConfigurationMapper.deleteBsCustomerConfigurationById(id);
    }

    /**
     * 根据网关编码获取最新的安卓大屏组态
     *
     * @param gatewayCode 网关编码
     * @return 组态管理
     */
    @Override
    public BsCustomerConfiguration getByGatewayCode(String gatewayCode) {
        // 查询组态类型为"安卓大屏"(type=3)的最新组态
        return bsCustomerConfigurationMapper.selectLatestByGatewayCodeAndType(gatewayCode, "3");
    }
}
