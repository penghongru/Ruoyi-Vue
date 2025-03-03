import request from '@/utils/request'

// 查询在库集装箱列表
export function listStorehouse_container(query) {
  return request({
    url: '/business/storehouse_container/list',
    method: 'get',
    params: query
  })
}

// 查询在库集装箱详细
export function getStorehouse_container(id) {
  return request({
    url: '/business/storehouse_container/' + id,
    method: 'get'
  })
}

// 新增在库集装箱
export function addStorehouse_container(data) {
  return request({
    url: '/business/storehouse_container',
    method: 'post',
    data: data
  })
}

// 批量新增在库集装箱
export function addStorehouse_containerBatch(data) {
  return request({
    url: '/business/storehouse_container/batch',
    method: 'post',
    data: data
  })
}

// 修改在库集装箱
export function updateStorehouse_container(data) {
  return request({
    url: '/business/storehouse_container',
    method: 'put',
    data: data
  })
}

// 批量修改在库集装箱
export function updateStorehouse_containerBatch(data) {
  return request({
    url: '/business/storehouse_container/batch',
    method: 'put',
    data: data
  })
}

// 删除在库集装箱
export function delStorehouse_container(id) {
  return request({
    url: '/business/storehouse_container/' + id,
    method: 'delete'
  })
}
