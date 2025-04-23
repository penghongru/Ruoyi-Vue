import request from '@/utils/request'

// 查询物料损耗列表
export function listMaterial_cost_record(query) {
  return request({
    url: '/basic/material_cost_record/list',
    method: 'get',
    params: query
  })
}

// 查询物料损耗详细
export function getMaterial_cost_record(id) {
  return request({
    url: '/basic/material_cost_record/' + id,
    method: 'get'
  })
}

// 新增物料损耗
export function addMaterial_cost_record(data) {
  return request({
    url: '/basic/material_cost_record',
    method: 'post',
    data: data
  })
}

// 批量新增物料损耗
export function addMaterial_cost_recordBatch(data) {
  return request({
    url: '/basic/material_cost_record/batch',
    method: 'post',
    data: data
  })
}

// 修改物料损耗
export function updateMaterial_cost_record(data) {
  return request({
    url: '/basic/material_cost_record',
    method: 'put',
    data: data
  })
}

// 批量修改物料损耗
export function updateMaterial_cost_recordBatch(data) {
  return request({
    url: '/basic/material_cost_record/batch',
    method: 'put',
    data: data
  })
}

// 删除物料损耗
export function delMaterial_cost_record(id) {
  return request({
    url: '/basic/material_cost_record/' + id,
    method: 'delete'
  })
}
