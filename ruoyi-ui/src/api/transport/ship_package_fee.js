import request from '@/utils/request'

// 查询集装箱费用列表
export function listShip_package_fee(query) {
  return request({
    url: '/transport/ship_package_fee/list',
    method: 'get',
    params: query
  })
}

// 查询集装箱费用详细
export function getShip_package_fee(id) {
  return request({
    url: '/transport/ship_package_fee/' + id,
    method: 'get'
  })
}

// 新增集装箱费用
export function addShip_package_fee(data) {
  return request({
    url: '/transport/ship_package_fee',
    method: 'post',
    data: data
  })
}

// 修改集装箱费用
export function updateShip_package_fee(data) {
  return request({
    url: '/transport/ship_package_fee',
    method: 'put',
    data: data
  })
}

// 删除集装箱费用
export function delShip_package_fee(id) {
  return request({
    url: '/transport/ship_package_fee/' + id,
    method: 'delete'
  })
}
