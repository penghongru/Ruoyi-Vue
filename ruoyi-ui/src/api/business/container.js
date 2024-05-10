import request from '@/utils/request'

// 查询集装箱列表
export function listContainer(query) {
  return request({
    url: '/business/container/list',
    method: 'get',
    params: query
  })
}

// 查询集装箱详细
export function getContainer(containerId) {
  return request({
    url: '/business/container/' + containerId,
    method: 'get'
  })
}

// 新增集装箱
export function addContainer(data) {
  return request({
    url: '/business/container',
    method: 'post',
    data: data
  })
}

// 批量新增集装箱
export function addContainerBatch(data) {
  return request({
    url: '/business/container/batch',
    method: 'post',
    data: data
  })
}

// 修改集装箱
export function updateContainer(data) {
  return request({
    url: '/business/container',
    method: 'put',
    data: data
  })
}

// 批量修改集装箱
export function updateContainerBatch(data) {
  return request({
    url: '/business/container/batch',
    method: 'put',
    data: data
  })
}

// 删除集装箱
export function delContainer(containerId) {
  return request({
    url: '/business/container/' + containerId,
    method: 'delete'
  })
}

//获取集装箱费用模版
export function getContainerTemplate() {
  return request({
    url: '/business/container/feeInfo/template',
    method: 'get',
  })
}


// 批量修改集装箱状态
export function updateContainerBatchStatus(data) {
  return request({
    url: '/business/container/status/batch',
    method: 'post',
    data: data
  })
}



