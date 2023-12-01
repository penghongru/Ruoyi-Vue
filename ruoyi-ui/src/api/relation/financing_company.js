import request from '@/utils/request'

// 查询融资公司列表
export function listFinancing_company(query) {
  return request({
    url: '/relation/financing_company/list',
    method: 'get',
    params: query
  })
}

// 查询融资公司详细
export function getFinancing_company(id) {
  return request({
    url: '/relation/financing_company/' + id,
    method: 'get'
  })
}

// 新增融资公司
export function addFinancing_company(data) {
  return request({
    url: '/relation/financing_company',
    method: 'post',
    data: data
  })
}

// 修改融资公司
export function updateFinancing_company(data) {
  return request({
    url: '/relation/financing_company',
    method: 'put',
    data: data
  })
}

// 删除融资公司
export function delFinancing_company(id) {
  return request({
    url: '/relation/financing_company/' + id,
    method: 'delete'
  })
}
