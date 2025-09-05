import request from '@/utils/request'

// 查询基础数据模块审批配置列表
export function listModuleApprovalConfig(query) {
  return request({
    url: '/basic/module_approval_config/list',
    method: 'get',
    params: query
  })
}

// 查询基础数据模块审批配置详细
export function getModuleApprovalConfig(id) {
  return request({
    url: '/basic/module_approval_config/' + id,
    method: 'get'
  })
}

// 新增基础数据模块审批配置
export function addModuleApprovalConfig(data) {
  return request({
    url: '/basic/module_approval_config',
    method: 'post',
    data: data
  })
}

// 修改基础数据模块审批配置
export function updateModuleApprovalConfig(data) {
  return request({
    url: '/basic/module_approval_config',
    method: 'put',
    data: data
  })
}

// 删除基础数据模块审批配置
export function delModuleApprovalConfig(id) {
  return request({
    url: '/basic/module_approval_config/' + id,
    method: 'delete'
  })
}

// 获取当前租户的所有模块配置
export function getCurrentTenantConfigs() {
  return request({
    url: '/basic/module_approval_config/current',
    method: 'get'
  })
}

// 批量保存或更新配置
export function batchSaveConfigs(data) {
  return request({
    url: '/basic/module_approval_config/batch',
    method: 'post',
    data: data
  })
}

// 根据模块类型获取审批配置ID
export function getApprovalIdByModule(moduleType) {
  return request({
    url: '/basic/module_approval_config/approval/' + moduleType,
    method: 'get'
  })
}
