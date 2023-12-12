import request from '@/utils/request'

// 查询海运列表
export function listSea_transport(query) {
  return request({
    url: '/transport/sea_transport/list',
    method: 'get',
    params: query
  })
}

// 查询海运详细
export function getSea_transport(id) {
  return request({
    url: '/transport/sea_transport/' + id,
    method: 'get'
  })
}

// 新增海运
export function addSea_transport(data) {
  return request({
    url: '/transport/sea_transport',
    method: 'post',
    data: data
  })
}

// 修改海运
export function updateSea_transport(data) {
  return request({
    url: '/transport/sea_transport',
    method: 'put',
    data: data
  })
}

// 删除海运
export function delSea_transport(id) {
  return request({
    url: '/transport/sea_transport/' + id,
    method: 'delete'
  })
}
