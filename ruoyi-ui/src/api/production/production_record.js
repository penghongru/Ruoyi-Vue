import request from '@/utils/request'

// 检查生产记录编码是否重复
export function checkProduction_recordCodeUnique(code) {
  return request({
    url: '/production/production_record/code/check/' + code,
    method: 'get'
  })
}

// 查询生产记录列表
export function listProduction_record(query) {
  return request({
    url: '/production/production_record/list',
    method: 'get',
    params: query
  })
}

// 查询生产记录列表 - 包含子表数据
export function listProduction_recordWrapper(query) {
  return request({
    url: '/production/production_record/list/wrapper',
    method: 'get',
    params: query
  })
}

// 查询生产记录详细
export function getProduction_record(id) {
  return request({
    url: '/production/production_record/' + id,
    method: 'get'
  })
}

// 新增生产记录
export function addProduction_record(data) {
  return request({
    url: '/production/production_record',
    method: 'post',
    data: data
  })
}

// 批量新增生产记录
export function addProduction_recordBatch(data) {
  return request({
    url: '/production/production_record/batch',
    method: 'post',
    data: data
  })
}

// 修改生产记录
export function updateProduction_record(data) {
  return request({
    url: '/production/production_record',
    method: 'put',
    data: data
  })
}

// 修改生产记录 - 不包含子表
export function updateProduction_recordOrigin(data) {
  return request({
    url: '/production/production_record/origin',
    method: 'put',
    data: data
  })
}

// 批量修改生产记录
export function updateProduction_recordBatch(data) {
  return request({
    url: '/production/production_record/batch',
    method: 'put',
    data: data
  })
}

// 删除生产记录 - (逻辑删除)
export function delProduction_record(id) {
  return request({
    url: '/production/production_record/' + id,
    method: 'delete'
  })
}

// 删除生产记录 - (物理删除)
export function delProduction_recordReal(id) {
  return request({
    url: '/production/production_record/real/' + id,
    method: 'delete'
  })
}
