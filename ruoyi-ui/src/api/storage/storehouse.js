import request from '@/utils/request'

// 查询仓库列表
export function listStorehouse(query) {
  return request({
    url: '/storage/storehouse/list',
    method: 'get',
    params: query
  })
}

// 查询仓库详细
export function getStorehouse(id) {
  return request({
    url: '/storage/storehouse/' + id,
    method: 'get'
  })
}

// 查询仓库基本信息（不包含产品列表）
export function getStorehouseBasicInfo(id) {
  return request({
    url: '/storage/storehouse/' + id + '/basic',
    method: 'get'
  })
}

// 新增仓库
export function addStorehouse(data) {
  return request({
    url: '/storage/storehouse',
    method: 'post',
    data: data
  })
}

// 批量新增仓库
export function addStorehouseBatch(data) {
  return request({
    url: '/storage/storehouse/batch',
    method: 'post',
    data: data
  })
}

// 修改仓库
export function updateStorehouse(data) {
  return request({
    url: '/storage/storehouse',
    method: 'put',
    data: data
  })
}

// 批量修改仓库
export function updateStorehouseBatch(data) {
  return request({
    url: '/storage/storehouse/batch',
    method: 'put',
    data: data
  })
}

// 删除仓库
export function delStorehouse(id) {
  return request({
    url: '/storage/storehouse/' + id,
    method: 'delete'
  })
}

// 分页查询仓库库存列表
export function getStorehouseStockList(storehouseId, query) {
  return request({
    url: '/storage/storehouse/' + storehouseId + '/stock',
    method: 'get',
    params: query
  })
}

// 分页查询仓库表单库存列表（用于表单编辑）
export function getStorehouseFormStockList(storehouseId, query) {
  return request({
    url: '/storage/storehouse/' + storehouseId + '/form-stock',
    method: 'get',
    params: query
  })
}

// 智能更新仓库库存（增删改查）
export function smartUpdateStorehouseStock(storehouseId, data) {
  return request({
    url: '/storage/storehouse/' + storehouseId + '/smart-update-stock',
    method: 'post',
    data: data
  })
}
