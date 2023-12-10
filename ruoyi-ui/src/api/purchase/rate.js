import request from '@/utils/request'

// 查询采购评分列表
export function listRate(query) {
  return request({
    url: '/purchase/rate/list',
    method: 'get',
    params: query
  })
}

// 查询采购评分详细
export function getRate(id) {
  return request({
    url: '/purchase/rate/' + id,
    method: 'get'
  })
}

// 新增采购评分
export function addRate(data) {
  return request({
    url: '/purchase/rate',
    method: 'post',
    data: data
  })
}

// 修改采购评分
export function updateRate(data) {
  return request({
    url: '/purchase/rate',
    method: 'put',
    data: data
  })
}

// 删除采购评分
export function delRate(id) {
  return request({
    url: '/purchase/rate/' + id,
    method: 'delete'
  })
}
