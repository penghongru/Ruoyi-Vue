import request from '@/utils/request'

// 查询配货列表
export function listDistribution(query) {
  return request({
    url: '/distribution/distribution/list',
    method: 'get',
    params: query
  })
}

// 查询配货详细
export function getDistribution(id) {
  return request({
    url: '/distribution/distribution/' + id,
    method: 'get'
  })
}

// 新增配货
export function addDistribution(data) {
  return request({
    url: '/distribution/distribution',
    method: 'post',
    data: data
  })
}

// 批量新增配货
export function addDistributionBatch(data) {
  return request({
    url: '/distribution/distribution/batch',
    method: 'post',
    data: data
  })
}

// 修改配货
export function updateDistribution(data) {
  return request({
    url: '/distribution/distribution',
    method: 'put',
    data: data
  })
}

// 批量修改配货
export function updateDistributionBatch(data) {
  return request({
    url: '/distribution/distribution/batch',
    method: 'put',
    data: data
  })
}

// 删除配货
export function delDistribution(id) {
  return request({
    url: '/distribution/distribution/' + id,
    method: 'delete'
  })
}
