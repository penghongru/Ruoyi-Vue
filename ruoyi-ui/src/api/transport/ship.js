import request from '@/utils/request'

// 查询商船列表
export function listShip(query) {
  return request({
    url: '/transport/ship/list',
    method: 'get',
    params: query
  })
}

// 查询商船详细
export function getShip(id) {
  return request({
    url: '/transport/ship/' + id,
    method: 'get'
  })
}

// 新增商船
export function addShip(data) {
  return request({
    url: '/transport/ship',
    method: 'post',
    data: data
  })
}

// 修改商船
export function updateShip(data) {
  return request({
    url: '/transport/ship',
    method: 'put',
    data: data
  })
}

// 删除商船
export function delShip(id) {
  return request({
    url: '/transport/ship/' + id,
    method: 'delete'
  })
}
