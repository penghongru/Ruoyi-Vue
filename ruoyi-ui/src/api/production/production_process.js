import request from '@/utils/request'

// 检查生产工序编码是否重复
export function checkProduction_processCodeUnique(code) {
  return request({
    url: '/production/production_process/code/check/' + code,
    method: 'get'
  })
}

// 查询生产工序列表
export function listProduction_process(query) {
  return request({
    url: '/production/production_process/list',
    method: 'get',
    params: query
  })
}

// 查询生产工序列表 - 包含子表数据
export function listProduction_processWrapper(query) {
  return request({
    url: '/production/production_process/list/wrapper',
    method: 'get',
    params: query
  })
}

// 查询生产工序详细
export function getProduction_process(id) {
  return request({
    url: '/production/production_process/' + id,
    method: 'get'
  })
}

// 新增生产工序
export function addProduction_process(data) {
  return request({
    url: '/production/production_process',
    method: 'post',
    data: data
  })
}

// 批量新增生产工序
export function addProduction_processBatch(data) {
  return request({
    url: '/production/production_process/batch',
    method: 'post',
    data: data
  })
}

// 修改生产工序
export function updateProduction_process(data) {
  return request({
    url: '/production/production_process',
    method: 'put',
    data: data
  })
}

// 修改生产工序 - 不包含子表
export function updateProduction_processOrigin(data) {
  return request({
    url: '/production/production_process/origin',
    method: 'put',
    data: data
  })
}

// 批量修改生产工序
export function updateProduction_processBatch(data) {
  return request({
    url: '/production/production_process/batch',
    method: 'put',
    data: data
  })
}

// 删除生产工序 - (逻辑删除)
export function delProduction_process(id) {
  return request({
    url: '/production/production_process/' + id,
    method: 'delete'
  })
}

// 删除生产工序 - (物理删除)
export function delProduction_processReal(id) {
  return request({
    url: '/production/production_process/real/' + id,
    method: 'delete'
  })
}
