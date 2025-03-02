import request from '@/utils/request'

// 查询仓库协议列表
export function listStorehouse_contract(query) {
  return request({
    url: '/business/storehouse_contract/list',
    method: 'get',
    params: query
  })
}

// 查询仓库协议详细
export function getStorehouse_contract(id) {
  return request({
    url: '/business/storehouse_contract/' + id,
    method: 'get'
  })
}

// 新增仓库协议
export function addStorehouse_contract(data) {
  return request({
    url: '/business/storehouse_contract',
    method: 'post',
    data: data
  })
}

// 批量新增仓库协议
export function addStorehouse_contractBatch(data) {
  return request({
    url: '/business/storehouse_contract/batch',
    method: 'post',
    data: data
  })
}

// 修改仓库协议
export function updateStorehouse_contract(data) {
  return request({
    url: '/business/storehouse_contract',
    method: 'put',
    data: data
  })
}

// 批量修改仓库协议
export function updateStorehouse_contractBatch(data) {
  return request({
    url: '/business/storehouse_contract/batch',
    method: 'put',
    data: data
  })
}

// 删除仓库协议
export function delStorehouse_contract(id) {
  return request({
    url: '/business/storehouse_contract/' + id,
    method: 'delete'
  })
}
