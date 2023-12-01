import request from '@/utils/request'

// 查询采购单列表
export function listForm(query) {
  return request({
    url: '/purchase/form/list',
    method: 'get',
    params: query
  })
}

// 查询采购单详细
export function getForm(id) {
  return request({
    url: '/purchase/form/' + id,
    method: 'get'
  })
}

// 新增采购单
export function addForm(data) {
  return request({
    url: '/purchase/form',
    method: 'post',
    data: data
  })
}

// 修改采购单
export function updateForm(data) {
  return request({
    url: '/purchase/form',
    method: 'put',
    data: data
  })
}

// 删除采购单
export function delForm(id) {
  return request({
    url: '/purchase/form/' + id,
    method: 'delete'
  })
}
