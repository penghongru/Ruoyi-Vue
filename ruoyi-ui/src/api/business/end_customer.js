import request from '@/utils/request'

// 查询终端客户列表
export function listEnd_customer(query) {
  return request({
    url: '/business/end_customer/list',
    method: 'get',
    params: query
  })
}

// 查询终端客户详细
export function getEnd_customer(id) {
  return request({
    url: '/business/end_customer/' + id,
    method: 'get'
  })
}

// 新增终端客户
export function addEnd_customer(data) {
  return request({
    url: '/business/end_customer',
    method: 'post',
    data: data
  })
}

// 批量新增终端客户
export function addEnd_customerBatch(data) {
  return request({
    url: '/business/end_customer/batch',
    method: 'post',
    data: data
  })
}

// 修改终端客户
export function updateEnd_customer(data) {
  return request({
    url: '/business/end_customer',
    method: 'put',
    data: data
  })
}

// 批量修改终端客户
export function updateEnd_customerBatch(data) {
  return request({
    url: '/business/end_customer/batch',
    method: 'put',
    data: data
  })
}

// 删除终端客户
export function delEnd_customer(id) {
  return request({
    url: '/business/end_customer/' + id,
    method: 'delete'
  })
}

// 同步销售人员到下级设备
export function syncSales(id) {
  return request({
    url: '/business/end_customer/syncSales/' + id,
    method: 'put'
  })
}
