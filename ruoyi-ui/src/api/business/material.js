import request from '@/utils/request'

// 查询组态素材管理列表
export function listMaterial(query) {
  return request({
    url: '/business/material/list',
    method: 'get',
    params: query
  })
}

// 查询组态素材管理详细
export function getMaterial(id) {
  return request({
    url: '/business/material/' + id,
    method: 'get'
  })
}

// 新增组态素材管理
export function addMaterial(data) {
  return request({
    url: '/business/material',
    method: 'post',
    data: data
  })
}

// 批量新增组态素材管理
export function addMaterialBatch(data) {
  return request({
    url: '/business/material/batch',
    method: 'post',
    data: data
  })
}

// 修改组态素材管理
export function updateMaterial(data) {
  return request({
    url: '/business/material',
    method: 'put',
    data: data
  })
}

// 批量修改组态素材管理
export function updateMaterialBatch(data) {
  return request({
    url: '/business/material/batch',
    method: 'put',
    data: data
  })
}

// 删除组态素材管理
export function delMaterial(id) {
  return request({
    url: '/business/material/' + id,
    method: 'delete'
  })
}
