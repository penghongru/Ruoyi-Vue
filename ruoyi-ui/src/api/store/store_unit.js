import request from '@/utils/request'

// 查询仓储单位列表
export function listStore_unit(query) {
  return request({
    url: '/store/store_unit/list',
    method: 'get',
    params: query
  })
}

// 查询仓储单位详细
export function getStore_unit(id) {
  return request({
    url: '/store/store_unit/' + id,
    method: 'get'
  })
}
// 查询仓储单位库存
export function getStore_unit_stock(id) {
  return request({
    url: '/store/store_unit/stock/' + id,
    method: 'get'
  })
}

// 新增仓储单位
export function addStore_unit(data) {
  return request({
    url: '/store/store_unit',
    method: 'post',
    data: data
  })
}

// 修改仓储单位
export function updateStore_unit(data) {
  return request({
    url: '/store/store_unit',
    method: 'put',
    data: data
  })
}

// 删除仓储单位
export function delStore_unit(id) {
  return request({
    url: '/store/store_unit/' + id,
    method: 'delete'
  })
}
