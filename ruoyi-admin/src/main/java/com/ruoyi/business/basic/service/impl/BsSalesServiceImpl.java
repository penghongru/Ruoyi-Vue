package com.ruoyi.business.basic.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.business.basic.mapper.BsSalesMapper;
import com.ruoyi.business.basic.domain.BsSales;
import com.ruoyi.business.basic.service.IBsSalesService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 销售人员Service业务层处理
 *
 * @author hongru
 * @date 2025-04-12
 */
@Service
public class BsSalesServiceImpl implements IBsSalesService {
    @Resource
    private BsSalesMapper bsSalesMapper;

    /**
     * 查询销售人员
     *
     * @param id 销售人员主键
     * @return 销售人员
     */
    @Override
    public BsSales selectBsSalesById(Long id) {
        return bsSalesMapper.selectBsSalesById(id);
    }

    /**
     * 查询销售人员列表
     *
     * @param bsSales 销售人员
     * @return 销售人员
     */
    @Override
    public List<BsSales> selectBsSalesList(BsSales bsSales) {
        return bsSalesMapper.selectBsSalesList(bsSales);
    }

    /**
     * 新增销售人员
     *
     * @param bsSales 销售人员
     * @return 结果
     */
    @Override
    public int insertBsSales(BsSales bsSales) {
        return bsSalesMapper.insertBsSales(bsSales);
    }

    @Transactional
    @Override
    public int insertBsSalesBatch(List<BsSales> bsSalesList) {
        return StreamUtil.of(bsSalesList)
                .mapToInt(this::insertBsSales)
                .sum();
    }

    /**
     * 修改销售人员
     *
     * @param bsSales 销售人员
     * @return 结果
     */
    @Override
    public int updateBsSales(BsSales bsSales) {
        return bsSalesMapper.updateBsSales(bsSales);
    }

    @Transactional
    @Override
    public int updateBsSalesBatch(List<BsSales> bsSalesList) {
        return StreamUtil.of(bsSalesList)
                .mapToInt(this::updateBsSales)
                .sum();
    }

    /**
     * 批量删除销售人员
     *
     * @param ids 需要删除的销售人员主键
     * @return 结果
     */
    @Override
    public int deleteBsSalesByIds(Long[] ids) {
        return bsSalesMapper.deleteBsSalesByIds(ids);
    }

    /**
     * 删除销售人员信息
     *
     * @param id 销售人员主键
     * @return 结果
     */
    @Override
    public int deleteBsSalesById(Long id) {
        return bsSalesMapper.deleteBsSalesById(id);
    }
}
