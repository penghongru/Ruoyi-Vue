import request from '@/utils/request'

// 查询公司附件关联列表
export function listRel_company_appendix(query) {
  return request({
    url: '/basic/rel_company_appendix/list',
    method: 'get',
    params: query
  })
}

// 查询公司附件关联详细
export function getRel_company_appendix(companyId) {
  return request({
    url: '/basic/rel_company_appendix/' + companyId,
    method: 'get'
  })
}

// 新增公司附件关联
export function addRel_company_appendix(data) {
  return request({
    url: '/basic/rel_company_appendix',
    method: 'post',
    data: data
  })
}

// 修改公司附件关联
export function updateRel_company_appendix(data) {
  return request({
    url: '/basic/rel_company_appendix',
    method: 'put',
    data: data
  })
}

// 删除公司附件关联
export function delRel_company_appendix(companyId) {
  return request({
    url: '/basic/rel_company_appendix/' + companyId,
    method: 'delete'
  })
}
