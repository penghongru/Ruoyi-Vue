import request from '@/utils/request'

// 查询审批配置列表
export function listApproval(query) {
  return request({
    url: '/business/approval/list',
    method: 'get',
    params: query
  })
}

// 查询审批配置详细
export function getApproval(id) {
  return request({
    url: '/business/approval/' + id,
    method: 'get'
  })
}

// 新增审批配置
export function addApproval(data) {
  return request({
    url: '/business/approval',
    method: 'post',
    data: data
  })
}

// 批量新增审批配置
export function addApprovalBatch(data) {
  return request({
    url: '/business/approval/batch',
    method: 'post',
    data: data
  })
}

// 修改审批配置
export function updateApproval(data) {
  return request({
    url: '/business/approval',
    method: 'put',
    data: data
  })
}

// 批量修改审批配置
export function updateApprovalBatch(data) {
  return request({
    url: '/business/approval/batch',
    method: 'put',
    data: data
  })
}

// 删除审批配置
export function delApproval(id) {
  return request({
    url: '/business/approval/' + id,
    method: 'delete'
  })
}

// 更新审批配置状态
export function updateApprovalStatus(id, status) {
  return request({
    url: `/business/approval/status/${id}/${status}`,
    method: 'put'
  })
}
