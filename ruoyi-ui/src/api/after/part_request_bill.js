import request from '@/utils/request'

// 查询配件申请列表
export function listPart_request_bill(query) {
  return request({
    url: '/after/part_request_bill/list',
    method: 'get',
    params: query
  })
}

// 查询配件申请详细
export function getPart_request_bill(id) {
  return request({
    url: '/after/part_request_bill/' + id,
    method: 'get'
  })
}

// 新增配件申请
export function addPart_request_bill(data) {
  return request({
    url: '/after/part_request_bill',
    method: 'post',
    data: data
  })
}

// 批量新增配件申请
export function addPart_request_billBatch(data) {
  return request({
    url: '/after/part_request_bill/batch',
    method: 'post',
    data: data
  })
}

// 修改配件申请
export function updatePart_request_bill(data) {
  return request({
    url: '/after/part_request_bill',
    method: 'put',
    data: data
  })
}

// 批量修改配件申请
export function updatePart_request_billBatch(data) {
  return request({
    url: '/after/part_request_bill/batch',
    method: 'put',
    data: data
  })
}

// 删除配件申请
export function delPart_request_bill(id) {
  return request({
    url: '/after/part_request_bill/' + id,
    method: 'delete'
  })
}

// ==================== 配件申请单审批流程接口 ====================

// 销售审核
export function salesReview(data) {
  return request({
    url: '/after/part_request_bill/sales-review',
    method: 'post',
    params: data
  })
}

// 客服审核
export function serviceReview(partRequestBillId, approved, opinion, partDetails) {
  return request({
    url: '/after/part_request_bill/service-review',
    method: 'post',
    params: {
      partRequestBillId: partRequestBillId,
      approved: approved,
      opinion: opinion
    },
    data: partDetails
  })
}

// 财务审核
export function financeReview(data) {
  return request({
    url: '/after/part_request_bill/finance-review',
    method: 'post',
    params: data
  })
}

// 配件出库
export function warehouseOut(data) {
  return request({
    url: '/after/part_request_bill/warehouse-out',
    method: 'post',
    params: data
  })
}

// 驳回申请
export function rejectApplication(data) {
  return request({
    url: '/after/part_request_bill/reject',
    method: 'post',
    params: data
  })
}

// 获取配件申请单详情（包含明细和流转日志）
export function getPartRequestBillDetail(partRequestBillId) {
  return request({
    url: '/after/part_request_bill/detail/' + partRequestBillId,
    method: 'get'
  })
}

// 获取配件申请单流转日志
export function getStatusLogs(partRequestBillId) {
  return request({
    url: '/after/part_request_bill/status-logs/' + partRequestBillId,
    method: 'get'
  })
}

// 检查是否需要财务审核
export function needFinanceReview(totalAmount) {
  return request({
    url: '/after/part_request_bill/need-finance-review',
    method: 'get',
    params: { totalAmount: totalAmount }
  })
}

// ==================== 配件申请单数据接口 ====================

// 生成配件申请单数据
export function generatePartRequestOrderData(id) {
  return request({
    url: '/after/part_request_bill/part-request-order/' + id,
    method: 'get'
  })
}

// 根据编号生成配件申请单数据
export function generatePartRequestOrderDataByCode(code) {
  return request({
    url: '/after/part_request_bill/part-request-order-by-code',
    method: 'get',
    params: { code: code }
  })
}

// 验证配件申请单是否可生成配件申请单
export function validatePartRequestOrder(id) {
  return request({
    url: '/after/part_request_bill/validate-part-request-order/' + id,
    method: 'get'
  })
}
