import request from '@/utils/request'

export function listWaste(query) {
  return request({
    url: '/business/waste/list',
    method: 'get',
    params: query
  })
}

// 查询平台配置详细
export function getWaste(id) {
  return request({
    url: '/business/waste/' + id,
    method: 'get'
  })
}

// 查询平台配置详细
export function updateWaste(data) {
  return request({
    url: '/business/waste',
    method: 'put',
    data: data
  })
}

export function delWaste(categoryId) {
  return request({
    url: '/business/waste/' + categoryId,
    method: 'delete'
  })
}
