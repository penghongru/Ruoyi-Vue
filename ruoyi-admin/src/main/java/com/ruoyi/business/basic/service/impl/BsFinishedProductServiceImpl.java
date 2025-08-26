package com.ruoyi.business.basic.service.impl;

import java.util.*;
import java.util.stream.Collectors;
import com.ruoyi.common.utils.uuid.IdUtils;
import com.ruoyi.common.utils.SecurityUtils;
import java.math.BigDecimal;
import javax.annotation.Resource;
import org.apache.ibatis.session.ExecutorType;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;

import com.ruoyi.constants.BelongType;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.utils.BelongUtil;
import com.ruoyi.utils.Belong;
import com.ruoyi.business.basic.mapper.BsFinishedProductMapper;
import com.ruoyi.business.basic.domain.BsFinishedProduct;
import com.ruoyi.business.basic.service.IBsFinishedProductService;

/**
 * 产成品库Service业务层处理
 *
 * @author hongru
 * @date 2025-08-09
 */
@Service
public class BsFinishedProductServiceImpl implements IBsFinishedProductService {
    @Resource
    private BsFinishedProductMapper bsFinishedProductMapper;
    @Resource
    private BelongUtil belongUtil;
    @Resource
    private SqlSessionFactory sqlSessionFactory;

    /**
     * 查询产成品库
     *
     * @param id 产成品库主键
     * @return 产成品库
     */
    @Override
    public BsFinishedProduct selectBsFinishedProductById(Long id) {
        return bsFinishedProductMapper.selectBsFinishedProductById(id);
    }

    /**
     * 查询产成品库列表
     *
     * @param bsFinishedProduct 产成品库
     * @return 产成品库
     */
    @Override
    public List<BsFinishedProduct> selectBsFinishedProductList(BsFinishedProduct bsFinishedProduct) {
        return bsFinishedProductMapper.selectBsFinishedProductList(bsFinishedProduct);
    }

    /**
     * 新增产成品库
     *
     * @param bsFinishedProduct 产成品库
     * @return 结果
     */
    @Override
    public int insertBsFinishedProduct(BsFinishedProduct bsFinishedProduct) {
        // 检查编号是否已存在
        if (checkCodeExists(bsFinishedProduct.getCode())) {
            throw new RuntimeException("产成品编号已存在：" + bsFinishedProduct.getCode());
        }

        // 自动设置归属信息
        Belong belong = belongUtil.getBelong();
        if (belong != null) {
            BelongUtil.belongSet(bsFinishedProduct, belong);
        }

        Date nowDate = DateUtils.getNowDate();
        bsFinishedProduct.setCreateTime(nowDate);
        bsFinishedProduct.setUpdateTime(nowDate);
        bsFinishedProduct.setDelFlag("0");

        return bsFinishedProductMapper.insertBsFinishedProduct(bsFinishedProduct);
    }

    /**
     * 批量新增产成品库
     *
     * @param bsFinishedProductList 产成品库集合
     * @return 结果
     */
    @Override
    @Transactional
    public int insertBsFinishedProductBatch(List<BsFinishedProduct> bsFinishedProductList) {
        Date nowDate = DateUtils.getNowDate();
        for (BsFinishedProduct product : bsFinishedProductList) {
            product.setCreateTime(nowDate);
            product.setUpdateTime(nowDate);
            product.setDelFlag("0");
        }
        return bsFinishedProductMapper.insertBsFinishedProductBatch(bsFinishedProductList);
    }

    /**
     * 修改产成品库
     *
     * @param bsFinishedProduct 产成品库
     * @return 结果
     */
    @Override
    public int updateBsFinishedProduct(BsFinishedProduct bsFinishedProduct) {
        // 检查编号是否已存在（排除自己）
        BsFinishedProduct existProduct = bsFinishedProductMapper.selectBsFinishedProductByCode(bsFinishedProduct.getCode());
        if (existProduct != null && !existProduct.getId().equals(bsFinishedProduct.getId())) {
            throw new RuntimeException("产成品编号已存在：" + bsFinishedProduct.getCode());
        }
        
        bsFinishedProduct.setUpdateTime(DateUtils.getNowDate());
        return bsFinishedProductMapper.updateBsFinishedProduct(bsFinishedProduct);
    }

    /**
     * 批量修改产成品库
     *
     * @param bsFinishedProductList 产成品库集合
     * @return 结果
     */
    @Override
    @Transactional
    public int updateBsFinishedProductBatch(List<BsFinishedProduct> bsFinishedProductList) {
        return StreamUtil.of(bsFinishedProductList)
                .mapToInt(this::updateBsFinishedProduct)
                .sum();
    }

    /**
     * 批量删除产成品库
     *
     * @param ids 需要删除的产成品库主键
     * @return 结果
     */
    @Override
    public int deleteBsFinishedProductByIds(Long[] ids) {
        return bsFinishedProductMapper.deleteBsFinishedProductByIds(ids);
    }

    /**
     * 删除产成品库信息
     *
     * @param id 产成品库主键
     * @return 结果
     */
    @Override
    public int deleteBsFinishedProductById(Long id) {
        return bsFinishedProductMapper.deleteBsFinishedProductById(id);
    }

    /**
     * 检查产成品编号是否存在
     *
     * @param code 产成品编号
     * @return 结果
     */
    @Override
    public boolean checkCodeExists(String code) {
        return bsFinishedProductMapper.checkCodeExists(code) > 0;
    }

    /**
     * 根据编号查询产成品
     *
     * @param code 产成品编号
     * @return 产成品库
     */
    @Override
    public BsFinishedProduct selectBsFinishedProductByCode(String code) {
        return bsFinishedProductMapper.selectBsFinishedProductByCode(code);
    }

    /**
     * 根据客户ID查询产成品列表
     *
     * @param customerId 客户ID
     * @return 产成品库集合
     */
    @Override
    public List<BsFinishedProduct> selectBsFinishedProductByCustomerId(Long customerId) {
        return bsFinishedProductMapper.selectBsFinishedProductByCustomerId(customerId);
    }

    /**
     * 根据代理商ID查询产成品列表
     *
     * @param agentId 代理商ID
     * @return 产成品库集合
     */
    @Override
    public List<BsFinishedProduct> selectBsFinishedProductByAgentId(Long agentId) {
        return bsFinishedProductMapper.selectBsFinishedProductByAgentId(agentId);
    }

    /**
     * 根据编码列表批量查询产成品
     *
     * @param codes 产成品编码列表
     * @return 产成品库集合
     */
    @Override
    public List<BsFinishedProduct> selectBsFinishedProductByCodes(List<String> codes) {
        if (codes == null || codes.isEmpty()) {
            return Collections.emptyList();
        }
        return bsFinishedProductMapper.selectBsFinishedProductByCodes(codes);
    }

    /**
     * 导入产成品数据
     *
     * @param finishedProductList 产成品数据列表
     * @param isUpdateSupport 是否更新支持，如果已存在，则进行更新数据
     * @param operName 操作用户
     * @return 结果
     */
    @Override
    @Transactional
    public String importFinishedProduct(List<BsFinishedProduct> finishedProductList, Boolean isUpdateSupport, String operName) {
        if (StringUtils.isNull(finishedProductList) || finishedProductList.size() == 0) {
            throw new RuntimeException("导入产成品数据不能为空！");
        }

        // 获取当前用户归属信息
        Belong belong = belongUtil.getBelong();

        int successNum = 0;
        int failureNum = 0;
        StringBuilder successMsg = new StringBuilder();
        StringBuilder failureMsg = new StringBuilder();

        for (BsFinishedProduct finishedProduct : finishedProductList) {
            try {
                // 验证必填字段
                if (StringUtils.isEmpty(finishedProduct.getCode())) {
                    failureNum++;
                    failureMsg.append("<br/>").append(failureNum).append("、产成品编号不能为空");
                    continue;
                }
                if (StringUtils.isEmpty(finishedProduct.getName())) {
                    failureNum++;
                    failureMsg.append("<br/>").append(failureNum).append("、产成品名称不能为空");
                    continue;
                }
                if (finishedProduct.getMarketPrice() == null) {
                    failureNum++;
                    failureMsg.append("<br/>").append(failureNum).append("、市场价不能为空");
                    continue;
                }

                // 自动设置归属信息（导入的数据都归属于当前用户）
                if (belong != null) {
                    BelongUtil.belongSet(finishedProduct, belong);
                }

                // 检查是否存在这个产成品（只在当前用户归属范围内检查）
                BsFinishedProduct queryProduct = new BsFinishedProduct();
                queryProduct.setCode(finishedProduct.getCode());
                if (belong != null) {
                    BelongUtil.belongSet(queryProduct, belong);
                }
                List<BsFinishedProduct> existProducts = selectBsFinishedProductList(queryProduct);
                BsFinishedProduct existProduct = existProducts.isEmpty() ? null : existProducts.get(0);

                if (StringUtils.isNull(existProduct)) {
                    // 新增
                    finishedProduct.setCreateBy(operName);
                    finishedProduct.setUpdateBy(operName);
                    this.insertBsFinishedProduct(finishedProduct);
                    successNum++;
                    successMsg.append("<br/>").append(successNum).append("、产成品 ").append(finishedProduct.getCode()).append(" 导入成功");
                } else if (isUpdateSupport) {
                    // 更新（只能更新属于当前用户的产成品）
                    finishedProduct.setId(existProduct.getId());
                    finishedProduct.setUpdateBy(operName);
                    // 保持原有的归属信息
                    finishedProduct.setCustomerId(existProduct.getCustomerId());
                    finishedProduct.setCustomerName(existProduct.getCustomerName());
                    finishedProduct.setAgentId(existProduct.getAgentId());
                    finishedProduct.setAgentName(existProduct.getAgentName());
                    this.updateBsFinishedProduct(finishedProduct);
                    successNum++;
                    successMsg.append("<br/>").append(successNum).append("、产成品 ").append(finishedProduct.getCode()).append(" 更新成功");
                } else {
                    failureNum++;
                    failureMsg.append("<br/>").append(failureNum).append("、产成品 ").append(finishedProduct.getCode()).append(" 已存在");
                }
            } catch (Exception e) {
                failureNum++;
                String msg = "<br/>" + failureNum + "、产成品 " + finishedProduct.getCode() + " 导入失败：";
                failureMsg.append(msg).append(e.getMessage());
            }
        }

        if (failureNum > 0) {
            failureMsg.insert(0, "很抱歉，导入失败！共 " + failureNum + " 条数据格式不正确，错误如下：");
            throw new RuntimeException(failureMsg.toString());
        } else {
            successMsg.insert(0, "恭喜您，数据已全部导入成功！共 " + successNum + " 条，数据如下：");
        }
        return successMsg.toString();
    }

    /**
     * 高效批量导入产成品数据（参考物料配置实现）
     *
     * @param finishedProductList 产成品数据列表
     * @param isUpdateSupport 是否更新已存在的产成品数据
     * @return 结果
     */
    @Override
    @Transactional
    public String importFinishedProductBatch(List<BsFinishedProduct> finishedProductList, Boolean isUpdateSupport) {
        if (finishedProductList == null || finishedProductList.isEmpty()) {
            throw new RuntimeException("导入产成品数据不能为空！");
        }

        long startTime = System.currentTimeMillis();

        // 1. 去重处理：对于编码重复的数据，只保留第一个
        List<BsFinishedProduct> deduplicatedList = deduplicateByCode(finishedProductList);
        int duplicateCount = finishedProductList.size() - deduplicatedList.size();

        // 2. 统一处理 belong 信息
        Belong belong = belongUtil.getBelong();
        Long customerId = null;
        Long agentId = null;
        String customerName = null;
        String agentName = null;

        if (BelongType.END_CUSTOMER.equals(belong.getBelongType())) {
            customerId = belong.getEndCustomer().getId();
            customerName = belong.getEndCustomer().getName();
        } else if (BelongType.AGENT.equals(belong.getBelongType())) {
            agentId = belong.getAgent().getId();
            agentName = belong.getAgent().getName();
        }

        // 3. 为每个产成品设置 belong 信息
        String operName = SecurityUtils.getUsername();
        Date currentTime = new Date();

        for (BsFinishedProduct product : deduplicatedList) {
            product.setCustomerId(customerId);
            product.setCustomerName(customerName);
            product.setAgentId(agentId);
            product.setAgentName(agentName);
            product.setCreateBy(operName);
            product.setUpdateBy(operName);
            product.setCreateTime(currentTime);
            product.setUpdateTime(currentTime);
            product.setDelFlag("0");
        }

        // 4. 处理与数据库中已有数据的关系（新增或更新）
        // 注意：空编码的数据不参与编码相关判断，直接进入新增列表
        ProcessResult processResult = processExistingData(deduplicatedList, isUpdateSupport);

        // 5. 数据验证
        List<BsFinishedProduct> validInsertList = new ArrayList<>();
        List<BsFinishedProduct> validUpdateList = new ArrayList<>();
        List<String> validationErrors = new ArrayList<>();

        // 验证新增数据
        for (int i = 0; i < processResult.insertList.size(); i++) {
            BsFinishedProduct product = processResult.insertList.get(i);
            List<String> errors = validateProduct(product, i + 1);
            if (errors.isEmpty()) {
                validInsertList.add(product);
            } else {
                validationErrors.addAll(errors);
            }
        }

        // 验证更新数据
        for (int i = 0; i < processResult.updateList.size(); i++) {
            BsFinishedProduct product = processResult.updateList.get(i);
            List<String> errors = validateProduct(product, i + 1);
            if (errors.isEmpty()) {
                validUpdateList.add(product);
            } else {
                validationErrors.addAll(errors);
            }
        }

        // 6. 分批处理，避免SQL过长，每批最多500条记录
        int totalInserted = 0;
        int totalUpdated = 0;
        if (!validInsertList.isEmpty()) {
            totalInserted = batchInsertProducts(validInsertList);
        }
        if (!validUpdateList.isEmpty()) {
            totalUpdated = batchUpdateProducts(validUpdateList);
        }

        // 7. 构建返回消息
        long endTime = System.currentTimeMillis();
        return buildResultMessage(finishedProductList.size(), duplicateCount, processResult.ignoredCount,
                                validationErrors.size(), totalInserted, totalUpdated, endTime - startTime, validationErrors);
    }

    /**
     * 对导入数据按编码去重，保留第一个
     *
     * @param finishedProductList 产成品列表
     * @return 去重后的列表
     */
    private List<BsFinishedProduct> deduplicateByCode(List<BsFinishedProduct> finishedProductList) {
        Set<String> seenCodes = new HashSet<>();
        List<BsFinishedProduct> deduplicatedList = new ArrayList<>();

        for (BsFinishedProduct product : finishedProductList) {
            String code = product.getCode();

            // 对于有编码的记录，检查是否重复
            if (StringUtils.isNotEmpty(code)) {
                if (seenCodes.add(code)) {
                    // 第一次出现，保留
                    deduplicatedList.add(product);
                }
                // 重复的直接忽略
            } else {
                // 没有编码的记录都保留（后续会自动生成唯一编码）
                deduplicatedList.add(product);
            }
        }

        return deduplicatedList;
    }

    /**
     * 过滤掉与数据库中已有数据重复编码的记录
     *
     * @param finishedProductList 产成品列表
     * @return 过滤后的列表
     */
    private List<BsFinishedProduct> filterExistingCodes(List<BsFinishedProduct> finishedProductList) {
        List<String> codes = new ArrayList<>();
        for (BsFinishedProduct product : finishedProductList) {
            if (StringUtils.isNotEmpty(product.getCode())) {
                codes.add(product.getCode());
            }
        }

        if (codes.isEmpty()) {
            return finishedProductList;
        }

        // 查询数据库中已存在的编码
        List<BsFinishedProduct> existingProducts = bsFinishedProductMapper.selectBsFinishedProductByCodes(codes);
        Set<String> existingCodes = new HashSet<>();
        for (BsFinishedProduct existing : existingProducts) {
            existingCodes.add(existing.getCode());
        }

        // 过滤掉重复的编码
        List<BsFinishedProduct> filteredList = new ArrayList<>();
        for (BsFinishedProduct product : finishedProductList) {
            if (StringUtils.isEmpty(product.getCode()) || !existingCodes.contains(product.getCode())) {
                filteredList.add(product);
            }
        }

        return filteredList;
    }

    /**
     * 验证产成品数据
     *
     * @param product 产成品
     * @param rowNum 行号
     * @return 错误信息列表
     */
    private List<String> validateProduct(BsFinishedProduct product, int rowNum) {
        List<String> errors = new ArrayList<>();

        if (StringUtils.isEmpty(product.getName())) {
            errors.add("第" + rowNum + "行：产成品名称不能为空");
        }

        if (product.getMarketPrice() == null) {
            errors.add("第" + rowNum + "行：市场价不能为空");
        } else if (product.getMarketPrice().compareTo(BigDecimal.ZERO) < 0) {
            errors.add("第" + rowNum + "行：市场价不能为负数");
        }

        return errors;
    }

    /**
     * 分批插入产成品数据
     *
     * @param productList 产成品列表
     * @return 插入成功的数量
     */
    private int batchInsertProducts(List<BsFinishedProduct> productList) {
        // 为空编码的数据生成编码
        for (BsFinishedProduct product : productList) {
            if (StringUtils.isEmpty(product.getCode())) {
                String timePrefix = DateUtils.dateTimeNow();
                String uuidSuffix = IdUtils.fastSimpleUUID().substring(0, 8).toUpperCase();
                product.setCode(timePrefix + uuidSuffix);
            }
        }

        int batchSize = 500;
        int totalInserted = 0;

        for (int i = 0; i < productList.size(); i += batchSize) {
            int endIndex = Math.min(i + batchSize, productList.size());
            List<BsFinishedProduct> batch = productList.subList(i, endIndex);
            totalInserted += bsFinishedProductMapper.insertBsFinishedProductBatch(batch);
        }

        return totalInserted;
    }

    /**
     * 构建结果消息
     */
    private String buildResultMessage(int totalCount, int duplicateCount, int ignoredCount,
                                    int validationErrorCount, int insertedCount, int updatedCount, long timeMs,
                                    List<String> validationErrors) {
        StringBuilder result = new StringBuilder();

        // 主要结果
        result.append("导入完成！总计处理 ").append(totalCount).append(" 条数据");

        if (insertedCount > 0) {
            result.append("，新增 ").append(insertedCount).append(" 条");
        }

        if (updatedCount > 0) {
            result.append("，更新 ").append(updatedCount).append(" 条");
        }

        if (duplicateCount > 0) {
            result.append("，跳过Excel内部重复 ").append(duplicateCount).append(" 条");
        }

        if (ignoredCount > 0) {
            result.append("，忽略已存在数据 ").append(ignoredCount).append(" 条");
        }

        if (validationErrorCount > 0) {
            result.append("，数据验证失败 ").append(validationErrorCount).append(" 条");
        }

        result.append("，耗时 ").append(timeMs).append(" 毫秒");

        // 详细错误信息
        if (!validationErrors.isEmpty()) {
            result.append("<br/><br/>数据验证错误详情：");
            for (String error : validationErrors) {
                result.append("<br/>").append(error);
            }
        }

        return result.toString();
    }

    /**
     * 处理结果内部类
     */
    private static class ProcessResult {
        List<BsFinishedProduct> insertList = new ArrayList<>();
        List<BsFinishedProduct> updateList = new ArrayList<>();
        int ignoredCount = 0;
    }

    /**
     * 处理与数据库中已有数据的关系
     *
     * @param finishedProductList 产成品列表
     * @param isUpdateSupport 是否支持更新
     * @return 处理结果
     */
    private ProcessResult processExistingData(List<BsFinishedProduct> finishedProductList, Boolean isUpdateSupport) {
        ProcessResult result = new ProcessResult();

        // 获取所有编码
        List<String> codes = new ArrayList<>();
        for (BsFinishedProduct product : finishedProductList) {
            if (StringUtils.isNotEmpty(product.getCode())) {
                codes.add(product.getCode());
            }
        }

        // 查询数据库中已存在的产成品
        Map<String, BsFinishedProduct> existingProductMap = new HashMap<>();
        if (!codes.isEmpty()) {
            List<BsFinishedProduct> existingProducts = bsFinishedProductMapper.selectBsFinishedProductByCodes(codes);
            for (BsFinishedProduct existing : existingProducts) {
                existingProductMap.put(existing.getCode(), existing);
            }
        }

        // 分类处理
        for (BsFinishedProduct product : finishedProductList) {
            String code = product.getCode();

            // 空编码的数据不参与编码相关判断，直接进入新增列表
            if (StringUtils.isEmpty(code)) {
                result.insertList.add(product);
                continue;
            }

            BsFinishedProduct existingProduct = existingProductMap.get(code);

            if (existingProduct == null) {
                // 不存在，新增
                result.insertList.add(product);
            } else if (Boolean.TRUE.equals(isUpdateSupport)) {
                // 存在且支持更新
                product.setId(existingProduct.getId());
                // 保持原有的归属信息
                product.setCustomerId(existingProduct.getCustomerId());
                product.setCustomerName(existingProduct.getCustomerName());
                product.setAgentId(existingProduct.getAgentId());
                product.setAgentName(existingProduct.getAgentName());
                result.updateList.add(product);
            } else {
                // 存在但不支持更新，忽略
                result.ignoredCount++;
            }
        }

        return result;
    }

    /**
     * 分批更新产成品数据 - 使用MyBatis BatchExecutor
     *
     * @param productList 产成品列表
     * @return 更新成功的数量
     */
    private int batchUpdateProducts(List<BsFinishedProduct> productList) {
        if (productList.isEmpty()) {
            return 0;
        }

        int totalUpdated = 0;
        SqlSession batchSqlSession = null;

        try {
            // 创建批量执行的SqlSession
            batchSqlSession = sqlSessionFactory.openSession(ExecutorType.BATCH, false);
            BsFinishedProductMapper batchMapper = batchSqlSession.getMapper(BsFinishedProductMapper.class);

            // 分批处理，每批500条
            int batchSize = 500;
            for (int i = 0; i < productList.size(); i += batchSize) {
                int endIndex = Math.min(i + batchSize, productList.size());
                List<BsFinishedProduct> batch = productList.subList(i, endIndex);

                // 批量执行更新
                for (BsFinishedProduct product : batch) {
                    batchMapper.updateBsFinishedProduct(product);
                }

                // 执行批量操作
                batchSqlSession.flushStatements();
                totalUpdated += batch.size();
            }

            // 提交事务
            batchSqlSession.commit();

        } catch (Exception e) {
//            logger.error("批量更新产成品失败: {}", e.getMessage(), e);
            if (batchSqlSession != null) {
                batchSqlSession.rollback();
            }
            throw new RuntimeException("批量更新失败: " + e.getMessage());
        } finally {
            if (batchSqlSession != null) {
                batchSqlSession.close();
            }
        }

        return totalUpdated;
    }

    /**
     * 使用CASE WHEN语法的批量更新（备选方案）
     *
     * @param productList 产成品列表
     * @return 更新成功的数量
     */
    private int batchUpdateProductsWithCaseWhen(List<BsFinishedProduct> productList) {
        if (productList.isEmpty()) {
            return 0;
        }

        int totalUpdated = 0;
        int batchSize = 100; // CASE WHEN方式建议较小的批次

        for (int i = 0; i < productList.size(); i += batchSize) {
            int endIndex = Math.min(i + batchSize, productList.size());
            List<BsFinishedProduct> batch = productList.subList(i, endIndex);

            try {
                int result = bsFinishedProductMapper.updateBsFinishedProductBatch(batch);
                totalUpdated += result;
            } catch (Exception e) {
//                logger.error("批量更新产成品失败，批次: {}-{}, 错误: {}", i, endIndex, e.getMessage());
                throw new RuntimeException("批量更新失败: " + e.getMessage());
            }
        }

        return totalUpdated;
    }
}
