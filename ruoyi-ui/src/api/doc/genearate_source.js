import request from '@/utils/request'

// 查询产生源列表
export function listGenearate_source(query) {
  return request({
    url: '/doc/genearate_source/list',
    method: 'get',
    params: query
  })
}

// 查询产生源详细
export function getGenearate_source(id) {
  return request({
    url: '/doc/genearate_source/' + id,
    method: 'get'
  })
}

// 新增产生源
export function addGenearate_source(data) {
  return request({
    url: '/doc/genearate_source',
    method: 'post',
    data: data
  })
}

// 批量新增产生源
export function addGenearate_sourceBatch(data) {
  return request({
    url: '/doc/genearate_source/batch',
    method: 'post',
    data: data
  })
}

// 修改产生源
export function updateGenearate_source(data) {
  return request({
    url: '/doc/genearate_source',
    method: 'put',
    data: data
  })
}

// 批量修改产生源
export function updateGenearate_sourceBatch(data) {
  return request({
    url: '/doc/genearate_source/batch',
    method: 'put',
    data: data
  })
}

// 删除产生源
export function delGenearate_source(id) {
  return request({
    url: '/doc/genearate_source/' + id,
    method: 'delete'
  })
}
