import request from '@/utils/request'

// 查询维修工程师列表
export function listEngineer_repair(query) {
  return request({
    url: '/business/engineer_repair/list',
    method: 'get',
    params: query
  })
}

// 查询维修工程师详细
export function getEngineer_repair(id) {
  return request({
    url: '/business/engineer_repair/' + id,
    method: 'get'
  })
}

// 新增维修工程师
export function addEngineer_repair(data) {
  return request({
    url: '/business/engineer_repair',
    method: 'post',
    data: data
  })
}

// 批量新增维修工程师
export function addEngineer_repairBatch(data) {
  return request({
    url: '/business/engineer_repair/batch',
    method: 'post',
    data: data
  })
}

// 修改维修工程师
export function updateEngineer_repair(data) {
  return request({
    url: '/business/engineer_repair',
    method: 'put',
    data: data
  })
}

// 批量修改维修工程师
export function updateEngineer_repairBatch(data) {
  return request({
    url: '/business/engineer_repair/batch',
    method: 'put',
    data: data
  })
}

// 删除维修工程师
export function delEngineer_repair(id) {
  return request({
    url: '/business/engineer_repair/' + id,
    method: 'delete'
  })
}
