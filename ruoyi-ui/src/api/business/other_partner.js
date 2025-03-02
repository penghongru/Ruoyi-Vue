import request from '@/utils/request'

// 查询其他合作商列表
export function listOther_partner(query) {
  return request({
    url: '/business/other_partner/list',
    method: 'get',
    params: query
  })
}

// 查询其他合作商详细
export function getOther_partner(id) {
  return request({
    url: '/business/other_partner/' + id,
    method: 'get'
  })
}

// 新增其他合作商
export function addOther_partner(data) {
  return request({
    url: '/business/other_partner',
    method: 'post',
    data: data
  })
}

// 批量新增其他合作商
export function addOther_partnerBatch(data) {
  return request({
    url: '/business/other_partner/batch',
    method: 'post',
    data: data
  })
}

// 修改其他合作商
export function updateOther_partner(data) {
  return request({
    url: '/business/other_partner',
    method: 'put',
    data: data
  })
}

// 批量修改其他合作商
export function updateOther_partnerBatch(data) {
  return request({
    url: '/business/other_partner/batch',
    method: 'put',
    data: data
  })
}

// 删除其他合作商
export function delOther_partner(id) {
  return request({
    url: '/business/other_partner/' + id,
    method: 'delete'
  })
}
