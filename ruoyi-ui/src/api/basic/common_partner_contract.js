import request from '@/utils/request'

// 查询其他合作商协议列表
export function listCommon_partner_contract(query) {
  return request({
    url: '/basic/common_partner_contract/list',
    method: 'get',
    params: query
  })
}

// 查询其他合作商协议详细
export function getCommon_partner_contract(id) {
  return request({
    url: '/basic/common_partner_contract/' + id,
    method: 'get'
  })
}

// 新增其他合作商协议
export function addCommon_partner_contract(data) {
  return request({
    url: '/basic/common_partner_contract',
    method: 'post',
    data: data
  })
}

// 批量新增其他合作商协议
export function addCommon_partner_contractBatch(data) {
  return request({
    url: '/basic/common_partner_contract/batch',
    method: 'post',
    data: data
  })
}

// 修改其他合作商协议
export function updateCommon_partner_contract(data) {
  return request({
    url: '/basic/common_partner_contract',
    method: 'put',
    data: data
  })
}

// 批量修改其他合作商协议
export function updateCommon_partner_contractBatch(data) {
  return request({
    url: '/basic/common_partner_contract/batch',
    method: 'put',
    data: data
  })
}

// 删除其他合作商协议
export function delCommon_partner_contract(id) {
  return request({
    url: '/basic/common_partner_contract/' + id,
    method: 'delete'
  })
}
