import request from '@/utils/request'

// 查询代理商列表
export function listAgent(query) {
  return request({
    url: '/business/agent/list',
    method: 'get',
    params: query
  })
}

// 查询代理商详细
export function getAgent(id) {
  return request({
    url: '/business/agent/' + id,
    method: 'get'
  })
}

// 新增代理商
export function addAgent(data) {
  return request({
    url: '/business/agent',
    method: 'post',
    data: data
  })
}

// 批量新增代理商
export function addAgentBatch(data) {
  return request({
    url: '/business/agent/batch',
    method: 'post',
    data: data
  })
}

// 修改代理商
export function updateAgent(data) {
  return request({
    url: '/business/agent',
    method: 'put',
    data: data
  })
}

// 批量修改代理商
export function updateAgentBatch(data) {
  return request({
    url: '/business/agent/batch',
    method: 'put',
    data: data
  })
}

// 删除代理商
export function delAgent(id) {
  return request({
    url: '/business/agent/' + id,
    method: 'delete'
  })
}

// 同步销售人员到下级数据
export function syncSales(id) {
  return request({
    url: '/business/agent/syncSales/' + id,
    method: 'put'
  })
}
