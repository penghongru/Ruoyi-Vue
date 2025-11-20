import request from '@/utils/request'

// 查询组态管理列表
export function listCustomer_configuration(query) {
  return request({
    url: '/project/customer_configuration/list',
    method: 'get',
    params: query
  })
}

// 查询组态管理详细
export function getCustomer_configuration(id) {
  return request({
    url: '/project/customer_configuration/' + id,
    method: 'get'
  })
}

// 新增组态管理
export function addCustomer_configuration(data) {
  return request({
    url: '/project/customer_configuration',
    method: 'post',
    data: data
  })
}

// 批量新增组态管理
export function addCustomer_configurationBatch(data) {
  return request({
    url: '/project/customer_configuration/batch',
    method: 'post',
    data: data
  })
}

// 修改组态管理
export function updateCustomer_configuration(data) {
  return request({
    url: '/project/customer_configuration',
    method: 'put',
    data: data
  })
}

// 批量修改组态管理
export function updateCustomer_configurationBatch(data) {
  return request({
    url: '/project/customer_configuration/batch',
    method: 'put',
    data: data
  })
}

// 删除组态管理
export function delCustomer_configuration(id) {
  return request({
    url: '/project/customer_configuration/' + id,
    method: 'delete'
  })
}

// 根据网关编码获取安卓大屏组态
export function getByGatewayCode(gatewayCode) {
  return request({
    url: '/project/customer_configuration/getByGatewayCode',
    method: 'get',
    params: { gatewayCode }
  })
}
