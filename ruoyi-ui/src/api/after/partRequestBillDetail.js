import request from '@/utils/request'

// 查询配件申请单明细列表
export function listPartRequestBillDetail(query) {
  return request({
    url: '/after/part_request_bill_detail/list',
    method: 'get',
    params: query
  })
}

// 根据配件申请单ID查询明细列表
export function listByPartRequestBillId(partRequestBillId) {
  return request({
    url: '/after/part_request_bill_detail/list/' + partRequestBillId,
    method: 'get'
  })
}

// 查询配件申请单明细详细
export function getPartRequestBillDetail(id) {
  return request({
    url: '/after/part_request_bill_detail/' + id,
    method: 'get'
  })
}

// 新增配件申请单明细
export function addPartRequestBillDetail(data) {
  return request({
    url: '/after/part_request_bill_detail',
    method: 'post',
    data: data
  })
}

// 批量新增配件申请单明细
export function addPartRequestBillDetailBatch(data) {
  return request({
    url: '/after/part_request_bill_detail/batch',
    method: 'post',
    data: data
  })
}

// 修改配件申请单明细
export function updatePartRequestBillDetail(data) {
  return request({
    url: '/after/part_request_bill_detail',
    method: 'put',
    data: data
  })
}

// 批量修改配件申请单明细
export function updatePartRequestBillDetailBatch(data) {
  return request({
    url: '/after/part_request_bill_detail/batch',
    method: 'put',
    data: data
  })
}

// 删除配件申请单明细
export function delPartRequestBillDetail(ids) {
  return request({
    url: '/after/part_request_bill_detail/' + ids,
    method: 'delete'
  })
}

// 根据配件申请单ID删除所有明细
export function delByPartRequestBillId(partRequestBillId) {
  return request({
    url: '/after/part_request_bill_detail/by-bill/' + partRequestBillId,
    method: 'delete'
  })
}

// ==================== 产品配件选择相关接口 ====================

// 根据设备ID获取可选产品配件列表
export function getAvailablePartsByDeviceId(deviceId) {
  return request({
    url: '/after/part_request_bill_detail/available-parts/' + deviceId,
    method: 'get'
  })
}

