import request from '@/utils/request'

// 查询贮存点列表
export function listStorehouse(query) {
  return request({
    url: '/doc/storehouse/list',
    method: 'get',
    params: query
  })
}

// 查询贮存点详细
export function getStorehouse(id) {
  return request({
    url: '/doc/storehouse/' + id,
    method: 'get'
  })
}

// 新增贮存点
export function addStorehouse(data) {
  return request({
    url: '/doc/storehouse',
    method: 'post',
    data: data
  })
}

// 批量新增贮存点
export function addStorehouseBatch(data) {
  return request({
    url: '/doc/storehouse/batch',
    method: 'post',
    data: data
  })
}

// 修改贮存点
export function updateStorehouse(data) {
  return request({
    url: '/doc/storehouse',
    method: 'put',
    data: data
  })
}

// 批量修改贮存点
export function updateStorehouseBatch(data) {
  return request({
    url: '/doc/storehouse/batch',
    method: 'put',
    data: data
  })
}

// 删除贮存点
export function delStorehouse(id) {
  return request({
    url: '/doc/storehouse/' + id,
    method: 'delete'
  })
}
