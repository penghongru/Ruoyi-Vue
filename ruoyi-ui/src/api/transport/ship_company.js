import request from '@/utils/request'

// 查询船务公司列表
export function listShip_company(query) {
  return request({
    url: '/transport/ship_company/list',
    method: 'get',
    params: query
  })
}

// 查询船务公司详细
export function getShip_company(id) {
  return request({
    url: '/transport/ship_company/' + id,
    method: 'get'
  })
}

// 新增船务公司
export function addShip_company(data) {
  return request({
    url: '/transport/ship_company',
    method: 'post',
    data: data
  })
}

// 修改船务公司
export function updateShip_company(data) {
  return request({
    url: '/transport/ship_company',
    method: 'put',
    data: data
  })
}

// 删除船务公司
export function delShip_company(id) {
  return request({
    url: '/transport/ship_company/' + id,
    method: 'delete'
  })
}
