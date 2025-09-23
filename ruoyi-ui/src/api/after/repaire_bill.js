import request from '@/utils/request'

// 查询维修单列表
export function listRepaire_bill(query) {
  return request({
    url: '/after/repaire_bill/list',
    method: 'get',
    params: query
  })
}

// 查询维修单详细
export function getRepaire_bill(id) {
  return request({
    url: '/after/repaire_bill/' + id,
    method: 'get'
  })
}

// 新增维修单
export function addRepaire_bill(data) {
  return request({
    url: '/after/repaire_bill',
    method: 'post',
    data: data
  })
}

// 批量新增维修单
export function addRepaire_billBatch(data) {
  return request({
    url: '/after/repaire_bill/batch',
    method: 'post',
    data: data
  })
}

// 修改维修单
export function updateRepaire_bill(data) {
  return request({
    url: '/after/repaire_bill',
    method: 'put',
    data: data
  })
}

// 批量修改维修单
export function updateRepaire_billBatch(data) {
  return request({
    url: '/after/repaire_bill/batch',
    method: 'put',
    data: data
  })
}

// 删除维修单
export function delRepaire_bill(id) {
  return request({
    url: '/after/repaire_bill/' + id,
    method: 'delete'
  })
}

// ==================== 派工单数据接口 ====================

// 生成派工单数据
export function generateDispatchOrderData(repairBillId) {
  return request({
    url: '/after/repaire_bill/dispatch-order/' + repairBillId,
    method: 'get'
  })
}

// 验证维修单是否可生成派工单
export function validateForDispatch(repairBillId) {
  return request({
    url: '/after/repaire_bill/validate-dispatch/' + repairBillId,
    method: 'get'
  })
}

// 根据维修单编号生成派工单数据
export function generateDispatchOrderDataByCode(repairBillCode) {
  return request({
    url: '/after/repaire_bill/dispatch-order-by-code',
    method: 'get',
    params: { repairBillCode: repairBillCode }
  })
}

// POST /{id}/dispatch - 维修单派工
export function dispatchRepaire_bill(id, data) {
  return request({
    url: '/after/repaire_bill/' + id + '/dispatch',
    method: 'post',
    params: data
  })
}

// ==================== 维修单状态流转日志接口 ====================

// 获取维修单状态流转日志列表
export function getRepairBillStatusLogs(repairBillId) {
  return request({
    url: '/after/repaire_bill/' + repairBillId + '/status-logs',
    method: 'get'
  })
}
