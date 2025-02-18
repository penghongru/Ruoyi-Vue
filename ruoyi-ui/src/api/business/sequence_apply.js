import request from '@/utils/request'

// 查询序列号申请列表
export function listSequence_apply(query) {
  return request({
    url: '/business/sequence_apply/list',
    method: 'get',
    params: query
  })
}

// 查询序列号申请详细
export function getSequence_apply(id) {
  return request({
    url: '/business/sequence_apply/' + id,
    method: 'get'
  })
}

// 新增序列号申请
export function addSequence_apply(data) {
  return request({
    url: '/business/sequence_apply',
    method: 'post',
    data: data
  })
}

// 批量新增序列号申请
export function addSequence_applyBatch(data) {
  return request({
    url: '/business/sequence_apply/batch',
    method: 'post',
    data: data
  })
}

// 修改序列号申请
export function updateSequence_apply(data) {
  return request({
    url: '/business/sequence_apply',
    method: 'put',
    data: data
  })
}

// 批量修改序列号申请
export function updateSequence_applyBatch(data) {
  return request({
    url: '/business/sequence_apply/batch',
    method: 'put',
    data: data
  })
}

// 删除序列号申请
export function delSequence_apply(id) {
  return request({
    url: '/business/sequence_apply/' + id,
    method: 'delete'
  })
}
