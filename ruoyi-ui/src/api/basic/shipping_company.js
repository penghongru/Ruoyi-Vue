import request from '@/utils/request'

// 查询船务公司列表
export function listShipping_company(query) {
  return request({
    url: '/basic/shipping_company/list',
    method: 'get',
    params: query
  })
}

// 查询船务公司详细
export function getShipping_company(id) {
  return request({
    url: '/basic/shipping_company/' + id,
    method: 'get'
  })
}

// 新增船务公司
export function addShipping_company(data) {
  return request({
    url: '/basic/shipping_company',
    method: 'post',
    data: data
  })
}

// 修改船务公司
export function updateShipping_company(data) {
  return request({
    url: '/basic/shipping_company',
    method: 'put',
    data: data
  })
}

// 删除船务公司
export function delShipping_company(id) {
  return request({
    url: '/basic/shipping_company/' + id,
    method: 'delete'
  })
}
