import request from '@/utils/request'

// 查询其他合作商列表
export function listCommon_partner(query) {
  return request({
    url: '/basic/common_partner/list',
    method: 'get',
    params: query
  })
}

// 查询其他合作商详细
export function getCommon_partner(id) {
  return request({
    url: '/basic/common_partner/' + id,
    method: 'get'
  })
}

// 新增其他合作商
export function addCommon_partner(data) {
  return request({
    url: '/basic/common_partner',
    method: 'post',
    data: data
  })
}

// 批量新增其他合作商
export function addCommon_partnerBatch(data) {
  return request({
    url: '/basic/common_partner/batch',
    method: 'post',
    data: data
  })
}

// 修改其他合作商
export function updateCommon_partner(data) {
  return request({
    url: '/basic/common_partner',
    method: 'put',
    data: data
  })
}

// 批量修改其他合作商
export function updateCommon_partnerBatch(data) {
  return request({
    url: '/basic/common_partner/batch',
    method: 'put',
    data: data
  })
}

// 删除其他合作商
export function delCommon_partner(id) {
  return request({
    url: '/basic/common_partner/' + id,
    method: 'delete'
  })
}
