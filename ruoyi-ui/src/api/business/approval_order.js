import request from '@/utils/request'

// 查询审批单列表
export function listApproval_order(query) {
  return request({
    url: '/business/approval_order/list',
    method: 'get',
    params: query
  })
}

// 查询审批单详细
export function getApproval_order(id) {
  return request({
    url: '/business/approval_order/' + id,
    method: 'get'
  })
}

// 新增审批单
export function addApproval_order(data) {
  return request({
    url: '/business/approval_order',
    method: 'post',
    data: data
  })
}

// 批量新增审批单
export function addApproval_orderBatch(data) {
  return request({
    url: '/business/approval_order/batch',
    method: 'post',
    data: data
  })
}

// 修改审批单
export function updateApproval_order(data) {
  return request({
    url: '/business/approval_order',
    method: 'put',
    data: data
  })
}

// 批量修改审批单
export function updateApproval_orderBatch(data) {
  return request({
    url: '/business/approval_order/batch',
    method: 'put',
    data: data
  })
}

// 删除审批单
export function delApproval_order(id) {
  return request({
    url: '/business/approval_order/' + id,
    method: 'delete'
  })
}

// 审批通过
export function approveOrder(approvalOrderId) {
  return request({
    url: `/business/approval_order/agree/${approvalOrderId}`,
    method: 'post'
  })
}

// 审批驳回
export function rejectOrder(approvalOrderId) {
  return request({
    url: `/business/approval_order/reject/${approvalOrderId}`,
    method: 'post'
  })
}
