import request from '@/utils/request'

// 查询北方运输车队列表
export function listNorth_land_transport(query) {
  return request({
    url: '/business/north_land_transport/list',
    method: 'get',
    params: query
  })
}

// 查询北方运输车队详细
export function getNorth_land_transport(id) {
  return request({
    url: '/business/north_land_transport/' + id,
    method: 'get'
  })
}

// 新增北方运输车队
export function addNorth_land_transport(data) {
  return request({
    url: '/business/north_land_transport',
    method: 'post',
    data: data
  })
}

// 批量新增北方运输车队
export function addNorth_land_transportBatch(data) {
  return request({
    url: '/business/north_land_transport/batch',
    method: 'post',
    data: data
  })
}

// 修改北方运输车队
export function updateNorth_land_transport(data) {
  return request({
    url: '/business/north_land_transport',
    method: 'put',
    data: data
  })
}

// 批量修改北方运输车队
export function updateNorth_land_transportBatch(data) {
  return request({
    url: '/business/north_land_transport/batch',
    method: 'put',
    data: data
  })
}

// 删除北方运输车队
export function delNorth_land_transport(id) {
  return request({
    url: '/business/north_land_transport/' + id,
    method: 'delete'
  })
}
