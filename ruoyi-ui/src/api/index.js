import request from '@/utils/request'

// 查询投票列表
export function indexInfo() {
  return request({
    url: '/index/info',
    method: 'get',
  })
}

