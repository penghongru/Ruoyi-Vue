import request from '@/utils/request'

// 查询港口列表
export function listPort(query) {
  return request({
    url: '/business/port/list',
    method: 'get',
    params: query
  })
}

// 查询港口详细
export function getPort(id) {
  return request({
    url: '/business/port/' + id,
    method: 'get'
  })
}

// 新增港口
export function addPort(data) {
  return request({
    url: '/business/port',
    method: 'post',
    data: data
  })
}

// 批量新增港口
export function addPortBatch(data) {
  return request({
    url: '/business/port/batch',
    method: 'post',
    data: data
  })
}

// 修改港口
export function updatePort(data) {
  return request({
    url: '/business/port',
    method: 'put',
    data: data
  })
}

// 批量修改港口
export function updatePortBatch(data) {
  return request({
    url: '/business/port/batch',
    method: 'put',
    data: data
  })
}

// 删除港口
export function delPort(id) {
  return request({
    url: '/business/port/' + id,
    method: 'delete'
  })
}
