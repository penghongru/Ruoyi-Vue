import request from '@/utils/request'

// 查询审批配置步骤列表
export function listApproval_step(query) {
  return request({
    url: '/business/approval_step/list',
    method: 'get',
    params: query
  })
}

// 查询审批配置步骤详细
export function getApproval_step(id) {
  return request({
    url: '/business/approval_step/' + id,
    method: 'get'
  })
}

// 新增审批配置步骤
export function addApproval_step(data) {
  return request({
    url: '/business/approval_step',
    method: 'post',
    data: data
  })
}

// 批量新增审批配置步骤
export function addApproval_stepBatch(data) {
  return request({
    url: '/business/approval_step/batch',
    method: 'post',
    data: data
  })
}

// 修改审批配置步骤
export function updateApproval_step(data) {
  return request({
    url: '/business/approval_step',
    method: 'put',
    data: data
  })
}

// 批量修改审批配置步骤
export function updateApproval_stepBatch(data) {
  return request({
    url: '/business/approval_step/batch',
    method: 'put',
    data: data
  })
}

// 删除审批配置步骤
export function delApproval_step(id) {
  return request({
    url: '/business/approval_step/' + id,
    method: 'delete'
  })
}
