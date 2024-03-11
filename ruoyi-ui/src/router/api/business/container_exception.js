import request from '@/utils/request'

// 查询集装箱异常列表
export function listContainer_exception(query) {
  return request({
    url: '/business/container_exception/list',
    method: 'get',
    params: query
  })
}

// 查询集装箱异常详细
export function getContainer_exception(containerExceptionId) {
  return request({
    url: '/business/container_exception/' + containerExceptionId,
    method: 'get'
  })
}

// 新增集装箱异常
export function addContainer_exception(data) {
  return request({
    url: '/business/container_exception',
    method: 'post',
    data: data
  })
}

// 批量新增集装箱异常
export function addContainer_exceptionBatch(data) {
  return request({
    url: '/business/container_exception/batch',
    method: 'post',
    data: data
  })
}

// 修改集装箱异常
export function updateContainer_exception(data) {
  return request({
    url: '/business/container_exception',
    method: 'put',
    data: data
  })
}

// 批量修改集装箱异常
export function updateContainer_exceptionBatch(data) {
  return request({
    url: '/business/container_exception/batch',
    method: 'put',
    data: data
  })
}

// 删除集装箱异常
export function delContainer_exception(containerExceptionId) {
  return request({
    url: '/business/container_exception/' + containerExceptionId,
    method: 'delete'
  })
}
