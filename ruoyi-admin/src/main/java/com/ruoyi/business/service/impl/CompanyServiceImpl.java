package com.ruoyi.business.service.impl;

import com.ruoyi.business.domain.Company;
import com.ruoyi.business.domain.OutboundOrder;
import com.ruoyi.business.domain.Product;
import com.ruoyi.business.domain.ReceiveBill;
import com.ruoyi.business.domain.response.CompanyReceiveBill;
import com.ruoyi.business.domain.response.StorageStock;
import com.ruoyi.business.mapper.*;
import com.ruoyi.business.service.ICompanyService;
import com.ruoyi.common.utils.StreamUtil;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * 公司Service业务层处理
 *
 * @author hongru
 * @date 2024-03-01
 */
@Service
public class CompanyServiceImpl implements ICompanyService {
    @Resource
    private CompanyMapper companyMapper;

    @Resource
    private ProductMapper productMapper;

    @Resource
    private StorageOrderMapper storageOrderMapper;

    @Resource
    private OutboundOrderMapper outboundOrderMapper;

    @Resource
    private ReceiveBillMapper receiveBillMapper;

    /**
     * 查询公司
     *
     * @param companyId 公司主键
     * @return 公司
     */
    @Override
    public Company selectCompanyByCompanyId(Long companyId) {
        return companyMapper.selectCompanyByCompanyId(companyId);
    }

    /**
     * 查询公司列表
     *
     * @param company 公司
     * @return 公司
     */
    @Override
    public List<Company> selectCompanyList(Company company) {
        return companyMapper.selectCompanyList(company);
    }

    @Override
    public List<CompanyReceiveBill> selectReceiveBill(Company company) {
        return Optional.ofNullable(companyMapper.selectCompanyList(company))
                .map(Collection::stream)
                .orElse(Stream.empty())
                .map(CompanyReceiveBill::new)
                .peek(companyReceiveBill -> {
                    ReceiveBill receiveBillQuery = new ReceiveBill();
                    receiveBillQuery.setCompanyId(companyReceiveBill.getCompanyId());
                    companyReceiveBill.setReceiveBills(receiveBillMapper.selectReceiveBillList(receiveBillQuery));
                })
                .collect(Collectors.toList());
    }
    @Override
    public List<StorageStock> selectStockList(Company company) {
        company.setCompanyType("6");
        return Optional.ofNullable(companyMapper.selectCompanyList(company))
                .map(Collection::stream)
                .orElse(Stream.empty())
                .map(StorageStock::new)
                .peek(storageStock -> storageStock.setProductStocks(selectProductStockList(storageStock.getCompanyId())))
                .collect(Collectors.toList());
    }

    public List<StorageStock.ProductStock> selectProductStockList(long companyId) {
        return Optional.ofNullable(productMapper.selectStockProductListByCompanyId(companyId))
                .map(Collection::stream)
                .orElse(Stream.empty())
                .map(StorageStock.ProductStock::new)
                .filter(stock -> Objects.nonNull(stock.getProductId()))
                .peek(productStock -> productStock.setStock(
                        Optional.ofNullable(storageOrderMapper.selectStorageProductStock(companyId, productStock.getProductId())).orElse(0.0)
                        -
                        Optional.ofNullable(outboundOrderMapper.selectOutboundProductStock(companyId, productStock.getProductId())).orElse(0.0)
                ))
                .collect(Collectors.toList());
    }

    /**
     * 新增公司
     *
     * @param company 公司
     * @return 结果
     */
    @Override
    public int insertCompany(Company company) {
        return companyMapper.insertCompany(company);
    }

    @Transactional
    @Override
    public int insertCompanyBatch(List<Company> companyList) {
        return StreamUtil.of(companyList)
                .mapToInt(this::insertCompany)
                .sum();
    }

    /**
     * 修改公司
     *
     * @param company 公司
     * @return 结果
     */
    @Override
    public int updateCompany(Company company) {
        return companyMapper.updateCompany(company);
    }

    @Transactional
    @Override
    public int updateCompanyBatch(List<Company> companyList) {
        return StreamUtil.of(companyList)
                .mapToInt(this::updateCompany)
                .sum();
    }

    /**
     * 批量删除公司
     *
     * @param companyIds 需要删除的公司主键
     * @return 结果
     */
    @Override
    public int deleteCompanyByCompanyIds(Long[] companyIds) {
        return companyMapper.deleteCompanyByCompanyIds(companyIds);
    }

    /**
     * 删除公司信息
     *
     * @param companyId 公司主键
     * @return 结果
     */
    @Override
    public int deleteCompanyByCompanyId(Long companyId) {
        return companyMapper.deleteCompanyByCompanyId(companyId);
    }

}
