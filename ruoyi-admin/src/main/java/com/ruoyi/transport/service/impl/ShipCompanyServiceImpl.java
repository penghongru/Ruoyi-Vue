package com.ruoyi.transport.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.transport.mapper.ShipCompanyMapper;
import com.ruoyi.transport.domain.ShipCompany;
import com.ruoyi.transport.service.IShipCompanyService;

import javax.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

/**
 * 海运公司Service业务层处理
 *
 * @author hongru
 * @date 2025-03-04
 */
@Service
public class ShipCompanyServiceImpl implements IShipCompanyService {
    @Resource
    private ShipCompanyMapper shipCompanyMapper;

    /**
     * 查询海运公司
     *
     * @param id 海运公司主键
     * @return 海运公司
     */
    @Override
    public ShipCompany selectShipCompanyById(Long id) {
        return shipCompanyMapper.selectShipCompanyById(id);
    }

    /**
     * 查询海运公司列表
     *
     * @param shipCompany 海运公司
     * @return 海运公司
     */
    @Override
    public List<ShipCompany> selectShipCompanyList(ShipCompany shipCompany) {
        return shipCompanyMapper.selectShipCompanyList(shipCompany);
    }

    /**
     * 新增海运公司
     *
     * @param shipCompany 海运公司
     * @return 结果
     */
    @Override
    public int insertShipCompany(ShipCompany shipCompany) {
        return shipCompanyMapper.insertShipCompany(shipCompany);
    }

    @Transactional
    @Override
    public int insertShipCompanyBatch(List<ShipCompany> shipCompanyList) {
        return StreamUtil.of(shipCompanyList)
                .mapToInt(this::insertShipCompany)
                .sum();
    }

    /**
     * 修改海运公司
     *
     * @param shipCompany 海运公司
     * @return 结果
     */
    @Override
    public int updateShipCompany(ShipCompany shipCompany) {
        return shipCompanyMapper.updateShipCompany(shipCompany);
    }

    @Transactional
    @Override
    public int updateShipCompanyBatch(List<ShipCompany> shipCompanyList) {
        return StreamUtil.of(shipCompanyList)
                .mapToInt(this::updateShipCompany)
                .sum();
    }

    /**
     * 批量删除海运公司
     *
     * @param ids 需要删除的海运公司主键
     * @return 结果
     */
    @Override
    public int deleteShipCompanyByIds(Long[] ids) {
        return shipCompanyMapper.deleteShipCompanyByIds(ids);
    }

    /**
     * 删除海运公司信息
     *
     * @param id 海运公司主键
     * @return 结果
     */
    @Override
    public int deleteShipCompanyById(Long id) {
        return shipCompanyMapper.deleteShipCompanyById(id);
    }
}
