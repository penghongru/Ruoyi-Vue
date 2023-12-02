import request from '@/utils/request'

// 查询采购评分列表
export function listScore(query) {
  return request({
    url: '/purchase/score/list',
    method: 'get',
    params: query
  })
}

// 查询采购评分详细
export function getScore(id) {
  return request({
    url: '/purchase/score/' + id,
    method: 'get'
  })
}

// 新增采购评分
export function addScore(data) {
  return request({
    url: '/purchase/score',
    method: 'post',
    data: data
  })
}

// 修改采购评分
export function updateScore(data) {
  return request({
    url: '/purchase/score',
    method: 'put',
    data: data
  })
}

// 删除采购评分
export function delScore(id) {
  return request({
    url: '/purchase/score/' + id,
    method: 'delete'
  })
}
