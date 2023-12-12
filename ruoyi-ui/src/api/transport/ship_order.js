import request from '@/utils/request'

// 查询商船预定列表
export function listShip_order(query) {
  return request({
    url: '/transport/ship_order/list',
    method: 'get',
    params: query
  })
}

// 查询商船预定详细
export function getShip_order(id) {
  return request({
    url: '/transport/ship_order/' + id,
    method: 'get'
  })
}

// 新增商船预定
export function addShip_order(data) {
  return request({
    url: '/transport/ship_order',
    method: 'post',
    data: data
  })
}

// 修改商船预定
export function updateShip_order(data) {
  return request({
    url: '/transport/ship_order',
    method: 'put',
    data: data
  })
}

// 删除商船预定
export function delShip_order(id) {
  return request({
    url: '/transport/ship_order/' + id,
    method: 'delete'
  })
}
