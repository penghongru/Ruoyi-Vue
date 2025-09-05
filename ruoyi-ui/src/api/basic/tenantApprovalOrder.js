import request from '@/utils/request'

// 查询租户审批单列表
export function listTenantApprovalOrder(query) {
  return request({
    url: '/basic/tenant_approval_order/list',
    method: 'get',
    params: query
  })
}

// 查询租户审批单详细
export function getTenantApprovalOrder(id) {
  return request({
    url: '/basic/tenant_approval_order/' + id,
    method: 'get'
  })
}

// 新增租户审批单
export function addTenantApprovalOrder(data) {
  return request({
    url: '/basic/tenant_approval_order',
    method: 'post',
    data: data
  })
}

// 修改租户审批单
export function updateTenantApprovalOrder(data) {
  return request({
    url: '/basic/tenant_approval_order',
    method: 'put',
    data: data
  })
}

// 删除租户审批单
export function delTenantApprovalOrder(id) {
  return request({
    url: '/basic/tenant_approval_order/' + id,
    method: 'delete'
  })
}

// 查询当前用户待审批的租户审批单列表
export function listPendingTenantApprovalOrder() {
  return request({
    url: '/basic/tenant_approval_order/pending',
    method: 'get'
  })
}

// 查询租户审批单流程列表
export function getTenantApprovalOrderProcess(approvalOrderId) {
  return request({
    url: '/basic/tenant_approval_order/process/' + approvalOrderId,
    method: 'get'
  })
}

// 根据审批类型和数据ID查询审批单
export function getTenantApprovalOrderByTypeAndDataId(approvalType, beApprovalId) {
  return request({
    url: '/basic/tenant_approval_order/type/' + approvalType + '/data/' + beApprovalId,
    method: 'get'
  })
}

// 创建审批单
export function createTenantApprovalOrder(data) {
  return request({
    url: '/basic/tenant_approval_order/create',
    method: 'post',
    data: data
  })
}

// 根据审批类型获取可审批的数据列表
export function getApprovalDataList(query) {
  return request({
    url: '/basic/tenant_approval_order/approvalData',
    method: 'get',
    params: query
  })
}

// 审批通过
export function agreeTenantApprovalOrder(approvalOrderId) {
  return request({
    url: '/basic/tenant_approval_order/agree/' + approvalOrderId,
    method: 'post'
  })
}

// 审批驳回
export function rejectTenantApprovalOrder(approvalOrderId) {
  return request({
    url: '/basic/tenant_approval_order/reject/' + approvalOrderId,
    method: 'post'
  })
}

// 审批通过（带意见）
export function agreeTenantApprovalOrderWithOpinion(approvalOrderId, opinion) {
  return request({
    url: '/basic/tenant_approval_order/agree/' + approvalOrderId + '/opinion',
    method: 'post',
    params: { opinion: opinion }
  })
}

// 审批驳回（带意见）
export function rejectTenantApprovalOrderWithOpinion(approvalOrderId, opinion) {
  return request({
    url: '/basic/tenant_approval_order/reject/' + approvalOrderId + '/opinion',
    method: 'post',
    params: { opinion: opinion }
  })
}

// 生成租户审批单编号
export function generateTenantApprovalOrderCode() {
  return request({
    url: '/basic/tenant_approval_order/generateCode',
    method: 'get'
  })
}

// 导出租户审批单
export function exportTenantApprovalOrder(query) {
  return request({
    url: '/basic/tenant_approval_order/export',
    method: 'post',
    params: query
  })
}
