import request from '@/utils/request'

// 查询押金列表
export function indexInfo(query) {
  return request({
    url: '/business/index/info',
    method: 'post',
    data: query
  })
}

