import request from '@/utils/request'

// 查询港口管理列表
export function listPort(query) {
  return request({
    url: '/transport/port/list',
    method: 'get',
    params: query
  })
}

// 查询港口管理详细
export function getPort(id) {
  return request({
    url: '/transport/port/' + id,
    method: 'get'
  })
}

// 新增港口管理
export function addPort(data) {
  return request({
    url: '/transport/port',
    method: 'post',
    data: data
  })
}

// 批量新增港口管理
export function addPortBatch(data) {
  return request({
    url: '/transport/port/batch',
    method: 'post',
    data: data
  })
}

// 修改港口管理
export function updatePort(data) {
  return request({
    url: '/transport/port',
    method: 'put',
    data: data
  })
}

// 批量修改港口管理
export function updatePortBatch(data) {
  return request({
    url: '/transport/port/batch',
    method: 'put',
    data: data
  })
}

// 删除港口管理
export function delPort(id) {
  return request({
    url: '/transport/port/' + id,
    method: 'delete'
  })
}
