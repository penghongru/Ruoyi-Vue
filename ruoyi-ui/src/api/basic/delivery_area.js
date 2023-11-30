import request from '@/utils/request'

// 查询送货区域列表
export function listDelivery_area(query) {
  return request({
    url: '/basic/delivery_area/list',
    method: 'get',
    params: query
  })
}

// 查询送货区域详细
export function getDelivery_area(id) {
  return request({
    url: '/basic/delivery_area/' + id,
    method: 'get'
  })
}

// 新增送货区域
export function addDelivery_area(data) {
  return request({
    url: '/basic/delivery_area',
    method: 'post',
    data: data
  })
}

// 修改送货区域
export function updateDelivery_area(data) {
  return request({
    url: '/basic/delivery_area',
    method: 'put',
    data: data
  })
}

// 删除送货区域
export function delDelivery_area(id) {
  return request({
    url: '/basic/delivery_area/' + id,
    method: 'delete'
  })
}
