import request from '@/utils/request'

// 查询集装箱质检列表
export function listContainer_quality(query) {
  return request({
    url: '/transport/container_quality/list',
    method: 'get',
    params: query
  })
}

// 查询集装箱质检详细
export function getContainer_quality(id) {
  return request({
    url: '/transport/container_quality/' + id,
    method: 'get'
  })
}

// 新增集装箱质检
export function addContainer_quality(data) {
  return request({
    url: '/transport/container_quality',
    method: 'post',
    data: data
  })
}

// 批量新增集装箱质检
export function addContainer_qualityBatch(data) {
  return request({
    url: '/transport/container_quality/batch',
    method: 'post',
    data: data
  })
}

// 修改集装箱质检
export function updateContainer_quality(data) {
  return request({
    url: '/transport/container_quality',
    method: 'put',
    data: data
  })
}

// 批量修改集装箱质检
export function updateContainer_qualityBatch(data) {
  return request({
    url: '/transport/container_quality/batch',
    method: 'put',
    data: data
  })
}

// 删除集装箱质检
export function delContainer_quality(id) {
  return request({
    url: '/transport/container_quality/' + id,
    method: 'delete'
  })
}
