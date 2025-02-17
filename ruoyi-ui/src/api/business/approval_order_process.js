import request from '@/utils/request'

// 查询审批单流程列表
export function listApproval_order_process(query) {
  return request({
    url: '/business/approval_order_process/list',
    method: 'get',
    params: query
  })
}

// 查询审批单流程详细
export function getApproval_order_process(id) {
  return request({
    url: '/business/approval_order_process/' + id,
    method: 'get'
  })
}

// 新增审批单流程
export function addApproval_order_process(data) {
  return request({
    url: '/business/approval_order_process',
    method: 'post',
    data: data
  })
}

// 批量新增审批单流程
export function addApproval_order_processBatch(data) {
  return request({
    url: '/business/approval_order_process/batch',
    method: 'post',
    data: data
  })
}

// 修改审批单流程
export function updateApproval_order_process(data) {
  return request({
    url: '/business/approval_order_process',
    method: 'put',
    data: data
  })
}

// 批量修改审批单流程
export function updateApproval_order_processBatch(data) {
  return request({
    url: '/business/approval_order_process/batch',
    method: 'put',
    data: data
  })
}

// 删除审批单流程
export function delApproval_order_process(id) {
  return request({
    url: '/business/approval_order_process/' + id,
    method: 'delete'
  })
}
