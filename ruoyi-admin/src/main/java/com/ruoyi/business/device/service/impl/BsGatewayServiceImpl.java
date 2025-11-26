package com.ruoyi.business.device.service.impl;

import com.ruoyi.business.basic.domain.BsAgent;
import com.ruoyi.business.basic.domain.BsEndCustomer;
import com.ruoyi.business.basic.service.IBsAgentService;
import com.ruoyi.business.basic.service.IBsEndCustomerService;
import com.ruoyi.business.device.domain.BsDevice;
import com.ruoyi.business.device.domain.BsGateway;
import com.ruoyi.business.device.domain.BsHardware;
import com.ruoyi.business.device.mapper.BsGatewayMapper;
import com.ruoyi.business.device.service.IBsDeviceService;
import com.ruoyi.business.device.service.IBsGatewayService;
import com.ruoyi.business.device.service.IBsHardwareService;
import com.ruoyi.business.iot.service.RealTimeDataCacheService;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.StreamUtil;
import com.ruoyi.constants.BelongType;
import com.ruoyi.iot.gateway.GatewayCacheManager;
import com.ruoyi.iot.handler.BaseHandler;
import com.ruoyi.iot.service.GatewayCommandService;
import com.ruoyi.iot.util.GatewayStatus;
import com.ruoyi.utils.Belong;
import com.ruoyi.utils.BelongUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * 网关管理Service业务层处理
 *
 * @author hongru
 * @date 2025-04-04
 */
@Service
public class BsGatewayServiceImpl implements IBsGatewayService {
    private static final Logger log = LoggerFactory.getLogger(BsGatewayServiceImpl.class);
    @Resource
    private BsGatewayMapper bsGatewayMapper;
    @Resource
    private IBsDeviceService deviceService;
    @Resource
    private GatewayCacheManager gatewayCacheManager;
    @Resource
    private IBsHardwareService hardwareService;
    @Resource
    private BelongUtil belongUtil;
    @Resource
    private IBsAgentService agentService;
    @Resource
    private IBsEndCustomerService endCustomerService;
    @Resource
    private RealTimeDataCacheService realTimeDataCacheService;
    @Resource
    private GatewayCommandService gatewayCommandService;

    @Override
    public boolean checkCodeExist(String code) {
        return bsGatewayMapper.selectBsGatewayByCode(code) != null;
    }

    @Override
    public BsGateway selectBsGatewayById(String id) {
        return selectBsGatewayById(Long.parseLong(id));
    }

    /**
     * 查询网关管理
     *
     * @param id 网关管理主键
     * @return 网关管理
     */
    @Override
    public BsGateway selectBsGatewayById(Long id) {
        return Optional.ofNullable(bsGatewayMapper.selectBsGatewayById(id))
                .map(gateway -> {
                    BsDevice query = new BsDevice();
                    query.setGatewayId(String.valueOf(id));
                    gateway.setDeviceList(deviceService.selectBsDeviceList(query));
                    return gateway;
                })
                .orElse(null);
    }

    /**
     * 查询网关管理列表
     *
     * @param bsGateway 网关管理
     * @return 网关管理
     */
    @Override
    public List<BsGateway> selectBsGatewayList(BsGateway bsGateway) {
        return bsGatewayMapper.selectBsGatewayList(bsGateway);
    }

    /**
     * 新增网关管理
     *
     * @param bsGateway 网关管理
     * @return 结果
     */
    @Transactional
    @Override
    public int insertBsGateway(BsGateway bsGateway) {
        if (checkCodeExist(bsGateway.getCode())) {
            throw new ServiceException("网关编码已存在");
        }

        // 根据客户ID和代理商ID同步更新对应的名称
        syncCustomerAndAgentNames(bsGateway);

        int affect = bsGatewayMapper.insertBsGateway(bsGateway);
        Belong belong = belongUtil.getBelong();
        Optional.of(bsGateway)
                .map(BsGateway::getDeviceList)
                .orElse(Collections.emptyList())
                .stream()
                .peek(device -> fillNewDeviceData(device, bsGateway, belong))
                .forEach(deviceService::insertBsDevice);
        gatewayCacheManager.getGatewayCache().put(bsGateway.getCode(), bsGateway);
        return affect;
    }

    @Transactional
    @Override
    public int insertBsGatewayBatch(List<BsGateway> bsGatewayList) {
        return StreamUtil.of(bsGatewayList)
                .mapToInt(this::insertBsGateway)
                .sum();
    }

    /**
     * 修改网关管理
     *
     * @param bsGateway 网关管理
     * @return 结果
     */
    @Override
    public int updateBsGateway(BsGateway bsGateway) {
        // 根据客户ID和代理商ID同步更新对应的名称
        syncCustomerAndAgentNames(bsGateway);

        Belong belong = belongUtil.getBelong();
        int affect = bsGatewayMapper.updateBsGateway(bsGateway);

        // 修改成功后更新缓存
        if (affect > 0) {
            gatewayCacheManager.getGatewayCache().put(bsGateway.getCode(), bsGateway);
            // 清除实时数据缓存中的网关缓存
            realTimeDataCacheService.evictGateway(bsGateway.getId());
        }

        Map<Long, BsDevice> oldDeviceMap = Optional.ofNullable(bsGateway)
                .map(BsGateway::getId)
                .map(this::selectBsGatewayById)
                .map(BsGateway::getDeviceList)
                .orElse(Collections.emptyList())
                .stream()
                .collect(Collectors.toMap(BsDevice::getId, v -> v));
        Optional.ofNullable(bsGateway)
                .map(BsGateway::getDeviceList)
                .orElse(Collections.emptyList())
                .stream()
                .filter(device -> Objects.isNull(device.getId()))
                .peek(device -> fillNewDeviceData(device, bsGateway, belong))
                .forEach(deviceService::insertBsDevice);
        Optional.ofNullable(bsGateway)
                .map(BsGateway::getDeviceList)
                .orElse(Collections.emptyList())
                .stream()
                .filter(device -> Objects.nonNull(device.getId()))
                .peek(device -> {
                    Optional.ofNullable(bsGateway.getId())
                            .ifPresent(gatewayId -> {
                                device.setGatewayId(gatewayId);
                                device.setGatewayName(bsGateway.getName());
                            });
                })
                .forEach(deviceService::updateBsDevice);
        Optional.ofNullable(bsGateway)
                .map(BsGateway::getDeviceList)
                .orElse(Collections.emptyList())
                .forEach(device -> {
                    oldDeviceMap.remove(device.getId());
                });
        Optional.of(oldDeviceMap)
                .map(Map::values)
                .orElse(Collections.emptyList())
                .stream()
                .peek(device -> {
                    device.setGatewayId(null);
                    device.setGatewayName(null);
                })
                .forEach(deviceService::releaseGateway);

        // 强制同步网关下所有设备的归属信息（移到最后执行，避免被其他设备更新操作覆盖）
        syncDeviceBelongWithGateway(bsGateway);

        Optional.ofNullable(bsGateway)
                .map(BsGateway::getCode)
                .ifPresent(code -> gatewayCacheManager.getGatewayCache().put(code, bsGateway));
        return affect;
    }

    public void fillNewDeviceData(BsDevice device, BsGateway gateway, Belong belong) {
        Optional.ofNullable(gateway.getId())
                .ifPresent(gatewayId -> {
                    device.setGatewayId(gatewayId);
                    device.setGatewayName(gateway.getName());
                });

        // 直接使用网关的归属信息，确保设备与网关归属一致
        device.setCustomerId(gateway.getCustomerId());
        device.setCustomerName(gateway.getCustomerName());
        device.setAgentId(gateway.getAgentId());
        device.setAgentName(gateway.getAgentName());
        device.setProjectId(gateway.getProjectId());
        device.setProjectName(gateway.getProjectName());

        Optional.of(device)
                .map(BsDevice::getHardwareId)
                .map(hardwareService::selectBsHardwareById)
                .map(BsHardware::getName)
                .ifPresent(device::setHardwareName);
    }

    @Transactional
    @Override
    public int updateBsGatewayBatch(List<BsGateway> bsGatewayList) {
        return StreamUtil.of(bsGatewayList)
                .mapToInt(this::updateBsGateway)
                .sum();
    }

    /**
     * 批量删除网关管理
     *
     * @param ids 需要删除的网关管理主键
     * @return 结果
     */
    @Override
    public int deleteBsGatewayByIds(Long[] ids) {
        deleteDevice(ids);
        int affect = bsGatewayMapper.deleteBsGatewayByIds(ids);
        for (Long id : ids) {
            Optional.ofNullable(selectBsGatewayById(id))
                    .map(BsGateway::getCode)
                    .ifPresent(code -> gatewayCacheManager.getGatewayCache().remove(code));
        }
        return affect;
    }

    /**
     * 删除网关管理信息
     *
     * @param id 网关管理主键
     * @return 结果
     */
    @Override
    public int deleteBsGatewayById(Long id) {
        deleteDevice(id);
        int affect = bsGatewayMapper.deleteBsGatewayById(id);
        Optional.ofNullable(selectBsGatewayById(id))
                .map(BsGateway::getCode)
                .ifPresent(code -> gatewayCacheManager.getGatewayCache().remove(code));
        return affect;
    }

    public void deleteDevice(Long... ids) {
        Stream.of(ids)
                .flatMap(gatewayId -> {
                    BsDevice query = new BsDevice();
                    query.setGatewayId(String.valueOf(gatewayId));
                    return Optional.of(query)
                            .map(deviceService::selectBsDeviceList)
                            .map(Collection::stream)
                            .orElse(Stream.empty());
                })
                .peek(device -> {
                    device.setGatewayId(null);
                    device.setGatewayName(null);
                })
                .forEach(deviceService::releaseGateway);
    }

    @Override
    public String sendCommand(String id, String command) {
        long gatewayId = Long.parseLong(id);
        BsGateway gateway = selectBsGatewayById(gatewayId);
        if (gateway == null) {
            return "";
        }
        return gatewayCommandService.sendCommand(gateway, command);
    }

    @Override
    public BsGateway selectBsGatewayByCode(String gatewayCode) {
        return bsGatewayMapper.selectBsGatewayByCode(gatewayCode);
    }

    @Override
    public BsGateway selectBsGatewayByDeviceId(Long deviceId) {
        return bsGatewayMapper.selectBsGatewayByDeviceId(deviceId);
    }

    @Override
    public int updateBsGatewayOrigin(BsGateway gateway) {
        // 根据客户ID和代理商ID同步更新对应的名称
        syncCustomerAndAgentNames(gateway);

        int affect = bsGatewayMapper.updateBsGateway(gateway);

        // 强制同步网关下所有设备的归属信息
        syncDeviceBelongWithGateway(gateway);

        gatewayCacheManager.getGatewayCache().put(gateway.getCode(), gateway);
        // 清除实时数据缓存中的网关缓存
        realTimeDataCacheService.evictGateway(gateway.getId());
        return affect;
    }

    @Override
    public BsGateway fillListData(BsGateway bsGateway) {
        bsGateway.setSignStrength(Optional.ofNullable(bsGateway.getSignStrength())
                .map(Double::valueOf)
                .map(String::valueOf)
                .orElse("0"));

        Optional.ofNullable(bsGateway.getId())
                .map(deviceService::countGateWayDevice)
                .ifPresent(bsGateway::setDeviceCount);

        // 使用数据库中的网关状态，不再根据TCP连接状态动态判断
        // 网关状态由心跳包检测定时任务维护
        // bsGateway.setGatewayStatus(BaseHandler.isGatewayOnline(bsGateway.getId()) ? GatewayStatus.RUNNING : GatewayStatus.OFFLINE);

        // 签到时间、心跳时间、读取时间已从数据库查询中获取,无需从缓存读取

        return bsGateway;
    }

    @Override
    public void refreshGatewayStatus(String gatewayCode) {
        Optional.ofNullable(gatewayCacheManager.getGatewayByCode(gatewayCode))
                .filter(gateway -> !GatewayStatus.RUNNING.equals(gateway.getGatewayStatus()))
                .ifPresent(gateway -> {
                    // 性能优化：只更新gateway_status字段
                    updateGatewayStatusOnly(gatewayCode, GatewayStatus.RUNNING);
                });
    }

    @Override
    public int insertBsGatewayOrigin(BsGateway gateway) {
        // 根据客户ID和代理商ID同步更新对应的名称
        syncCustomerAndAgentNames(gateway);

        return bsGatewayMapper.insertBsGateway(gateway);
    }

    /**
     * 根据客户ID和代理商ID同步更新对应的名称
     *
     * @param bsGateway 网关对象
     */
    private void syncCustomerAndAgentNames(BsGateway bsGateway) {
        // 同步客户名称
        if (bsGateway.getCustomerId() != null) {
            try {
                BsEndCustomer customer = endCustomerService.selectBsEndCustomerById(bsGateway.getCustomerId());
                if (customer != null) {
                    bsGateway.setCustomerName(customer.getName());
                }
            } catch (Exception e) {
                // 如果查询客户失败，记录日志但不影响主流程
                log.warn("查询客户信息失败，客户ID: {}, 错误: {}", bsGateway.getCustomerId(), e.getMessage());
            }
        }

        // 同步代理商名称
        if (bsGateway.getAgentId() != null) {
            try {
                BsAgent agent = agentService.selectBsAgentById(bsGateway.getAgentId());
                if (agent != null) {
                    bsGateway.setAgentName(agent.getName());
                }
            } catch (Exception e) {
                // 如果查询代理商失败，记录日志但不影响主流程
                log.warn("查询代理商信息失败，代理商ID: {}, 错误: {}", bsGateway.getAgentId(), e.getMessage());
            }
        }
    }



    /**
     * 同步网关下设备的归属信息
     * 优化：在更新设备归属之前先判断网关的归属信息是否发生了变更，避免无意义的更新操作
     *
     * @param gateway 网关信息
     */
    private void syncDeviceBelongWithGateway(BsGateway gateway) {
        long startTime = System.currentTimeMillis();

        try {
            // 获取数据库中的原始网关信息
            BsGateway originalGateway = selectBsGatewayById(Long.valueOf(gateway.getId()));
            if (originalGateway == null) {
                log.warn("网关[{}]不存在，跳过设备归属同步", gateway.getCode());
                return;
            }

            // 判断归属信息是否发生变更
            boolean belongChanged = isBelongChanged(originalGateway, gateway);
            if (!belongChanged) {
                return;
            }
            // 获取当前用户和时间
            String updateBy = SecurityUtils.getUsername();
            Date updateTime = DateUtils.getNowDate();

            // 批量更新该网关下所有设备的归属信息
            int updatedCount = deviceService.updateDeviceBelongByGatewayId(
                String.valueOf(gateway.getId()),
                gateway.getCustomerId(),
                gateway.getCustomerName(),
                gateway.getAgentId(),
                gateway.getAgentName(),
                gateway.getProjectId(),
                gateway.getProjectName(),
                updateBy,
                updateTime
            );

            long endTime = System.currentTimeMillis();
            log.info("网关[{}]设备归属同步完成，共更新{}个关联设备，耗时{}ms",
                    gateway.getCode(), updatedCount, (endTime - startTime));

        } catch (Exception e) {
            long endTime = System.currentTimeMillis();
            log.error("同步网关[{}]下设备归属信息失败，耗时{}ms，错误信息: {}",
                    gateway.getCode(), (endTime - startTime), e.getMessage(), e);
            // 抛出异常以确保事务回滚
            throw new ServiceException("同步设备归属信息失败: " + e.getMessage());
        }
    }

    /**
     * 判断网关归属信息是否发生变更
     *
     * @param originalGateway 原始网关信息
     * @param newGateway 新的网关信息
     * @return true-归属信息发生变更，false-归属信息未变更
     */
    private boolean isBelongChanged(BsGateway originalGateway, BsGateway newGateway) {
        // 比较客户ID
        if (!Objects.equals(originalGateway.getCustomerId(), newGateway.getCustomerId())) {
            return true;
        }

        // 比较客户名称
        if (!Objects.equals(originalGateway.getCustomerName(), newGateway.getCustomerName())) {
            return true;
        }

        // 比较代理商ID
        if (!Objects.equals(originalGateway.getAgentId(), newGateway.getAgentId())) {
            return true;
        }

        // 比较代理商名称
        if (!Objects.equals(originalGateway.getAgentName(), newGateway.getAgentName())) {
            return true;
        }

        // 比较项目ID
        if (!Objects.equals(originalGateway.getProjectId(), newGateway.getProjectId())) {
            return true;
        }

        // 比较项目名称
        if (!Objects.equals(originalGateway.getProjectName(), newGateway.getProjectName())) {
            return true;
        }

        return false;
    }

    // ==================== 性能优化：专用字段更新方法 ====================

    /**
     * 更新网关读取时间（性能优化方法）
     * 只更新read_date字段，避免全表更新和不必要的业务逻辑
     * 统一处理缓存更新，确保数据一致性
     *
     * @param gatewayCode 网关编码
     * @param readDate 读取时间
     * @return 结果
     */
    @Override
    public int updateGatewayReadDateOnly(String gatewayCode, Date readDate) {
        int result = bsGatewayMapper.updateGatewayReadDate(gatewayCode, readDate);

        if (result > 0) {
            // 更新缓存中的读取时间
            updateGatewayCacheField(gatewayCode, gateway -> gateway.setReadDate(readDate));
        }

        return result;
    }

    /**
     * 更新网关心跳时间（性能优化方法）
     * 只更新heartbeat_date字段，避免全表更新和不必要的业务逻辑
     * 统一处理缓存更新，确保数据一致性
     *
     * @param gatewayCode 网关编码
     * @param heartbeatDate 心跳时间
     * @return 结果
     */
    @Override
    public int updateGatewayHeartbeatOnly(String gatewayCode, Date heartbeatDate) {
        int result = bsGatewayMapper.updateGatewayHeartbeat(gatewayCode, heartbeatDate);

        if (result > 0) {
            // 更新缓存中的心跳时间
            updateGatewayCacheField(gatewayCode, gateway -> gateway.setHeartbeatDate(heartbeatDate));
        }

        return result;
    }

    /**
     * 更新网关状态（性能优化方法）
     * 只更新gateway_status字段，避免全表更新和不必要的业务逻辑
     * 统一处理缓存更新，确保数据一致性
     *
     * @param gatewayCode 网关编码
     * @param status 网关状态
     * @return 结果
     */
    @Override
    public int updateGatewayStatusOnly(String gatewayCode, String status) {
        int result = bsGatewayMapper.updateGatewayStatus(gatewayCode, status);

        if (result > 0) {
            // 更新缓存中的网关状态
            updateGatewayCacheField(gatewayCode, gateway -> gateway.setGatewayStatus(status));
        }

        return result;
    }

    /**
     * 更新网关心跳时间和状态（性能优化方法）
     * 只更新heartbeat_date和gateway_status字段，避免全表更新和不必要的业务逻辑
     * 统一处理缓存更新，确保数据一致性
     *
     * @param gatewayCode 网关编码
     * @param heartbeatDate 心跳时间
     * @param status 网关状态
     * @return 结果
     */
    @Override
    public int updateGatewayHeartbeatAndStatusOnly(String gatewayCode, Date heartbeatDate, String status) {
        int result = bsGatewayMapper.updateGatewayHeartbeatAndStatus(gatewayCode, heartbeatDate, status);

        if (result > 0) {
            // 更新缓存中的心跳时间和状态
            updateGatewayCacheField(gatewayCode, gateway -> {
                gateway.setHeartbeatDate(heartbeatDate);
                gateway.setGatewayStatus(status);
            });
        }

        return result;
    }

    /**
     * 更新网关读取时间和状态（性能优化方法）
     * 只更新read_date和gateway_status字段，避免全表更新和不必要的业务逻辑
     * 适用场景：数据采集成功、实时数据获取成功、App上报数据时更新
     *
     * @param gatewayCode 网关编码
     * @param readDate 读取时间
     * @param status 网关状态
     * @return 结果
     */
    @Override
    public int updateGatewayReadDateAndStatusOnly(String gatewayCode, Date readDate, String status) {
        int result = bsGatewayMapper.updateGatewayReadDateAndStatus(gatewayCode, readDate, status);

        if (result > 0) {
            // 更新缓存中的读取时间和状态
            updateGatewayCacheField(gatewayCode, gateway -> {
                gateway.setReadDate(readDate);
                gateway.setGatewayStatus(status);
            });
        }

        return result;
    }

    /**
     * 统一的缓存字段更新方法（避免代码重复）
     *
     * @param gatewayCode 网关编码
     * @param updater 字段更新函数
     */
    private void updateGatewayCacheField(String gatewayCode, java.util.function.Consumer<BsGateway> updater) {
        try {
            BsGateway cachedGateway = gatewayCacheManager.getGatewayCache().get(gatewayCode);

            if (cachedGateway != null) {
                // 执行字段更新
                updater.accept(cachedGateway);

                log.debug("[网关缓存更新] 网关[{}]缓存已更新", gatewayCode);
            } else {
                log.warn("[网关缓存更新] 缓存中未找到网关[{}]，无法更新缓存", gatewayCode);
            }
        } catch (Exception e) {
            log.error("[网关缓存更新] 更新缓存中的网关[{}]时发生异常: {}", gatewayCode, e.getMessage(), e);
        }
    }
}
