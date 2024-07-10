import request from '@/utils/request'

// 查询配货列表
export function indexStatistics() {
  return request({
    url: '/index/statistics',
    method: 'get',
  })
}
