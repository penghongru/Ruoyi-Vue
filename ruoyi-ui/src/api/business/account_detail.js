import request from '@/utils/request'

// 查询账户明细列表
export function listAccount_detail(query) {
  return request({
    url: '/business/account_detail/list',
    method: 'get',
    params: query
  })
}

// 查询账户明细详细
export function getAccount_detail(accountDetailId) {
  return request({
    url: '/business/account_detail/' + accountDetailId,
    method: 'get'
  })
}

// 新增账户明细
export function addAccount_detail(data) {
  return request({
    url: '/business/account_detail',
    method: 'post',
    data: data
  })
}

// 批量新增账户明细
export function addAccount_detailBatch(data) {
  return request({
    url: '/business/account_detail/batch',
    method: 'post',
    data: data
  })
}

// 修改账户明细
export function updateAccount_detail(data) {
  return request({
    url: '/business/account_detail',
    method: 'put',
    data: data
  })
}

// 批量修改账户明细
export function updateAccount_detailBatch(data) {
  return request({
    url: '/business/account_detail/batch',
    method: 'put',
    data: data
  })
}

// 删除账户明细
export function delAccount_detail(accountDetailId) {
  return request({
    url: '/business/account_detail/' + accountDetailId,
    method: 'delete'
  })
}
