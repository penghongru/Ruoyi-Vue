import request from '@/utils/request'

export function dashboardStorage() {
  return request({
    url: '/dashboard/realtime/storage',
    method: 'get'
  })
}
export function dashboardChartData(timeType) {
  return request({
    url: '/dashboard/chart/data/' + timeType,
    method: 'get'
  })
}
