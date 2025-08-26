import request from '@/utils/request'

// 查询产值记录列表
export function listProduction_record(query) {
  return request({
    url: '/basic/production_record/list',
    method: 'get',
    params: query
  })
}

// 查询产值记录详细
export function getProduction_record(id) {
  return request({
    url: '/basic/production_record/' + id,
    method: 'get'
  })
}

// 新增产值记录
export function addProduction_record(data) {
  return request({
    url: '/basic/production_record',
    method: 'post',
    data: data
  })
}

// 批量新增产值记录
export function addProduction_recordBatch(data) {
  return request({
    url: '/basic/production_record/batch',
    method: 'post',
    data: data
  })
}

// 修改产值记录
export function updateProduction_record(data) {
  return request({
    url: '/basic/production_record',
    method: 'put',
    data: data
  })
}

// 批量修改产值记录
export function updateProduction_recordBatch(data) {
  return request({
    url: '/basic/production_record/batch',
    method: 'put',
    data: data
  })
}

// 删除产值记录
export function delProduction_record(id) {
  return request({
    url: '/basic/production_record/' + id,
    method: 'delete'
  })
}

// 查询产值记录子表列表
export function getProductionRecordItems(recordId) {
  return request({
    url: '/basic/production_record/items/' + recordId,
    method: 'get'
  })
}

// 新增产值记录子表
export function addProductionRecordItem(data) {
  return request({
    url: '/basic/production_record/items',
    method: 'post',
    data: data
  })
}

// 修改产值记录子表
export function updateProductionRecordItem(data) {
  return request({
    url: '/basic/production_record/items',
    method: 'put',
    data: data
  })
}

// 删除产值记录子表
export function delProductionRecordItems(ids) {
  return request({
    url: '/basic/production_record/items/' + ids,
    method: 'delete'
  })
}

// 导入产值记录数据
export function importProductionRecordData(data) {
  return request({
    url: '/basic/production_record/import',
    method: 'post',
    data: data
  })
}

// 批量保存产值记录子表（支持重复数据合并）
export function saveProductionRecordItemsBatch(recordId, data) {
  return request({
    url: '/basic/production_record/items/batch/' + recordId,
    method: 'post',
    data: data
  })
}

// 计算产值记录总金额
export function calculateProductionRecordTotal(recordId) {
  return request({
    url: '/basic/production_record/calculate/' + recordId,
    method: 'get'
  })
}
