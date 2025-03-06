import request from '@/utils/request'

// 查询账户信息列表
export function listBack_account(query) {
  return request({
    url: '/finance/back_account/list',
    method: 'get',
    params: query
  })
}

// 查询账户信息详细
export function getBack_account(id) {
  return request({
    url: '/finance/back_account/' + id,
    method: 'get'
  })
}

// 新增账户信息
export function addBack_account(data) {
  return request({
    url: '/finance/back_account',
    method: 'post',
    data: data
  })
}

// 批量新增账户信息
export function addBack_accountBatch(data) {
  return request({
    url: '/finance/back_account/batch',
    method: 'post',
    data: data
  })
}

// 修改账户信息
export function updateBack_account(data) {
  return request({
    url: '/finance/back_account',
    method: 'put',
    data: data
  })
}

// 批量修改账户信息
export function updateBack_accountBatch(data) {
  return request({
    url: '/finance/back_account/batch',
    method: 'put',
    data: data
  })
}

// 删除账户信息
export function delBack_account(id) {
  return request({
    url: '/finance/back_account/' + id,
    method: 'delete'
  })
}
