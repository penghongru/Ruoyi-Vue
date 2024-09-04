import request from '@/utils/request'

// 查询入库记录列表
export function listStorage_record(query) {
  return request({
    url: '/storage/storage_record/list',
    method: 'get',
    params: query
  })
}

// 查询入库记录详细
export function getStorage_record(id) {
  return request({
    url: '/storage/storage_record/' + id,
    method: 'get'
  })
}

// 新增入库记录
export function addStorage_record(data) {
  return request({
    url: '/storage/storage_record',
    method: 'post',
    data: data
  })
}

// 批量新增入库记录
export function addStorage_recordBatch(data) {
  return request({
    url: '/storage/storage_record/batch',
    method: 'post',
    data: data
  })
}

// 修改入库记录
export function updateStorage_record(data) {
  return request({
    url: '/storage/storage_record',
    method: 'put',
    data: data
  })
}

// 批量修改入库记录
export function updateStorage_recordBatch(data) {
  return request({
    url: '/storage/storage_record/batch',
    method: 'put',
    data: data
  })
}

// 删除入库记录
export function delStorage_record(id) {
  return request({
    url: '/storage/storage_record/' + id,
    method: 'delete'
  })
}
