import request from '@/utils/request'

// 查询平台配置列表
export function listWarehouseRecord(query) {
  return request({
    url: '/business/warehouse_record/list',
    method: 'get',
    params: query
  })
}

// 查询平台配置详细
export function getWarehouseRecord(id) {
  return request({
    url: '/business/warehouse_record/' + id,
    method: 'get'
  })
}

// 新增平台配置
export function addWarehouseRecord(data) {
  return request({
    // /return
    url: '/business/warehouse_record/return',
    method: 'post',
    data: data
  })
}

// 批量新增平台配置
export function addWarehouseRecordBatch(data) {
  return request({
    url: '/business/warehouse_record/batch',
    method: 'post',
    data: data
  })
}

// 修改平台配置
export function updateWarehouseRecord(data) {
  return request({
    url: '/business/warehouse_record',
    method: 'put',
    data: data
  })
}

// 批量修改平台配置
export function updateWarehouseRecordBatch(data) {
  return request({
    url: '/business/warehouse_record/batch',
    method: 'put',
    data: data
  })
}

// 删除平台配置
export function delWarehouseRecord(id) {
  return request({
    url: '/business/warehouse_record/' + id,
    method: 'delete'
  })
}
