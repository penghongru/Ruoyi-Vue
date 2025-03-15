import request from '@/utils/request'

// 检查材料清单编码是否重复
export function checkMaterial_listCodeUnique(code) {
  return request({
    url: '/stock/material_list/code/check/' + code,
    method: 'get'
  })
}

// 查询材料清单列表
export function listMaterial_list(query) {
  return request({
    url: '/stock/material_list/list',
    method: 'get',
    params: query
  })
}

// 查询材料清单列表 - 包含子表数据
export function listMaterial_listWrapper(query) {
  return request({
    url: '/stock/material_list/list/wrapper',
    method: 'get',
    params: query
  })
}

// 查询材料清单详细
export function getMaterial_list(id) {
  return request({
    url: '/stock/material_list/' + id,
    method: 'get'
  })
}

// 新增材料清单
export function addMaterial_list(data) {
  return request({
    url: '/stock/material_list',
    method: 'post',
    data: data
  })
}

// 批量新增材料清单
export function addMaterial_listBatch(data) {
  return request({
    url: '/stock/material_list/batch',
    method: 'post',
    data: data
  })
}

// 修改材料清单
export function updateMaterial_list(data) {
  return request({
    url: '/stock/material_list',
    method: 'put',
    data: data
  })
}

// 修改材料清单 - 不包含子表
export function updateMaterial_listOrigin(data) {
  return request({
    url: '/stock/material_list/origin',
    method: 'put',
    data: data
  })
}

// 批量修改材料清单
export function updateMaterial_listBatch(data) {
  return request({
    url: '/stock/material_list/batch',
    method: 'put',
    data: data
  })
}

// 删除材料清单 - (逻辑删除)
export function delMaterial_list(id) {
  return request({
    url: '/stock/material_list/' + id,
    method: 'delete'
  })
}

// 删除材料清单 - (物理删除)
export function delMaterial_listReal(id) {
  return request({
    url: '/stock/material_list/real/' + id,
    method: 'delete'
  })
}
