import request from '@/utils/request'

// 查询采购单详情列表
export function listForm_detail(query) {
  return request({
    url: '/purchase/form_detail/list',
    method: 'get',
    params: query
  })
}

// 查询采购单详情详细
export function getForm_detail(id) {
  return request({
    url: '/purchase/form_detail/' + id,
    method: 'get'
  })
}

// 新增采购单详情
export function addForm_detail(data) {
  return request({
    url: '/purchase/form_detail',
    method: 'post',
    data: data
  })
}

// 修改采购单详情
export function updateForm_detail(data) {
  return request({
    url: '/purchase/form_detail',
    method: 'put',
    data: data
  })
}

// 删除采购单详情
export function delForm_detail(id) {
  return request({
    url: '/purchase/form_detail/' + id,
    method: 'delete'
  })
}
