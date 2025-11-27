import request from '@/utils/request'

// 获取首页能耗看板数据
export const energyConsumptionV2 = () => {
  return request({
    url: '/index/v2/energy/consumption',
    method: 'get'
  })
}

export const energyAnalysisSeasonV2 = (range) => {
  return request({
    url: '/index/v2/energy/total/analysis/' + range,
    method: 'get'
  })
}

export const energyElectricityCostCategoryV2 = () => {
  return request({
    url: '/index/v2/energy/electricity/cost/category',
    method: 'get'
  })
}

export const energyMaterialCostAnalysisV2 = (params) => {
  return request({
    url: '/index/v2/material/cost/analysis',
    method: 'get',
    params
  })
}

export const energyUseRateAnalysisV2 = (params) => {
  return request({
    url: '/index/v2/energy/use/rate/analysis',
    method: 'get',
    params
  })
}

export const deviceRunningAnalysisV2 = (params) => {
  return request({
    url: '/index/v2/device/running/analysis',
    method: 'get',
    params
  })
}

export const energyGasElectricityUseDataV2 = () => {
  return request({
    url: '/index/v2/gas/electricity/use/data',
    method: 'get'
  })
}

export const energyUnitCostTrendV2 = () => {
  return request({
    url: '/index/v2/unit/cost/trend',
    method: 'get'
  })
}

/** --- v2 ⬆️ ---  */


// 获取首页能耗看板数据
export const energyConsumption = () => {
  return request({
    url: '/index/energy/consumption',
    method: 'get'
  })
}

// 获取首页能源分析
export const energyAnalysisSeason = () => {
  return request({
    url: '/index/energy/total/analysis/season',
    method: 'get'
  })
}

// 获取首页能源趋势
export const energyCostTrend = () => {
  return request({
    url: '/index/energy/cost/trend',
    method: 'get'
  })
}

// 获取首页能源表格数据
export const energyCostTbale = () => {
  return request({
    url: '/index/energy/cost/table',
    method: 'get'
  })
}

// 获取设备状态统计
export const deviceStatus = () => {
  return request({
    url: '/index/device/status',
    method: 'get'
  })
}

// 空气质量统计
export const airQuality = () => {
  return request({
    url: '/index/air/quality',
    method: 'get'
  })
}

// 设备分布情况
export const deviceDistributed = () => {
  return request({
    url: '/index/device/distributed',
    method: 'get'
  })
}

// 获取各省的用能数据
export const areaEnergyCost = () => {
  return request({
    url: '/index/area/energy/cost',
    method: 'get'
  })
}

// 获取行业能源质量数据
export const industryEnergyUse = () => {
  return request({
    url: '/index/industry/energy/use',
    method: 'get'
  })
}

// 获取售后数据
export const billStatus = () => {
  return request({
    url: '/index/bill/status',
    method: 'get'
  })
}

// 获取地图数据
export const mapStatistic = () => {
  return request({
    url: '/index/map/statistic',
    method: 'get'
  })
}

// 获取数据钻取数据
export const indexDataAnalysis = (data) => {
  return request({
    url: '/index/v2/data/analysis',
    data: data,
    method: 'POST'
  })
}

// /index/realtimeStatistics
export const realtimeStatistics = () => {
  return request({
    url: '/index/realtimeStatistics',
    method: 'get'
  })
}

export const materialDeviceStatus = (deviceIds) => {
  return request({
    url: '/index/v2/material/device/status',
    method: 'post',
    data: deviceIds
  })
}

export const panelRangeDaily = (query) => {
  return request({
    url: '/index/v2/panel/range/daily',
    method: 'GET',
    params: query
  })
}

export const panelTodayAvg = () => {
  return request({
    url: '/index/v2/panel/today/avg',
    method: 'GET'
  })
}

// 获取看板数据缩放配置
export const getScaleConfig = () => {
  return request({
    url: '/index/v2/scale/config',
    method: 'GET'
  })
}
