import request from '@/utils/request'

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

export const energyCostTbale = () => {
  return request({
    url: '/index/energy/cost/table',
    method: 'get'
  })
}