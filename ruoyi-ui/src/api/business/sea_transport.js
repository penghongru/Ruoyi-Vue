import request from '@/utils/request'

// 查询海运公司列表
export function listSea_transport(query) {
  return request({
    url: '/business/sea_transport/list',
    method: 'get',
    params: query
  })
}

// 查询海运公司详细
export function getSea_transport(id) {
  return request({
    url: '/business/sea_transport/' + id,
    method: 'get'
  })
}

// 新增海运公司
export function addSea_transport(data) {
  return request({
    url: '/business/sea_transport',
    method: 'post',
    data: data
  })
}

// 批量新增海运公司
export function addSea_transportBatch(data) {
  return request({
    url: '/business/sea_transport/batch',
    method: 'post',
    data: data
  })
}

// 修改海运公司
export function updateSea_transport(data) {
  return request({
    url: '/business/sea_transport',
    method: 'put',
    data: data
  })
}

// 批量修改海运公司
export function updateSea_transportBatch(data) {
  return request({
    url: '/business/sea_transport/batch',
    method: 'put',
    data: data
  })
}

// 删除海运公司
export function delSea_transport(id) {
  return request({
    url: '/business/sea_transport/' + id,
    method: 'delete'
  })
}
