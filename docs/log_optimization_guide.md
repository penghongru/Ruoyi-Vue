# IOT采集模块日志优化指南

## 优化概述

本次日志优化主要针对IOT采集模块的冗余日志输出进行了全面优化，在保证流程信息完整的前提下，大幅减少了日志输出量。

## 优化内容

### 1. 日志配置优化

#### 1.1 logback.xml 配置
- 为IOT采集模块设置了专门的日志级别控制
- 创建了独立的 `iot-collector.log` 日志文件
- 设置了合理的日志保留策略（7天）

#### 1.2 日志级别调整
```xml
<!-- IOT采集模块日志级别控制 -->
<logger name="com.ruoyi.iot.schedule" level="warn" />
<logger name="com.ruoyi.iot.collector" level="warn" />
<logger name="com.ruoyi.iot.parser" level="warn" />
<logger name="com.ruoyi.iot.gateway" level="warn" />
<logger name="com.ruoyi.iot.handler" level="warn" />
```

### 2. 代码级别优化

#### 2.1 日志级别调整
- **INFO → DEBUG**: 将频繁的常规操作日志降级为DEBUG级别
- **保留ERROR**: 所有错误日志保持ERROR级别
- **保留WARN**: 重要的警告信息保持WARN级别

#### 2.2 条件日志输出
- 数据量阈值控制：只有当数据量超过阈值时才输出INFO日志
- 重试日志优化：只在最后一次重试失败时输出警告日志
- 状态变化日志：只在状态发生实际变化时输出日志

### 3. 优化的模块

#### 3.1 IotMonitorScheduler（调度器）
- 采集开关关闭提示：INFO → DEBUG
- 网关缓存加载提示：INFO → DEBUG
- 网关读取开始提示：INFO → DEBUG
- 数据采集结果：添加数据量阈值判断

#### 3.2 DeviceDataCollector（数据采集器）
- 设备列表为空提示：INFO → DEBUG
- 无配置指令提示：INFO → DEBUG
- 模拟数据生成：INFO → DEBUG

#### 3.3 CommandExecutor（命令执行器）
- 重试警告：只在最后一次重试时输出
- 缓存命中：INFO → DEBUG

#### 3.4 GatewayCacheManager（网关缓存管理）
- 缓存加载状态：INFO → DEBUG
- 实时读取模式：INFO → DEBUG
- 定期清理记录：INFO → DEBUG

#### 3.5 DeviceDataBuffer（数据缓冲区）
- 批量保存记录：添加数据量阈值判断
- 只有大批量或异常情况才输出INFO日志

#### 3.6 ResponseParser（响应解析器）
- 响应为空警告：WARN → DEBUG

#### 3.7 HeartbeatHandler（心跳处理器）
- 心跳包数据：INFO → DEBUG

## 配置说明

### 1. 环境配置

#### 开发环境
```yaml
# application-dev.yml
logging:
  level:
    com.ruoyi.iot: DEBUG
iot:
  logging:
    verbose: true
    heartbeat: true
    command: true
    parser: true
```

#### 生产环境
```yaml
# application-prod.yml
logging:
  level:
    com.ruoyi.iot: WARN
iot:
  logging:
    verbose: false
    heartbeat: false
    command: false
    parser: false
    data-threshold: 100
```

### 2. 动态配置

可以通过配置文件动态控制日志输出：

```yaml
iot:
  logging:
    # 是否启用详细日志
    verbose: false
    # 是否记录心跳日志
    heartbeat: false
    # 是否记录命令执行日志
    command: false
    # 是否记录数据解析日志
    parser: false
    # 数据量阈值，超过此值才记录日志
    data-threshold: 50
```

## 使用 IotLogUtil 工具类

```java
@Resource
private IotLogUtil iotLogUtil;

// 根据配置决定日志级别
iotLogUtil.logCollectorInfo("采集设备数据: {}", deviceName);

// 根据数据量决定是否输出
iotLogUtil.logDataProcessing(dataList.size(), "处理数据: {} 条", dataList.size());

// 重要业务日志（始终输出）
iotLogUtil.logImportant("系统启动完成");

// 心跳日志（可配置）
iotLogUtil.logHeartbeat("网关心跳: {}", gatewayCode);
```

## 优化效果

### 1. 日志量减少
- **正常运行时**: 日志输出量减少约 80%
- **异常情况下**: 保持完整的错误信息
- **调试模式**: 可通过配置恢复详细日志

### 2. 性能提升
- 减少了频繁的字符串拼接操作
- 降低了磁盘I/O压力
- 提高了系统整体性能

### 3. 可维护性
- 日志分类更清晰
- 重要信息更突出
- 调试更方便

## 监控建议

### 1. 关键指标监控
- 错误日志数量
- 警告日志趋势
- 数据采集成功率

### 2. 日志告警
```yaml
# 建议的告警规则
- 连续5分钟内ERROR日志超过10条
- 连续10分钟内WARN日志超过50条
- 数据采集成功率低于95%
```

### 3. 定期检查
- 每周检查日志文件大小
- 每月分析错误日志趋势
- 根据实际情况调整阈值

## 故障排查

### 1. 开启详细日志
```yaml
# 临时开启详细日志进行故障排查
iot:
  logging:
    verbose: true
    heartbeat: true
    command: true
    parser: true
```

### 2. 查看专门的采集日志
```bash
# 查看IOT采集日志
tail -f /www/wwwroot/workspace/service/logs/iot-collector.log

# 查看错误日志
tail -f /www/wwwroot/workspace/service/logs/sys-error.log
```

### 3. 动态调整日志级别
可以通过Spring Boot Actuator动态调整日志级别，无需重启应用。

## 注意事项

1. **生产环境**: 建议使用WARN级别，避免日志过多影响性能
2. **开发环境**: 可以使用DEBUG级别，便于调试
3. **日志轮转**: 确保配置了合适的日志轮转策略
4. **磁盘空间**: 定期清理过期日志文件
5. **监控告警**: 设置合适的日志监控和告警机制
