import request from '@/utils/request'

export function listWaste(query) {
  return request({
    url: '/business/waste/list',
    method: 'get',
    params: query
  })
}
