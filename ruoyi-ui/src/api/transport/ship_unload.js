import request from '@/utils/request'

// 查询卸船列表
export function listShip_unload(query) {
  return request({
    url: '/transport/ship_unload/list',
    method: 'get',
    params: query
  })
}

// 查询卸船详细
export function getShip_unload(id) {
  return request({
    url: '/transport/ship_unload/' + id,
    method: 'get'
  })
}

// 新增卸船
export function addShip_unload(data) {
  return request({
    url: '/transport/ship_unload',
    method: 'post',
    data: data
  })
}

// 修改卸船
export function updateShip_unload(data) {
  return request({
    url: '/transport/ship_unload',
    method: 'put',
    data: data
  })
}

// 删除卸船
export function delShip_unload(id) {
  return request({
    url: '/transport/ship_unload/' + id,
    method: 'delete'
  })
}
