package com.ruoyi.statistic.schedule;

import com.ruoyi.business.basic.domain.BsAgent;
import com.ruoyi.business.basic.domain.BsCarbonEmission;
import com.ruoyi.business.basic.domain.BsEndCustomer;
import com.ruoyi.business.basic.service.IBsAgentService;
import com.ruoyi.business.basic.service.IBsCarbonEmissionService;
import com.ruoyi.business.basic.service.IBsEndCustomerService;
import com.ruoyi.statistic.service.impl.EnergyReferenceCalculator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;

/**
 * 能耗参考值启动初始化器
 * 项目启动时检查缓存，如果没有则执行一次计算
 *
 * @author ruoyi
 */
@Component
@Order(100) // 确保在其他初始化之后执行
public class EnergyReferenceInitializer implements CommandLineRunner {

    private static final Logger LOGGER = LoggerFactory.getLogger(EnergyReferenceInitializer.class);

    @Resource
    private IBsEndCustomerService endCustomerService;

    @Resource
    private IBsAgentService agentService;

    @Resource
    private IBsCarbonEmissionService carbonEmissionService;

    @Resource
    private EnergyReferenceCalculator referenceCalculator;

    @Override
    public void run(String... args) {
        // 异步执行，不阻塞主启动流程
        CompletableFuture.runAsync(this::initializeReferenceCache);
    }

    /**
     * 初始化参考值缓存
     */
    private void initializeReferenceCache() {
        LOGGER.info("[能耗参考值] 开始检查参考值缓存...");
        long startTime = System.currentTimeMillis();
        int calculatedCount = 0;
        int skippedCount = 0;

        try {
            // 1. 检查并初始化终端客户的缓存
            List<BsEndCustomer> customers = endCustomerService.selectBsEndCustomerList(new BsEndCustomer());
            LOGGER.info("[能耗参考值] 共有 {} 个终端客户需要检查", customers.size());

            for (BsEndCustomer customer : customers) {
                try {
                    if (!referenceCalculator.hasCache(customer.getId(), customer.getAgentId())) {
                        calculateForCustomer(customer.getId(), customer.getAgentId());
                        calculatedCount++;
                    } else {
                        skippedCount++;
                    }
                } catch (Exception e) {
                    LOGGER.error("[能耗参考值] 终端客户[{}]初始化失败: {}", customer.getName(), e.getMessage());
                }
            }

            // 2. 检查并初始化代理商的缓存
            List<BsAgent> agents = agentService.selectBsAgentList(new BsAgent());
            LOGGER.info("[能耗参考值] 共有 {} 个代理商需要检查", agents.size());

            for (BsAgent agent : agents) {
                try {
                    if (!referenceCalculator.hasCache(null, agent.getId())) {
                        calculateForAgent(agent.getId());
                        calculatedCount++;
                    } else {
                        skippedCount++;
                    }
                } catch (Exception e) {
                    LOGGER.error("[能耗参考值] 代理商[{}]初始化失败: {}", agent.getName(), e.getMessage());
                }
            }

        } catch (Exception e) {
            LOGGER.error("[能耗参考值] 初始化异常: {}", e.getMessage(), e);
        }

        long costTime = System.currentTimeMillis() - startTime;
        LOGGER.info("[能耗参考值] 缓存检查完成，新计算: {}，已存在跳过: {}，耗时: {}ms",
                calculatedCount, skippedCount, costTime);
    }

    /**
     * 为终端客户计算参考值
     */
    private void calculateForCustomer(Long customerId, Long agentId) {
        BsCarbonEmission carbonConfig = carbonEmissionService.getCurrentCarbonEmissionConfig(customerId, agentId);
        Double electricityCoe = Optional.ofNullable(carbonConfig)
                .map(BsCarbonEmission::getElectricityCoefficient)
                .orElse(0.0);
        Double waterCoe = Optional.ofNullable(carbonConfig)
                .map(BsCarbonEmission::getWaterCoefficient)
                .orElse(0.0);

        referenceCalculator.calculateAndCacheReference(customerId, agentId, electricityCoe, waterCoe);
    }

    /**
     * 为代理商计算参考值
     */
    private void calculateForAgent(Long agentId) {
        BsCarbonEmission carbonConfig = carbonEmissionService.getCurrentCarbonEmissionConfig(null, agentId);
        Double electricityCoe = Optional.ofNullable(carbonConfig)
                .map(BsCarbonEmission::getElectricityCoefficient)
                .orElse(0.0);
        Double waterCoe = Optional.ofNullable(carbonConfig)
                .map(BsCarbonEmission::getWaterCoefficient)
                .orElse(0.0);

        referenceCalculator.calculateAndCacheReference(null, agentId, electricityCoe, waterCoe);
    }
}

