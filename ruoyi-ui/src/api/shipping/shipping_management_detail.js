import request from '@/utils/request'

// 检查出货管理明细编码是否重复
export function checkShipping_management_detailCodeUnique(code) {
  return request({
    url: '/shipping/shipping_management_detail/code/check/' + code,
    method: 'get'
  })
}

// 查询出货管理明细列表
export function listShipping_management_detail(query) {
  return request({
    url: '/shipping/shipping_management_detail/list',
    method: 'get',
    params: query
  })
}

// 查询出货管理明细列表 - 包含子表数据
export function listShipping_management_detailWrapper(query) {
  return request({
    url: '/shipping/shipping_management_detail/list/wrapper',
    method: 'get',
    params: query
  })
}

// 查询出货管理明细详细
export function getShipping_management_detail(id) {
  return request({
    url: '/shipping/shipping_management_detail/' + id,
    method: 'get'
  })
}

// 新增出货管理明细
export function addShipping_management_detail(data) {
  return request({
    url: '/shipping/shipping_management_detail',
    method: 'post',
    data: data
  })
}

// 批量新增出货管理明细
export function addShipping_management_detailBatch(data) {
  return request({
    url: '/shipping/shipping_management_detail/batch',
    method: 'post',
    data: data
  })
}

// 修改出货管理明细
export function updateShipping_management_detail(data) {
  return request({
    url: '/shipping/shipping_management_detail',
    method: 'put',
    data: data
  })
}

// 修改出货管理明细 - 不包含子表
export function updateShipping_management_detailOrigin(data) {
  return request({
    url: '/shipping/shipping_management_detail/origin',
    method: 'put',
    data: data
  })
}

// 批量修改出货管理明细
export function updateShipping_management_detailBatch(data) {
  return request({
    url: '/shipping/shipping_management_detail/batch',
    method: 'put',
    data: data
  })
}

// 删除出货管理明细 - (逻辑删除)
export function delShipping_management_detail(id) {
  return request({
    url: '/shipping/shipping_management_detail/' + id,
    method: 'delete'
  })
}

// 删除出货管理明细 - (物理删除)
export function delShipping_management_detailReal(id) {
  return request({
    url: '/shipping/shipping_management_detail/real/' + id,
    method: 'delete'
  })
}
