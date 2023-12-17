import request from '@/utils/request'

// 查询账户明细列表
export function listAccount_detail(query) {
  return request({
    url: '/finance/account_detail/list',
    method: 'get',
    params: query
  })
}

// 查询账户明细详细
export function getAccount_detail(id) {
  return request({
    url: '/finance/account_detail/' + id,
    method: 'get'
  })
}

// 新增账户明细
export function addAccount_detail(data) {
  return request({
    url: '/finance/account_detail',
    method: 'post',
    data: data
  })
}

// 修改账户明细
export function updateAccount_detail(data) {
  return request({
    url: '/finance/account_detail',
    method: 'put',
    data: data
  })
}

// 删除账户明细
export function delAccount_detail(id) {
  return request({
    url: '/finance/account_detail/' + id,
    method: 'delete'
  })
}
