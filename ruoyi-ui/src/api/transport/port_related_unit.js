import request from '@/utils/request'

// 查询港口相关单位列表
export function listPort_related_unit(query) {
  return request({
    url: '/transport/port_related_unit/list',
    method: 'get',
    params: query
  })
}

// 查询港口相关单位详细
export function getPort_related_unit(id) {
  return request({
    url: '/transport/port_related_unit/' + id,
    method: 'get'
  })
}

// 新增港口相关单位
export function addPort_related_unit(data) {
  return request({
    url: '/transport/port_related_unit',
    method: 'post',
    data: data
  })
}

// 修改港口相关单位
export function updatePort_related_unit(data) {
  return request({
    url: '/transport/port_related_unit',
    method: 'put',
    data: data
  })
}

// 删除港口相关单位
export function delPort_related_unit(id) {
  return request({
    url: '/transport/port_related_unit/' + id,
    method: 'delete'
  })
}
