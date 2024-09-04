import request from '@/utils/request'

// 查询转移记录列表
export function listTransfer_record(query) {
  return request({
    url: '/storage/transfer_record/list',
    method: 'get',
    params: query
  })
}

// 查询转移记录详细
export function getTransfer_record(id) {
  return request({
    url: '/storage/transfer_record/' + id,
    method: 'get'
  })
}

// 新增转移记录
export function addTransfer_record(data) {
  return request({
    url: '/storage/transfer_record',
    method: 'post',
    data: data
  })
}

// 批量新增转移记录
export function addTransfer_recordBatch(data) {
  return request({
    url: '/storage/transfer_record/batch',
    method: 'post',
    data: data
  })
}

// 修改转移记录
export function updateTransfer_record(data) {
  return request({
    url: '/storage/transfer_record',
    method: 'put',
    data: data
  })
}

// 批量修改转移记录
export function updateTransfer_recordBatch(data) {
  return request({
    url: '/storage/transfer_record/batch',
    method: 'put',
    data: data
  })
}

// 删除转移记录
export function delTransfer_record(id) {
  return request({
    url: '/storage/transfer_record/' + id,
    method: 'delete'
  })
}
