package com.ruoyi.business.basic.service.impl;

import java.util.*;
import java.util.stream.Collectors;
import com.ruoyi.common.utils.uuid.IdUtils;
import javax.annotation.Resource;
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
     * 批量导入产成品数据（优化版，处理编码重复）
     *
     * @param finishedProductList 产成品数据列表
     * @return 结果
     */
    @Override
    @Transactional
    public String importFinishedProductBatch(List<BsFinishedProduct> finishedProductList) {
        if (finishedProductList == null || finishedProductList.isEmpty()) {
            throw new RuntimeException("导入产成品数据不能为空！");
        }

        // 获取当前用户归属信息
        Belong belong = belongUtil.getBelong();
        String operName = "system"; // 可以从SecurityUtils获取当前用户

        // 1. Excel文件内部编码重复检测和处理
        Map<String, List<BsFinishedProduct>> duplicateMap = new HashMap<>();
        List<BsFinishedProduct> processedList = new ArrayList<>();
        Set<String> seenCodes = new HashSet<>();

        for (int i = 0; i < finishedProductList.size(); i++) {
            BsFinishedProduct product = finishedProductList.get(i);
            String code = product.getCode();

            if (StringUtils.isNotEmpty(code)) {
                if (seenCodes.contains(code)) {
                    // Excel内部重复编码
                    duplicateMap.computeIfAbsent(code, k -> new ArrayList<>()).add(product);
                } else {
                    seenCodes.add(code);
                    processedList.add(product);
                }
            } else {
                // 没有编码的记录，自动生成唯一编码
                String timePrefix = DateUtils.dateTimeNow();
                String uuidSuffix = IdUtils.fastSimpleUUID().substring(0, 8).toUpperCase();
                product.setCode(timePrefix + uuidSuffix);
                processedList.add(product);
            }
        }

        // 2. 与数据库现有数据编码重复检测
        List<String> codes = processedList.stream()
                .map(BsFinishedProduct::getCode)
                .filter(StringUtils::isNotEmpty)
                .collect(Collectors.toList());

        Map<String, BsFinishedProduct> existingProductMap = new HashMap<>();
        if (!codes.isEmpty()) {
            List<BsFinishedProduct> existingProducts = bsFinishedProductMapper.selectBsFinishedProductByCodes(codes);
            existingProductMap = existingProducts.stream()
                    .collect(Collectors.toMap(BsFinishedProduct::getCode, p -> p));
        }

        // 3. 处理导入结果
        int successNum = 0;
        int failureNum = 0;
        int duplicateNum = duplicateMap.values().stream().mapToInt(List::size).sum();
        StringBuilder successMsg = new StringBuilder();
        StringBuilder failureMsg = new StringBuilder();
        StringBuilder duplicateMsg = new StringBuilder();

        // 处理Excel内部重复的记录
        if (!duplicateMap.isEmpty()) {
            duplicateMsg.append("Excel文件内部编码重复，已跳过：");
            for (Map.Entry<String, List<BsFinishedProduct>> entry : duplicateMap.entrySet()) {
                String code = entry.getKey();
                List<BsFinishedProduct> duplicates = entry.getValue();
                duplicateMsg.append("<br/>编码 ").append(code).append(" 重复 ").append(duplicates.size()).append(" 次");
            }
        }

        // 处理有效的记录
        for (BsFinishedProduct product : processedList) {
            try {
                // 验证必填字段
                if (StringUtils.isEmpty(product.getName())) {
                    failureNum++;
                    failureMsg.append("<br/>").append(failureNum).append("、产成品编号 ").append(product.getCode()).append(" 名称不能为空");
                    continue;
                }
                if (product.getMarketPrice() == null) {
                    failureNum++;
                    failureMsg.append("<br/>").append(failureNum).append("、产成品编号 ").append(product.getCode()).append(" 市场价不能为空");
                    continue;
                }

                // 设置归属信息
                if (belong != null) {
                    BelongUtil.belongSet(product, belong);
                }
                product.setCreateBy(operName);
                product.setUpdateBy(operName);
                product.setCreateTime(new Date());
                product.setUpdateTime(new Date());

                // 检查是否与数据库现有数据重复
                if (existingProductMap.containsKey(product.getCode())) {
                    failureNum++;
                    failureMsg.append("<br/>").append(failureNum).append("、产成品编号 ").append(product.getCode()).append(" 已存在于数据库中");
                } else {
                    // 新增
                    this.insertBsFinishedProduct(product);
                    successNum++;
                    successMsg.append("<br/>").append(successNum).append("、产成品 ").append(product.getCode()).append(" 导入成功");
                }
            } catch (Exception e) {
                failureNum++;
                String msg = "<br/>" + failureNum + "、产成品 " + product.getCode() + " 导入失败：";
                failureMsg.append(msg).append(e.getMessage());
            }
        }

        // 4. 构建返回消息
        StringBuilder resultMsg = new StringBuilder();

        if (successNum > 0) {
            resultMsg.append("成功导入 ").append(successNum).append(" 条产成品数据");
        }

        if (duplicateNum > 0) {
            if (resultMsg.length() > 0) resultMsg.append("；");
            resultMsg.append("跳过Excel内部重复编码 ").append(duplicateNum).append(" 条");
        }

        if (failureNum > 0) {
            if (resultMsg.length() > 0) resultMsg.append("；");
            resultMsg.append("导入失败 ").append(failureNum).append(" 条");
        }

        // 详细信息
        StringBuilder detailMsg = new StringBuilder();
        if (successNum > 0) {
            detailMsg.append("<br/><br/>成功导入的数据：").append(successMsg);
        }
        if (duplicateNum > 0) {
            detailMsg.append("<br/><br/>").append(duplicateMsg);
        }
        if (failureNum > 0) {
            detailMsg.append("<br/><br/>导入失败的数据：").append(failureMsg);
        }

        return resultMsg.toString() + detailMsg.toString();
    }
}
