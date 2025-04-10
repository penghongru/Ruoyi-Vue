package com.ruoyi.business.basic.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.business.basic.mapper.BsEngineerAfterSaleMapper;
import com.ruoyi.business.basic.domain.BsEngineerAfterSale;
import com.ruoyi.business.basic.service.IBsEngineerAfterSaleService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 售后工程师Service业务层处理
 *
 * @author hongru
 * @date 2025-04-11
 */
@Service
public class BsEngineerAfterSaleServiceImpl implements IBsEngineerAfterSaleService {
    @Resource
    private BsEngineerAfterSaleMapper bsEngineerAfterSaleMapper;

    /**
     * 查询售后工程师
     *
     * @param id 售后工程师主键
     * @return 售后工程师
     */
    @Override
    public BsEngineerAfterSale selectBsEngineerAfterSaleById(Long id) {
        return bsEngineerAfterSaleMapper.selectBsEngineerAfterSaleById(id);
    }

    /**
     * 查询售后工程师列表
     *
     * @param bsEngineerAfterSale 售后工程师
     * @return 售后工程师
     */
    @Override
    public List<BsEngineerAfterSale> selectBsEngineerAfterSaleList(BsEngineerAfterSale bsEngineerAfterSale) {
        return bsEngineerAfterSaleMapper.selectBsEngineerAfterSaleList(bsEngineerAfterSale);
    }

    /**
     * 新增售后工程师
     *
     * @param bsEngineerAfterSale 售后工程师
     * @return 结果
     */
    @Override
    public int insertBsEngineerAfterSale(BsEngineerAfterSale bsEngineerAfterSale) {
        return bsEngineerAfterSaleMapper.insertBsEngineerAfterSale(bsEngineerAfterSale);
    }

    @Transactional
    @Override
    public int insertBsEngineerAfterSaleBatch(List<BsEngineerAfterSale> bsEngineerAfterSaleList) {
        return StreamUtil.of(bsEngineerAfterSaleList)
                .mapToInt(this::insertBsEngineerAfterSale)
                .sum();
    }

    /**
     * 修改售后工程师
     *
     * @param bsEngineerAfterSale 售后工程师
     * @return 结果
     */
    @Override
    public int updateBsEngineerAfterSale(BsEngineerAfterSale bsEngineerAfterSale) {
        return bsEngineerAfterSaleMapper.updateBsEngineerAfterSale(bsEngineerAfterSale);
    }

    @Transactional
    @Override
    public int updateBsEngineerAfterSaleBatch(List<BsEngineerAfterSale> bsEngineerAfterSaleList) {
        return StreamUtil.of(bsEngineerAfterSaleList)
                .mapToInt(this::updateBsEngineerAfterSale)
                .sum();
    }

    /**
     * 批量删除售后工程师
     *
     * @param ids 需要删除的售后工程师主键
     * @return 结果
     */
    @Override
    public int deleteBsEngineerAfterSaleByIds(Long[] ids) {
        return bsEngineerAfterSaleMapper.deleteBsEngineerAfterSaleByIds(ids);
    }

    /**
     * 删除售后工程师信息
     *
     * @param id 售后工程师主键
     * @return 结果
     */
    @Override
    public int deleteBsEngineerAfterSaleById(Long id) {
        return bsEngineerAfterSaleMapper.deleteBsEngineerAfterSaleById(id);
    }
}
