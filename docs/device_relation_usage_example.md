# 设备关联功能使用说明

## 功能概述

设备关联功能允许空压机设备关联电表和干燥机设备，当空压机无实际数据时，系统会自动通过关联设备的数据生成模拟数据。

## 自动状态设置

系统会自动根据设备的关联信息设置 `is_device_related` 字段：

- **有关联设备时**：`is_device_related = '1'`，并自动设置默认系数（如果未设置）
- **无关联设备时**：`is_device_related = '0'`，并清空所有系数字段

## 关联条件

设备被认为有关联当满足以下任一条件：
- `related_meter_id` 不为空
- `related_dryer_id` 不为空  
- `related_meter_code` 不为空且不为空字符串
- `related_dryer_code` 不为空且不为空字符串

## API 使用示例

### 1. 设置设备关联关系

```http
POST /business/device/relation/set
Content-Type: application/json

{
    "id": 1,
    "relatedDryerId": 2,
    "relatedDryerCode": "DRYER_001",
    "workPressureCoefficient": 1.2000,
    "inletTempCoefficient": 0.9000,
    "oilTempCoefficient": 1.1000
}
```

**响应**：
```json
{
    "code": 200,
    "msg": "操作成功",
    "data": null
}
```

### 2. 获取可关联的设备列表

```http
GET /business/device/relation/available/dryer
```

**响应**：
```json
{
    "code": 200,
    "msg": "查询成功",
    "data": [
        {
            "id": 2,
            "code": "DRYER_001",
            "name": "干燥机001",
            "status": "运行"
        }
    ]
}
```

## 数据模拟逻辑

当空压机设备无实际数据时，系统会：

1. **检查关联状态**：`is_device_related = '1'`
2. **获取干燥机数据**：查询关联干燥机的最新数据
3. **计算模拟数据**：
   - 供气压力 = 干燥机工作压力 × 工作压力系数
   - 排气温度 = 干燥机进气温度 × 进气温度系数
   - 油温 = 干燥机油温 × 油温系数

## 系数配置

### 默认系数
- 工作压力系数：1.0000
- 进气温度系数：1.0000
- 油温系数：1.0000

### 自定义系数
可以根据实际设备特性调整系数：

```json
{
    "workPressureCoefficient": 1.2000,  // 供气压力 = 工作压力 × 1.2
    "inletTempCoefficient": 0.9000,     // 排气温度 = 进气温度 × 0.9
    "oilTempCoefficient": 1.1000        // 油温 = 干燥机油温 × 1.1
}
```

## 配置文件设置

在 `application.yml` 中可以配置属性编码映射：

```yaml
device:
  simulation:
    compressor:
      supply-pressure-code: supply_pressure
      exhaust-temp-code: exhaust_temp
      oil-temp-code: oil_temp
    dryer:
      work-pressure-code: work_pressure
      inlet-temp-code: inlet_temp
      oil-temp-code: oil_temp
```

## 数据库字段说明

| 字段名 | 类型 | 说明 |
|--------|------|------|
| `related_meter_id` | BIGINT | 关联电表ID |
| `related_meter_code` | VARCHAR(64) | 关联电表编号 |
| `related_dryer_id` | BIGINT | 关联干燥机ID |
| `related_dryer_code` | VARCHAR(64) | 关联干燥机编号 |
| `work_pressure_coefficient` | DECIMAL(10,4) | 工作压力系数 |
| `inlet_temp_coefficient` | DECIMAL(10,4) | 进气温度系数 |
| `oil_temp_coefficient` | DECIMAL(10,4) | 油温系数 |
| `is_device_related` | CHAR(1) | 是否关联设备(0否 1是) |

## 注意事项

1. **自动状态管理**：`is_device_related` 字段由系统自动维护，无需手动设置
2. **系数默认值**：有关联设备时，系数会自动设置为 1.0000（如果未指定）
3. **数据清理**：无关联设备时，所有系数字段会被自动清空
4. **实时生效**：设备关联关系的修改会立即生效，影响下次数据采集
5. **日志记录**：数据模拟过程会记录详细日志，便于调试和监控

## 故障排除

### 1. 模拟数据未生成
- 检查设备的 `is_device_related` 是否为 '1'
- 确认关联设备存在且有数据
- 查看应用日志中的模拟数据生成记录

### 2. 系数计算异常
- 检查系数值是否为有效数字
- 确认关联设备的数据格式正确
- 查看错误日志中的具体异常信息

### 3. 关联设备不存在
- 验证关联设备ID是否正确
- 确认关联设备未被删除
- 检查设备编号是否匹配
