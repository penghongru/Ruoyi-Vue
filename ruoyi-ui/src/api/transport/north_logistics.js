import request from '@/utils/request'

// 查询北方物流公司列表
export function listNorth_logistics(query) {
  return request({
    url: '/transport/north_logistics/list',
    method: 'get',
    params: query
  })
}

// 查询北方物流公司详细
export function getNorth_logistics(id) {
  return request({
    url: '/transport/north_logistics/' + id,
    method: 'get'
  })
}

// 新增北方物流公司
export function addNorth_logistics(data) {
  return request({
    url: '/transport/north_logistics',
    method: 'post',
    data: data
  })
}

// 批量新增北方物流公司
export function addNorth_logisticsBatch(data) {
  return request({
    url: '/transport/north_logistics/batch',
    method: 'post',
    data: data
  })
}

// 修改北方物流公司
export function updateNorth_logistics(data) {
  return request({
    url: '/transport/north_logistics',
    method: 'put',
    data: data
  })
}

// 批量修改北方物流公司
export function updateNorth_logisticsBatch(data) {
  return request({
    url: '/transport/north_logistics/batch',
    method: 'put',
    data: data
  })
}

// 删除北方物流公司
export function delNorth_logistics(id) {
  return request({
    url: '/transport/north_logistics/' + id,
    method: 'delete'
  })
}
