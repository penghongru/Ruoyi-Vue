import request from '@/utils/request'

// 查询入库集装箱列表
export function listStorage_container(query) {
  return request({
    url: '/business/storage_container/list',
    method: 'get',
    params: query
  })
}

// 查询入库集装箱详细
export function getStorage_container(id) {
  return request({
    url: '/business/storage_container/' + id,
    method: 'get'
  })
}

// 新增入库集装箱
export function addStorage_container(data) {
  return request({
    url: '/business/storage_container',
    method: 'post',
    data: data
  })
}

// 批量新增入库集装箱
export function addStorage_containerBatch(data) {
  return request({
    url: '/business/storage_container/batch',
    method: 'post',
    data: data
  })
}

// 修改入库集装箱
export function updateStorage_container(data) {
  return request({
    url: '/business/storage_container',
    method: 'put',
    data: data
  })
}

// 批量修改入库集装箱
export function updateStorage_containerBatch(data) {
  return request({
    url: '/business/storage_container/batch',
    method: 'put',
    data: data
  })
}

// 删除入库集装箱
export function delStorage_container(id) {
  return request({
    url: '/business/storage_container/' + id,
    method: 'delete'
  })
}
