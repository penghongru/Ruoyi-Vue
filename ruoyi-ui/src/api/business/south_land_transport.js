import request from '@/utils/request'

// 查询南方物流公司列表
export function listSouth_land_transport(query) {
  return request({
    url: '/business/south_land_transport/list',
    method: 'get',
    params: query
  })
}

// 查询南方物流公司详细
export function getSouth_land_transport(id) {
  return request({
    url: '/business/south_land_transport/' + id,
    method: 'get'
  })
}

// 新增南方物流公司
export function addSouth_land_transport(data) {
  return request({
    url: '/business/south_land_transport',
    method: 'post',
    data: data
  })
}

// 批量新增南方物流公司
export function addSouth_land_transportBatch(data) {
  return request({
    url: '/business/south_land_transport/batch',
    method: 'post',
    data: data
  })
}

// 修改南方物流公司
export function updateSouth_land_transport(data) {
  return request({
    url: '/business/south_land_transport',
    method: 'put',
    data: data
  })
}

// 批量修改南方物流公司
export function updateSouth_land_transportBatch(data) {
  return request({
    url: '/business/south_land_transport/batch',
    method: 'put',
    data: data
  })
}

// 删除南方物流公司
export function delSouth_land_transport(id) {
  return request({
    url: '/business/south_land_transport/' + id,
    method: 'delete'
  })
}
