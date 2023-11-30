import request from '@/utils/request'

// 查询运输车队列表
export function listTransport_fleet(query) {
  return request({
    url: '/basic/transport_fleet/list',
    method: 'get',
    params: query
  })
}

// 查询运输车队详细
export function getTransport_fleet(id) {
  return request({
    url: '/basic/transport_fleet/' + id,
    method: 'get'
  })
}

// 新增运输车队
export function addTransport_fleet(data) {
  return request({
    url: '/basic/transport_fleet',
    method: 'post',
    data: data
  })
}

// 修改运输车队
export function updateTransport_fleet(data) {
  return request({
    url: '/basic/transport_fleet',
    method: 'put',
    data: data
  })
}

// 删除运输车队
export function delTransport_fleet(id) {
  return request({
    url: '/basic/transport_fleet/' + id,
    method: 'delete'
  })
}
