import request from '@/utils/request'

// 查询反馈评价管理列表
export function listFeedback(query) {
  return request({
    url: '/business/feedback/list',
    method: 'get',
    params: query
  })
}

// 查询反馈评价管理详细
export function getFeedback(id) {
  return request({
    url: '/business/feedback/' + id,
    method: 'get'
  })
}

// 新增反馈评价管理
export function addFeedback(data) {
  return request({
    url: '/business/feedback',
    method: 'post',
    data: data
  })
}

// 批量新增反馈评价管理
export function addFeedbackBatch(data) {
  return request({
    url: '/business/feedback/batch',
    method: 'post',
    data: data
  })
}

// 修改反馈评价管理
export function updateFeedback(data) {
  return request({
    url: '/business/feedback',
    method: 'put',
    data: data
  })
}

// 批量修改反馈评价管理
export function updateFeedbackBatch(data) {
  return request({
    url: '/business/feedback/batch',
    method: 'put',
    data: data
  })
}

// 删除反馈评价管理
export function delFeedback(id) {
  return request({
    url: '/business/feedback/' + id,
    method: 'delete'
  })
}
