import request from '@/utils/request'

// 查询首页统计信息
export function indexStatistic() {
  return request({
    url: '/common/statistic/index',
    method: 'get',
  })
}
