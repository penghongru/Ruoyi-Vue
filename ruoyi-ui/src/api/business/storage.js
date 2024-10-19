import request from '@/utils/request'

export function listStorage(query) {
  return request({
    url: '/business/storage/list',
    method: 'get',
    params: query
  })
}
