import request from '@/utils/request'

// 检查出货管理编码是否重复
export function checkShipping_managementCodeUnique(code) {
  return request({
    url: '/shipping/shipping_management/code/check/' + code,
    method: 'get'
  })
}

// 查询出货管理列表
export function listShipping_management(query) {
  return request({
    url: '/shipping/shipping_management/list',
    method: 'get',
    params: query
  })
}

// 查询出货管理列表 - 包含子表数据
export function listShipping_managementWrapper(query) {
  return request({
    url: '/shipping/shipping_management/list/wrapper',
    method: 'get',
    params: query
  })
}

// 查询出货管理详细
export function getShipping_management(id) {
  return request({
    url: '/shipping/shipping_management/' + id,
    method: 'get'
  })
}

// 新增出货管理
export function addShipping_management(data) {
  return request({
    url: '/shipping/shipping_management',
    method: 'post',
    data: data
  })
}

// 批量新增出货管理
export function addShipping_managementBatch(data) {
  return request({
    url: '/shipping/shipping_management/batch',
    method: 'post',
    data: data
  })
}

// 修改出货管理
export function updateShipping_management(data) {
  return request({
    url: '/shipping/shipping_management',
    method: 'put',
    data: data
  })
}

// 修改出货管理 - 不包含子表
export function updateShipping_managementOrigin(data) {
  return request({
    url: '/shipping/shipping_management/origin',
    method: 'put',
    data: data
  })
}

// 批量修改出货管理
export function updateShipping_managementBatch(data) {
  return request({
    url: '/shipping/shipping_management/batch',
    method: 'put',
    data: data
  })
}

// 删除出货管理 - (逻辑删除)
export function delShipping_management(id) {
  return request({
    url: '/shipping/shipping_management/' + id,
    method: 'delete'
  })
}

// 删除出货管理 - (物理删除)
export function delShipping_managementReal(id) {
  return request({
    url: '/shipping/shipping_management/real/' + id,
    method: 'delete'
  })
}
