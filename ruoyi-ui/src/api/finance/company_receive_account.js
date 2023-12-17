import request from '@/utils/request'

// 查询我司收款账户列表
export function listCompany_receive_account(query) {
  return request({
    url: '/finance/company_receive_account/list',
    method: 'get',
    params: query
  })
}

// 查询我司收款账户详细
export function getCompany_receive_account(id) {
  return request({
    url: '/finance/company_receive_account/' + id,
    method: 'get'
  })
}

// 新增我司收款账户
export function addCompany_receive_account(data) {
  return request({
    url: '/finance/company_receive_account',
    method: 'post',
    data: data
  })
}

// 修改我司收款账户
export function updateCompany_receive_account(data) {
  return request({
    url: '/finance/company_receive_account',
    method: 'put',
    data: data
  })
}

// 删除我司收款账户
export function delCompany_receive_account(id) {
  return request({
    url: '/finance/company_receive_account/' + id,
    method: 'delete'
  })
}
