import request from '@/utils/request'

// 查询物料配置列表
export function listMaterial_config(query) {
  return request({
    url: '/basic/material_config/list',
    method: 'get',
    params: query
  })
}

// 查询物料配置详细
export function getMaterial_config(id) {
  return request({
    url: '/basic/material_config/' + id,
    method: 'get'
  })
}

// 新增物料配置
export function addMaterial_config(data) {
  return request({
    url: '/basic/material_config',
    method: 'post',
    data: data
  })
}

// 批量新增物料配置
export function addMaterial_configBatch(data) {
  return request({
    url: '/basic/material_config/batch',
    method: 'post',
    data: data
  })
}

// 修改物料配置
export function updateMaterial_config(data) {
  return request({
    url: '/basic/material_config',
    method: 'put',
    data: data
  })
}

// 批量修改物料配置
export function updateMaterial_configBatch(data) {
  return request({
    url: '/basic/material_config/batch',
    method: 'put',
    data: data
  })
}

// 删除物料配置
export function delMaterial_config(id) {
  return request({
    url: '/basic/material_config/' + id,
    method: 'delete'
  })
}
