import request from '@/utils/request'

// 查询投诉列表
export function listSuggestion(query) {
  return request({
    url: '/business/suggestion/list',
    method: 'get',
    params: query
  })
}

// 查询投诉详细
export function getSuggestion(suggestionId) {
  return request({
    url: '/business/suggestion/' + suggestionId,
    method: 'get'
  })
}

// 新增投诉
export function addSuggestion(data) {
  return request({
    url: '/business/suggestion',
    method: 'post',
    data: data
  })
}

// 批量新增投诉
export function addSuggestionBatch(data) {
  return request({
    url: '/business/suggestion/batch',
    method: 'post',
    data: data
  })
}

// 修改投诉
export function updateSuggestion(data) {
  return request({
    url: '/business/suggestion',
    method: 'put',
    data: data
  })
}

// 批量修改投诉
export function updateSuggestionBatch(data) {
  return request({
    url: '/business/suggestion/batch',
    method: 'put',
    data: data
  })
}

// 删除投诉
export function delSuggestion(suggestionId) {
  return request({
    url: '/business/suggestion/' + suggestionId,
    method: 'delete'
  })
}
