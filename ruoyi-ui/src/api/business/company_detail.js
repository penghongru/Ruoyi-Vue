import request from '@/utils/request'

// 查询公司明细列表
export function listCompany_detail(query) {
  return request({
    url: '/business/company_detail/list',
    method: 'get',
    params: query
  })
}

// 查询公司明细详细
export function getCompany_detail(storageId) {
  return request({
    url: '/business/company_detail/' + storageId,
    method: 'get'
  })
}

// 新增公司明细
export function addCompany_detail(data) {
  return request({
    url: '/business/company_detail',
    method: 'post',
    data: data
  })
}

// 批量新增公司明细
export function addCompany_detailBatch(data) {
  return request({
    url: '/business/company_detail/batch',
    method: 'post',
    data: data
  })
}

// 修改公司明细
export function updateCompany_detail(data) {
  return request({
    url: '/business/company_detail',
    method: 'put',
    data: data
  })
}

// 批量修改公司明细
export function updateCompany_detailBatch(data) {
  return request({
    url: '/business/company_detail/batch',
    method: 'put',
    data: data
  })
}

// 删除公司明细
export function delCompany_detail(storageId) {
  return request({
    url: '/business/company_detail/' + storageId,
    method: 'delete'
  })
}
