import request from '@/utils/request'

// 查询集装箱称重列表
export function listContainer_pound(query) {
  return request({
    url: '/transport/container_pound/list',
    method: 'get',
    params: query
  })
}

// 查询集装箱称重详细
export function getContainer_pound(id) {
  return request({
    url: '/transport/container_pound/' + id,
    method: 'get'
  })
}

// 新增集装箱称重
export function addContainer_pound(data) {
  return request({
    url: '/transport/container_pound',
    method: 'post',
    data: data
  })
}

// 批量新增集装箱称重
export function addContainer_poundBatch(data) {
  return request({
    url: '/transport/container_pound/batch',
    method: 'post',
    data: data
  })
}

// 修改集装箱称重
export function updateContainer_pound(data) {
  return request({
    url: '/transport/container_pound',
    method: 'put',
    data: data
  })
}

// 批量修改集装箱称重
export function updateContainer_poundBatch(data) {
  return request({
    url: '/transport/container_pound/batch',
    method: 'put',
    data: data
  })
}

// 删除集装箱称重
export function delContainer_pound(id) {
  return request({
    url: '/transport/container_pound/' + id,
    method: 'delete'
  })
}
