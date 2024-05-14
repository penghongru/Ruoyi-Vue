import request from '@/utils/request'

// 查询公司列表
export function listCompany(query) {
  return request({
    url: '/business/company/list',
    method: 'get',
    params: query
  })
}

// 查询公司详细
export function getCompany(companyId) {
  return request({
    url: '/business/company/' + companyId,
    method: 'get'
  })
}

// 新增公司
export function addCompany(data) {
  return request({
    url: '/business/company',
    method: 'post',
    data: data
  })
}

// 批量新增公司
export function addCompanyBatch(data) {
  return request({
    url: '/business/company/batch',
    method: 'post',
    data: data
  })
}

// 修改公司
export function updateCompany(data) {
  return request({
    url: '/business/company',
    method: 'put',
    data: data
  })
}

// 批量修改公司
export function updateCompanyBatch(data) {
  return request({
    url: '/business/company/batch',
    method: 'put',
    data: data
  })
}

// 删除公司
export function delCompany(companyId) {
  return request({
    url: '/business/company/' + companyId,
    method: 'delete'
  })
}

// 查询仓储库存列表
export function listInventory(query) {
  return request({
    url: '/business/company/stock/list',
    method: 'get',
    params: query
  })
}

// 查询公司收款信息列表
export function listReceive(query) {
  return request({
    url: '/business/company/receive/list',
    method: 'get',
    params: query
  })
}
