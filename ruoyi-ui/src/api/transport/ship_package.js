import request from '@/utils/request'

// 查询集装箱列表
export function listShip_package(query) {
  return request({
    url: '/transport/ship_package/list',
    method: 'get',
    params: query
  })
}

// 查询集装箱详细
export function getShip_package(id) {
  return request({
    url: '/transport/ship_package/' + id,
    method: 'get'
  })
}

// 新增集装箱
export function addShip_package(data) {
  return request({
    url: '/transport/ship_package',
    method: 'post',
    data: data
  })
}

// 修改集装箱
export function updateShip_package(data) {
  return request({
    url: '/transport/ship_package',
    method: 'put',
    data: data
  })
}

// 删除集装箱
export function delShip_package(id) {
  return request({
    url: '/transport/ship_package/' + id,
    method: 'delete'
  })
}
