import request from '@/utils/request'

// 查询角色列表（多租户）
export function listRoleManage(query) {
  return request({
    url: '/business/roleManage/list',
    method: 'get',
    params: query
  })
}

// 查询角色详细（多租户）
export function getRoleManage(roleId) {
  return request({
    url: '/business/roleManage/' + roleId,
    method: 'get'
  })
}

// 新增角色（多租户）
export function addRoleManage(data) {
  return request({
    url: '/business/roleManage',
    method: 'post',
    data: data
  })
}

// 修改角色（多租户）
export function updateRoleManage(data) {
  return request({
    url: '/business/roleManage',
    method: 'put',
    data: data
  })
}

// 角色数据权限（多租户）
export function dataScopeRoleManage(data) {
  return request({
    url: '/business/roleManage/dataScope',
    method: 'put',
    data: data
  })
}

// 角色状态修改（多租户）
export function changeRoleManageStatus(roleId, status) {
  const data = {
    roleId,
    status
  }
  return request({
    url: '/business/roleManage/changeStatus',
    method: 'put',
    data: data
  })
}

// 删除角色（多租户）
export function delRoleManage(roleId) {
  return request({
    url: '/business/roleManage/' + roleId,
    method: 'delete'
  })
}

// 导出角色列表（多租户）
export function exportRoleManage(query) {
  return request({
    url: '/business/roleManage/export',
    method: 'post',
    params: query
  })
}

// 获取角色选择框列表（多租户）
export function optionselectRoleManage() {
  return request({
    url: '/business/roleManage/optionselect',
    method: 'get'
  })
}

// 查询角色已分配菜单权限（多租户）
export function roleManageMenuTreeselect(roleId) {
  return request({
    url: '/business/roleManage/menuTree/' + roleId,
    method: 'get'
  })
}

// 获取当前用户可分配的菜单权限树（多租户）
export function menuTreeselectRoleManage() {
  return request({
    url: '/business/roleManage/menuTree',
    method: 'get'
  })
}

// 获取当前用户信息（多租户）
export function getCurrentUserInfo() {
  return request({
    url: '/business/roleManage/currentUser',
    method: 'get'
  })
}

// 验证角色权限范围（多租户）
export function validateRolePermissions(menuIds) {
  return request({
    url: '/business/roleManage/validatePermissions',
    method: 'post',
    data: menuIds
  })
}

// 验证权限继承关系
export function validateInheritance(parentRoleId, childRoleId) {
  return request({
    url: '/business/roleManage/validateInheritance/' + parentRoleId + '/' + childRoleId,
    method: 'post'
  })
}

// 修复权限继承关系
export function fixInheritance(parentRoleId, childRoleId) {
  return request({
    url: '/business/roleManage/fixInheritance/' + parentRoleId + '/' + childRoleId,
    method: 'post'
  })
}

// 检查权限继承链
export function checkInheritanceChain(roleId) {
  return request({
    url: '/business/roleManage/checkInheritanceChain/' + roleId,
    method: 'get'
  })
}

// 获取角色的下级角色
export function getSubordinateRoles(roleId) {
  return request({
    url: '/business/roleManage/subordinateRoles/' + roleId,
    method: 'get'
  })
}

// 手动触发权限级联更新
export function cascadeUpdate(roleId) {
  return request({
    url: '/business/roleManage/cascadeUpdate/' + roleId,
    method: 'post'
  })
}

// 清除权限缓存
export function clearCache() {
  return request({
    url: '/business/roleManage/clearCache',
    method: 'post'
  })
}
