import request from '@/utils/request'

// 检查现货库存编码是否重复
export function checkInventory_stockCodeUnique(code) {
  return request({
    url: '/stock/inventory_stock/code/check/' + code,
    method: 'get'
  })
}

// 查询现货库存列表
export function listInventory_stock(query) {
  return request({
    url: '/stock/inventory_stock/list',
    method: 'get',
    params: query
  })
}

// 查询现货库存列表 - 包含子表数据
export function listInventory_stockWrapper(query) {
  return request({
    url: '/stock/inventory_stock/list/wrapper',
    method: 'get',
    params: query
  })
}

// 查询现货库存详细
export function getInventory_stock(id) {
  return request({
    url: '/stock/inventory_stock/' + id,
    method: 'get'
  })
}

// 根据产品名称查询库存
export function getInventoryByProductName(productName) {
  return request({
    url: '/stock/inventory_stock/product',
    method: 'get',
    params: {
      productName: productName
    }
  })
}

// 根据产品名称和规格查询库存
export function getInventoryByProductDetail(productName, specName) {
  return request({
    url: '/stock/inventory_stock/product/detail',
    method: 'get',
    params: {
      productName: productName,
      specName: specName
    }
  })
}

// 新增现货库存
export function addInventory_stock(data) {
  return request({
    url: '/stock/inventory_stock',
    method: 'post',
    data: data
  })
}

// 批量新增现货库存
export function addInventory_stockBatch(data) {
  return request({
    url: '/stock/inventory_stock/batch',
    method: 'post',
    data: data
  })
}

// 修改现货库存
export function updateInventory_stock(data) {
  return request({
    url: '/stock/inventory_stock',
    method: 'put',
    data: data
  })
}

// 修改现货库存 - 不包含子表
export function updateInventory_stockOrigin(data) {
  return request({
    url: '/stock/inventory_stock/origin',
    method: 'put',
    data: data
  })
}

// 批量修改现货库存
export function updateInventory_stockBatch(data) {
  return request({
    url: '/stock/inventory_stock/batch',
    method: 'put',
    data: data
  })
}

// 删除现货库存 - (逻辑删除)
export function delInventory_stock(id) {
  return request({
    url: '/stock/inventory_stock/' + id,
    method: 'delete'
  })
}

// 删除现货库存 - (物理删除)
export function delInventory_stockReal(id) {
  return request({
    url: '/stock/inventory_stock/real/' + id,
    method: 'delete'
  })
}
