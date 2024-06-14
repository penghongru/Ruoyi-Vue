import request from '@/utils/request'

// 查询报名列表
export function listSign(query) {
  return request({
    url: '/business/sign/list',
    method: 'get',
    params: query
  })
}

// 查询报名详细
export function getSign(activityId) {
  return request({
    url: '/business/sign/' + activityId,
    method: 'get'
  })
}

// 新增报名
export function addSign(data) {
  return request({
    url: '/business/sign',
    method: 'post',
    data: data
  })
}

// 批量新增报名
export function addSignBatch(data) {
  return request({
    url: '/business/sign/batch',
    method: 'post',
    data: data
  })
}

// 修改报名
export function updateSign(data) {
  return request({
    url: '/business/sign',
    method: 'put',
    data: data
  })
}

// 批量修改报名
export function updateSignBatch(data) {
  return request({
    url: '/business/sign/batch',
    method: 'put',
    data: data
  })
}

// 删除报名
export function delSign(activityId) {
  return request({
    url: '/business/sign/' + activityId,
    method: 'delete'
  })
}
