import request from '@/utils/request'

// 查询南方物流公司列表
export function listSouth_logistics(query) {
  return request({
    url: '/transport/south_logistics/list',
    method: 'get',
    params: query
  })
}

// 查询南方物流公司详细
export function getSouth_logistics(id) {
  return request({
    url: '/transport/south_logistics/' + id,
    method: 'get'
  })
}

// 新增南方物流公司
export function addSouth_logistics(data) {
  return request({
    url: '/transport/south_logistics',
    method: 'post',
    data: data
  })
}

// 批量新增南方物流公司
export function addSouth_logisticsBatch(data) {
  return request({
    url: '/transport/south_logistics/batch',
    method: 'post',
    data: data
  })
}

// 修改南方物流公司
export function updateSouth_logistics(data) {
  return request({
    url: '/transport/south_logistics',
    method: 'put',
    data: data
  })
}

// 批量修改南方物流公司
export function updateSouth_logisticsBatch(data) {
  return request({
    url: '/transport/south_logistics/batch',
    method: 'put',
    data: data
  })
}

// 删除南方物流公司
export function delSouth_logistics(id) {
  return request({
    url: '/transport/south_logistics/' + id,
    method: 'delete'
  })
}
