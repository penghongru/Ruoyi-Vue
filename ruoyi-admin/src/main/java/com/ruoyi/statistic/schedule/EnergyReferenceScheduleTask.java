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
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.List;
import java.util.Optional;

/**
 * 能耗参考值定时计算任务
 * 每天凌晨1点执行，遍历所有客户计算参考值并缓存
 *
 * @author ruoyi
 */
@Component
public class EnergyReferenceScheduleTask {

    private static final Logger LOGGER = LoggerFactory.getLogger(EnergyReferenceScheduleTask.class);

    @Resource
    private IBsEndCustomerService endCustomerService;

    @Resource
    private IBsAgentService agentService;

    @Resource
    private IBsCarbonEmissionService carbonEmissionService;

    @Resource
    private EnergyReferenceCalculator referenceCalculator;

    /**
     * 每天凌晨1点执行参考值计算
     */
    @Scheduled(cron = "0 0 1 * * ?")
    public void calculateDailyReference() {
        LOGGER.info("[能耗参考值] 开始执行每日参考值计算任务");
        long startTime = System.currentTimeMillis();
        int successCount = 0;
        int failCount = 0;

        try {
            // 1. 遍历所有终端客户
            List<BsEndCustomer> customers = endCustomerService.selectBsEndCustomerList(new BsEndCustomer());
            LOGGER.info("[能耗参考值] 共有 {} 个终端客户需要计算", customers.size());

            for (BsEndCustomer customer : customers) {
                try {
                    calculateForCustomer(customer.getId(), customer.getAgentId());
                    successCount++;
                } catch (Exception e) {
                    failCount++;
                    LOGGER.error("[能耗参考值] 终端客户[{}]计算失败: {}", customer.getName(), e.getMessage());
                }
            }

            // 2. 遍历所有代理商（处理代理商直属设备的情况）
            List<BsAgent> agents = agentService.selectBsAgentList(new BsAgent());
            LOGGER.info("[能耗参考值] 共有 {} 个代理商需要计算", agents.size());

            for (BsAgent agent : agents) {
                try {
                    calculateForAgent(agent.getId());
                    successCount++;
                } catch (Exception e) {
                    failCount++;
                    LOGGER.error("[能耗参考值] 代理商[{}]计算失败: {}", agent.getName(), e.getMessage());
                }
            }

        } catch (Exception e) {
            LOGGER.error("[能耗参考值] 定时任务执行异常: {}", e.getMessage(), e);
        }

        long costTime = System.currentTimeMillis() - startTime;
        LOGGER.info("[能耗参考值] 每日参考值计算任务完成，成功: {}，失败: {}，耗时: {}ms",
                successCount, failCount, costTime);
    }

    /**
     * 为终端客户计算参考值
     */
    private void calculateForCustomer(Long customerId, Long agentId) {
        // 获取碳排放系数
        BsCarbonEmission carbonConfig = carbonEmissionService.getCurrentCarbonEmissionConfig(customerId, agentId);
        Double electricityCoe = Optional.ofNullable(carbonConfig)
                .map(BsCarbonEmission::getElectricityCoefficient)
                .orElse(0.0);
        Double waterCoe = Optional.ofNullable(carbonConfig)
                .map(BsCarbonEmission::getWaterCoefficient)
                .orElse(0.0);

        // 计算并缓存参考值
        referenceCalculator.calculateAndCacheReference(customerId, agentId, electricityCoe, waterCoe);
    }

    /**
     * 为代理商计算参考值（代理商直属设备）
     */
    private void calculateForAgent(Long agentId) {
        // 获取碳排放系数
        BsCarbonEmission carbonConfig = carbonEmissionService.getCurrentCarbonEmissionConfig(null, agentId);
        Double electricityCoe = Optional.ofNullable(carbonConfig)
                .map(BsCarbonEmission::getElectricityCoefficient)
                .orElse(0.0);
        Double waterCoe = Optional.ofNullable(carbonConfig)
                .map(BsCarbonEmission::getWaterCoefficient)
                .orElse(0.0);

        // 计算并缓存参考值（customerId为null表示代理商直属）
        referenceCalculator.calculateAndCacheReference(null, agentId, electricityCoe, waterCoe);
    }

    /**
     * 手动触发计算（供外部调用）
     */
    public void triggerCalculation() {
        LOGGER.info("[能耗参考值] 手动触发参考值计算");
        calculateDailyReference();
    }
}

