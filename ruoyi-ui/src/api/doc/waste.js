import request from '@/utils/request'

// 查询危废列表
export function listWaste(query) {
  return request({
    url: '/doc/waste/list',
    method: 'get',
    params: query
  })
}

// 查询危废详细
export function getWaste(id) {
  return request({
    url: '/doc/waste/' + id,
    method: 'get'
  })
}

// 新增危废
export function addWaste(data) {
  return request({
    url: '/doc/waste',
    method: 'post',
    data: data
  })
}

// 批量新增危废
export function addWasteBatch(data) {
  return request({
    url: '/doc/waste/batch',
    method: 'post',
    data: data
  })
}

// 修改危废
export function updateWaste(data) {
  return request({
    url: '/doc/waste',
    method: 'put',
    data: data
  })
}

// 批量修改危废
export function updateWasteBatch(data) {
  return request({
    url: '/doc/waste/batch',
    method: 'put',
    data: data
  })
}

// 删除危废
export function delWaste(id) {
  return request({
    url: '/doc/waste/' + id,
    method: 'delete'
  })
}
