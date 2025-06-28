import request from '@/utils/request'

// 查询客户信息配置列表
export function listCustomer_info_config(query) {
  return request({
    url: '/basic/customer_info_config/list',
    method: 'get',
    params: query
  })
}

// 查询客户信息配置详细
export function getCustomer_info_config(id) {
  return request({
    url: '/basic/customer_info_config/' + id,
    method: 'get'
  })
}

// 新增客户信息配置
export function addCustomer_info_config(data) {
  return request({
    url: '/basic/customer_info_config',
    method: 'post',
    data: data
  })
}

// 批量新增客户信息配置
export function addCustomer_info_configBatch(data) {
  return request({
    url: '/basic/customer_info_config/batch',
    method: 'post',
    data: data
  })
}

// 修改客户信息配置
export function updateCustomer_info_config(data) {
  return request({
    url: '/basic/customer_info_config',
    method: 'put',
    data: data
  })
}

// 批量修改客户信息配置
export function updateCustomer_info_configBatch(data) {
  return request({
    url: '/basic/customer_info_config/batch',
    method: 'put',
    data: data
  })
}

// 删除客户信息配置
export function delCustomer_info_config(id) {
  return request({
    url: '/basic/customer_info_config/' + id,
    method: 'delete'
  })
}
