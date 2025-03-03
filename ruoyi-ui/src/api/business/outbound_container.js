import request from '@/utils/request'

// 查询出库集装箱列表
export function listOutbound_container(query) {
  return request({
    url: '/business/outbound_container/list',
    method: 'get',
    params: query
  })
}

// 查询出库集装箱详细
export function getOutbound_container(id) {
  return request({
    url: '/business/outbound_container/' + id,
    method: 'get'
  })
}

// 新增出库集装箱
export function addOutbound_container(data) {
  return request({
    url: '/business/outbound_container',
    method: 'post',
    data: data
  })
}

// 批量新增出库集装箱
export function addOutbound_containerBatch(data) {
  return request({
    url: '/business/outbound_container/batch',
    method: 'post',
    data: data
  })
}

// 修改出库集装箱
export function updateOutbound_container(data) {
  return request({
    url: '/business/outbound_container',
    method: 'put',
    data: data
  })
}

// 批量修改出库集装箱
export function updateOutbound_containerBatch(data) {
  return request({
    url: '/business/outbound_container/batch',
    method: 'put',
    data: data
  })
}

// 删除出库集装箱
export function delOutbound_container(id) {
  return request({
    url: '/business/outbound_container/' + id,
    method: 'delete'
  })
}
