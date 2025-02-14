import request from '@/utils/request'

// 查询售后工程师列表
export function listAfter_sale(query) {
  return request({
    url: '/business/after_sale/list',
    method: 'get',
    params: query
  })
}

// 查询售后工程师详细
export function getAfter_sale(id) {
  return request({
    url: '/business/after_sale/' + id,
    method: 'get'
  })
}

// 新增售后工程师
export function addAfter_sale(data) {
  return request({
    url: '/business/after_sale',
    method: 'post',
    data: data
  })
}

// 批量新增售后工程师
export function addAfter_saleBatch(data) {
  return request({
    url: '/business/after_sale/batch',
    method: 'post',
    data: data
  })
}

// 修改售后工程师
export function updateAfter_sale(data) {
  return request({
    url: '/business/after_sale',
    method: 'put',
    data: data
  })
}

// 批量修改售后工程师
export function updateAfter_saleBatch(data) {
  return request({
    url: '/business/after_sale/batch',
    method: 'put',
    data: data
  })
}

// 删除售后工程师
export function delAfter_sale(id) {
  return request({
    url: '/business/after_sale/' + id,
    method: 'delete'
  })
}
