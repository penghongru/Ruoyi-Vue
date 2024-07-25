import request from '@/utils/request'

// 查询投票记录列表
export function listRecord(query) {
  return request({
    url: '/business/record/list',
    method: 'get',
    params: query
  })
}

// 查询投票记录详细
export function getRecord(recordId) {
  return request({
    url: '/business/record/' + recordId,
    method: 'get'
  })
}

// 新增投票记录
export function addRecord(data) {
  return request({
    url: '/business/record',
    method: 'post',
    data: data
  })
}

// 批量新增投票记录
export function addRecordBatch(data) {
  return request({
    url: '/business/record/batch',
    method: 'post',
    data: data
  })
}

// 修改投票记录
export function updateRecord(data) {
  return request({
    url: '/business/record',
    method: 'put',
    data: data
  })
}

// 批量修改投票记录
export function updateRecordBatch(data) {
  return request({
    url: '/business/record/batch',
    method: 'put',
    data: data
  })
}

// 删除投票记录
export function delRecord(recordId) {
  return request({
    url: '/business/record/' + recordId,
    method: 'delete'
  })
}
