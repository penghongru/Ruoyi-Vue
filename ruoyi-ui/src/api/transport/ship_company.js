import request from '@/utils/request'

// 查询海运公司列表
export function listShip_company(query) {
  return request({
    url: '/transport/ship_company/list',
    method: 'get',
    params: query
  })
}

// 查询海运公司详细
export function getShip_company(id) {
  return request({
    url: '/transport/ship_company/' + id,
    method: 'get'
  })
}

// 新增海运公司
export function addShip_company(data) {
  return request({
    url: '/transport/ship_company',
    method: 'post',
    data: data
  })
}

// 批量新增海运公司
export function addShip_companyBatch(data) {
  return request({
    url: '/transport/ship_company/batch',
    method: 'post',
    data: data
  })
}

// 修改海运公司
export function updateShip_company(data) {
  return request({
    url: '/transport/ship_company',
    method: 'put',
    data: data
  })
}

// 批量修改海运公司
export function updateShip_companyBatch(data) {
  return request({
    url: '/transport/ship_company/batch',
    method: 'put',
    data: data
  })
}

// 删除海运公司
export function delShip_company(id) {
  return request({
    url: '/transport/ship_company/' + id,
    method: 'delete'
  })
}
