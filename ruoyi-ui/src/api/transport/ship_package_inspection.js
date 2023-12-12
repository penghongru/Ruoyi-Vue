import request from '@/utils/request'

// 查询装箱质检列表
export function listShip_package_inspection(query) {
  return request({
    url: '/transport/ship_package_inspection/list',
    method: 'get',
    params: query
  })
}

// 查询装箱质检详细
export function getShip_package_inspection(id) {
  return request({
    url: '/transport/ship_package_inspection/' + id,
    method: 'get'
  })
}

// 新增装箱质检
export function addShip_package_inspection(data) {
  return request({
    url: '/transport/ship_package_inspection',
    method: 'post',
    data: data
  })
}

// 修改装箱质检
export function updateShip_package_inspection(data) {
  return request({
    url: '/transport/ship_package_inspection',
    method: 'put',
    data: data
  })
}

// 删除装箱质检
export function delShip_package_inspection(id) {
  return request({
    url: '/transport/ship_package_inspection/' + id,
    method: 'delete'
  })
}
