import request from '@/utils/request'

// 查询我司收款账户列表
export function listReceive_account(query) {
  return request({
    url: '/business/receive_account/list',
    method: 'get',
    params: query
  })
}

// 查询我司收款账户详细
export function getReceive_account(receiveAccountId) {
  return request({
    url: '/business/receive_account/' + receiveAccountId,
    method: 'get'
  })
}

// 新增我司收款账户
export function addReceive_account(data) {
  return request({
    url: '/business/receive_account',
    method: 'post',
    data: data
  })
}

// 批量新增我司收款账户
export function addReceive_accountBatch(data) {
  return request({
    url: '/business/receive_account/batch',
    method: 'post',
    data: data
  })
}

// 修改我司收款账户
export function updateReceive_account(data) {
  return request({
    url: '/business/receive_account',
    method: 'put',
    data: data
  })
}

// 批量修改我司收款账户
export function updateReceive_accountBatch(data) {
  return request({
    url: '/business/receive_account/batch',
    method: 'put',
    data: data
  })
}

// 删除我司收款账户
export function delReceive_account(receiveAccountId) {
  return request({
    url: '/business/receive_account/' + receiveAccountId,
    method: 'delete'
  })
}
