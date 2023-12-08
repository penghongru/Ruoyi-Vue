import request from '@/utils/request'

// 查询采购单详情列表
export function listOrder_detail(query) {
  return request({
    url: '/purchase/order_detail/list',
    method: 'get',
    params: query
  })
}

// 查询采购单详情详细
export function getOrder_detail(id) {
  return request({
    url: '/purchase/order_detail/' + id,
    method: 'get'
  })
}

// 新增采购单详情
export function addOrder_detail(data) {
  return request({
    url: '/purchase/order_detail',
    method: 'post',
    data: data
  })
}

// 修改采购单详情
export function updateOrder_detail(data) {
  return request({
    url: '/purchase/order_detail',
    method: 'put',
    data: data
  })
}

// 删除采购单详情
export function delOrder_detail(id) {
  return request({
    url: '/purchase/order_detail/' + id,
    method: 'delete'
  })
}
