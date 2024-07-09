import request from '@/utils/request'

// 查询配货设置列表
export function listDistribution_settle(query) {
  return request({
    url: '/distribution/distribution_settle/list',
    method: 'get',
    params: query
  })
}

// 查询配货设置详细
export function getDistribution_settle(id) {
  return request({
    url: '/distribution/distribution_settle/' + id,
    method: 'get'
  })
}

// 新增配货设置
export function addDistribution_settle(data) {
  return request({
    url: '/distribution/distribution_settle',
    method: 'post',
    data: data
  })
}

// 批量新增配货设置
export function addDistribution_settleBatch(data) {
  return request({
    url: '/distribution/distribution_settle/batch',
    method: 'post',
    data: data
  })
}

// 修改配货设置
export function updateDistribution_settle(data) {
  return request({
    url: '/distribution/distribution_settle',
    method: 'put',
    data: data
  })
}

// 批量修改配货设置
export function updateDistribution_settleBatch(data) {
  return request({
    url: '/distribution/distribution_settle/batch',
    method: 'put',
    data: data
  })
}

// 删除配货设置
export function delDistribution_settle(id) {
  return request({
    url: '/distribution/distribution_settle/' + id,
    method: 'delete'
  })
}
