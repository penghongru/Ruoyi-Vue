import request from '@/utils/request'

// 查询FQC不良记录列表
export function listFqc_record(query) {
  return request({
    url: '/basic/fqc_record/list',
    method: 'get',
    params: query
  })
}

// 查询FQC不良记录详细
export function getFqc_record(id) {
  return request({
    url: '/basic/fqc_record/' + id,
    method: 'get'
  })
}

// 新增FQC不良记录
export function addFqc_record(data) {
  return request({
    url: '/basic/fqc_record',
    method: 'post',
    data: data
  })
}

// 批量新增FQC不良记录
export function addFqc_recordBatch(data) {
  return request({
    url: '/basic/fqc_record/batch',
    method: 'post',
    data: data
  })
}

// 修改FQC不良记录
export function updateFqc_record(data) {
  return request({
    url: '/basic/fqc_record',
    method: 'put',
    data: data
  })
}

// 批量修改FQC不良记录
export function updateFqc_recordBatch(data) {
  return request({
    url: '/basic/fqc_record/batch',
    method: 'put',
    data: data
  })
}

// 删除FQC不良记录
export function delFqc_record(id) {
  return request({
    url: '/basic/fqc_record/' + id,
    method: 'delete'
  })
}

// 查询FQC不良记录子表列表
export function getFqcRecordItems(recordId) {
  return request({
    url: '/basic/fqc_record/items/' + recordId,
    method: 'get'
  })
}

// 新增FQC不良记录子表
export function addFqcRecordItem(data) {
  return request({
    url: '/basic/fqc_record/items',
    method: 'post',
    data: data
  })
}

// 修改FQC不良记录子表
export function updateFqcRecordItem(data) {
  return request({
    url: '/basic/fqc_record/items',
    method: 'put',
    data: data
  })
}

// 删除FQC不良记录子表
export function delFqcRecordItems(ids) {
  return request({
    url: '/basic/fqc_record/items/' + ids,
    method: 'delete'
  })
}

// 批量保存FQC不良记录子表（支持重复数据合并）
export function saveFqcRecordItemsBatch(recordId, data) {
  return request({
    url: '/basic/fqc_record/items/batch/' + recordId,
    method: 'post',
    data: data
  })
}

