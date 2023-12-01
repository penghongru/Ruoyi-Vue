import request from '@/utils/request'

// 查询港口列表
export function listPort(query) {
  return request({
    url: '/basic/port/list',
    method: 'get',
    params: query
  })
}

// 查询港口详细
export function getPort(id) {
  return request({
    url: '/basic/port/' + id,
    method: 'get'
  })
}

// 新增港口
export function addPort(data) {
  return request({
    url: '/basic/port',
    method: 'post',
    data: data
  })
}

// 修改港口
export function updatePort(data) {
  return request({
    url: '/basic/port',
    method: 'put',
    data: data
  })
}

// 删除港口
export function delPort(id) {
  return request({
    url: '/basic/port/' + id,
    method: 'delete'
  })
}
