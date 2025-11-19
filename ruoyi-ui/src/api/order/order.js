import request from '@/utils/request'

// 查询订单列表
export function listOrder(query) {
  return request({
    url: '/order/order/list',
    method: 'get',
    params: query
  })
}

// 查询订单详细
export function getOrder(id) {
  return request({
    url: '/order/order/' + id,
    method: 'get'
  })
}

// 新增订单
export function addOrder(data) {
  return request({
    url: '/order/order',
    method: 'post',
    data: data
  })
}

// 批量新增订单
export function addOrderBatch(data) {
  return request({
    url: '/order/order/batch',
    method: 'post',
    data: data
  })
}

// 修改订单
export function updateOrder(data) {
  return request({
    url: '/order/order',
    method: 'put',
    data: data
  })
}

// 批量修改订单
export function updateOrderBatch(data) {
  return request({
    url: '/order/order/batch',
    method: 'put',
    data: data
  })
}

// 删除订单
export function delOrder(id) {
  return request({
    url: '/order/order/' + id,
    method: 'delete'
  })
}

// 导入订单
export function importOrder(filePath) {
  return request({
    url: '/order/order/import?filePath=' + filePath,
    method: 'post',
    timeout: 30000
  })
}

// 导入订单
export function importOrderProduct(filePath) {
  return request({
    url: '/order/order/product/import?filePath=' + filePath,
    method: 'post',
    timeout: 30000
  })
}

// 清空待出库
export function clearPreOut(orderId) {
  return request({
    url: '/order/order/clear/pre/out/' + orderId,
    method: 'post'
  })
}

// 完成订单
export function completeOrder(id) {
  return request({
    url: '/order/order/complete/' + id,
    method: 'put'
  })
}

// 取消完成订单
export function uncompleteOrder(id) {
  return request({
    url: '/order/order/uncomplete/' + id,
    method: 'put'
  })
}

// 根据订单统计条件查询订单列表
export function listOrderByStatisticsCondition(data) {
  return request({
    url: '/order/order/listByStatisticsCondition',
    method: 'post',
    data: data
  })
}

// 根据订单分析条件查询订单列表
export function listOrderByAnalyzeCondition(data) {
  return request({
    url: '/order/order/listByAnalyzeCondition',
    method: 'post',
    data: data
  })
}
