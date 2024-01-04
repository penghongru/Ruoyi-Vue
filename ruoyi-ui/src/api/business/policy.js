import request from '@/utils/request'

// 查询保单列表
export function listPolicy(query) {
  return request({
    url: '/business/policy/list',
    method: 'get',
    params: query
  })
}

// 查询保单详细
export function getPolicy(policyId) {
  return request({
    url: '/business/policy/' + policyId,
    method: 'get'
  })
}

// 新增保单
export function addPolicy(data) {
  return request({
    url: '/business/policy',
    method: 'post',
    data: data
  })
}
// pdf 导入
export function importPolicy(data) {
  return request({
    url: '/business/policy/pdf/import',
    method: 'post',
    data: data
  })
}

// 修改保单
export function updatePolicy(data) {
  return request({
    url: '/business/policy',
    method: 'put',
    data: data
  })
}

// 删除保单
export function delPolicy(policyId) {
  return request({
    url: '/business/policy/' + policyId,
    method: 'delete'
  })
}
