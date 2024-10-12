import request from '@/utils/request'

export function listWasteSource(query) {
  return request({
    url: '/business/waste/list',
    method: 'get',
    params: query
  })
}
