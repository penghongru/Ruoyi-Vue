import request from '@/utils/request'

// 查询产成品库列表
export function listFinishedProduct(query) {
  return request({
    url: '/basic/finished_product/list',
    method: 'get',
    params: query
  })
}

// 查询产成品库详细
export function getFinishedProduct(id) {
  return request({
    url: '/basic/finished_product/' + id,
    method: 'get'
  })
}

// 根据编号查询产成品库详细
export function getFinishedProductByCode(code) {
  return request({
    url: '/basic/finished_product/code/' + code,
    method: 'get'
  })
}

// 新增产成品库
export function addFinishedProduct(data) {
  return request({
    url: '/basic/finished_product',
    method: 'post',
    data: data
  })
}

// 修改产成品库
export function updateFinishedProduct(data) {
  return request({
    url: '/basic/finished_product',
    method: 'put',
    data: data
  })
}

// 删除产成品库
export function delFinishedProduct(id) {
  return request({
    url: '/basic/finished_product/' + id,
    method: 'delete'
  })
}

// 检查产成品编号是否存在
export function checkFinishedProductCode(code) {
  return request({
    url: '/basic/finished_product/checkCode/' + code,
    method: 'get'
  })
}

// 根据客户ID查询产成品列表
export function getFinishedProductByCustomerId(customerId) {
  return request({
    url: '/basic/finished_product/customer/' + customerId,
    method: 'get'
  })
}

// 根据代理商ID查询产成品列表
export function getFinishedProductByAgentId(agentId) {
  return request({
    url: '/basic/finished_product/agent/' + agentId,
    method: 'get'
  })
}

// 导出产成品库
export function exportFinishedProduct(query) {
  return request({
    url: '/basic/finished_product/export',
    method: 'post',
    params: query
  })
}
