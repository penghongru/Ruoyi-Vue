import request from '@/utils/request'

// 查询租户审批配置列表
export function listTenantApproval(query) {
  return request({
    url: '/basic/tenant_approval/list',
    method: 'get',
    params: query
  })
}

// 查询租户审批配置详细
export function getTenantApproval(id) {
  return request({
    url: '/basic/tenant_approval/' + id,
    method: 'get'
  })
}

// 新增租户审批配置
export function addTenantApproval(data) {
  return request({
    url: '/basic/tenant_approval',
    method: 'post',
    data: data
  })
}

// 修改租户审批配置
export function updateTenantApproval(data) {
  return request({
    url: '/basic/tenant_approval',
    method: 'put',
    data: data
  })
}

// 删除租户审批配置
export function delTenantApproval(id) {
  return request({
    url: '/basic/tenant_approval/' + id,
    method: 'delete'
  })
}

// 更新租户审批配置状态
export function updateTenantApprovalStatus(id, status) {
  return request({
    url: '/basic/tenant_approval/status/' + id + '/' + status,
    method: 'put'
  })
}

// 根据租户信息查询审批配置列表
export function getTenantApprovalByTenant(customerId, agentId) {
  return request({
    url: '/basic/tenant_approval/tenant/' + customerId + '/' + agentId,
    method: 'get'
  })
}

// 批量导出租户审批配置（JSON格式）
export function exportTenantApprovalJson(ids) {
  return request({
    url: '/basic/tenant_approval/json/export',
    method: 'post',
    data: ids
  })
}

// 批量导入租户审批配置（JSON格式）
export function importTenantApprovalJson(data) {
  return request({
    url: '/basic/tenant_approval/json/import',
    method: 'post',
    data: data
  })
}

// 生成租户审批配置编号
export function generateTenantApprovalCode() {
  return request({
    url: '/basic/tenant_approval/generateCode',
    method: 'get'
  })
}

// 导出租户审批配置
export function exportTenantApproval(query) {
  return request({
    url: '/basic/tenant_approval/export',
    method: 'post',
    params: query
  })
}

// 获取租户用户列表
export function getTenantUserList() {
  return request({
    url: '/basic/tenant_approval/tenantUsers',
    method: 'get'
  })
}
