import request from '@/utils/request'

// 查询押金列表
export function listDeposit(query) {
  return request({
    url: '/business/deposit/list',
    method: 'get',
    params: query
  })
}

// 查询押金详细
export function getDeposit(depositId) {
  return request({
    url: '/business/deposit/' + depositId,
    method: 'get'
  })
}

// 新增押金
export function addDeposit(data) {
  return request({
    url: '/business/deposit',
    method: 'post',
    data: data
  })
}

// 批量新增押金
export function addDepositBatch(data) {
  return request({
    url: '/business/deposit/batch',
    method: 'post',
    data: data
  })
}

// 修改押金
export function updateDeposit(data) {
  return request({
    url: '/business/deposit',
    method: 'put',
    data: data
  })
}

// 批量修改押金
export function updateDepositBatch(data) {
  return request({
    url: '/business/deposit/batch',
    method: 'put',
    data: data
  })
}

// 删除押金
export function delDeposit(depositId) {
  return request({
    url: '/business/deposit/' + depositId,
    method: 'delete'
  })
}
