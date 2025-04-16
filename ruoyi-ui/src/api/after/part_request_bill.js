import request from '@/utils/request'

// 查询配件申请列表
export function listPart_request_bill(query) {
  return request({
    url: '/after/part_request_bill/list',
    method: 'get',
    params: query
  })
}

// 查询配件申请详细
export function getPart_request_bill(id) {
  return request({
    url: '/after/part_request_bill/' + id,
    method: 'get'
  })
}

// 新增配件申请
export function addPart_request_bill(data) {
  return request({
    url: '/after/part_request_bill',
    method: 'post',
    data: data
  })
}

// 批量新增配件申请
export function addPart_request_billBatch(data) {
  return request({
    url: '/after/part_request_bill/batch',
    method: 'post',
    data: data
  })
}

// 修改配件申请
export function updatePart_request_bill(data) {
  return request({
    url: '/after/part_request_bill',
    method: 'put',
    data: data
  })
}

// 批量修改配件申请
export function updatePart_request_billBatch(data) {
  return request({
    url: '/after/part_request_bill/batch',
    method: 'put',
    data: data
  })
}

// 删除配件申请
export function delPart_request_bill(id) {
  return request({
    url: '/after/part_request_bill/' + id,
    method: 'delete'
  })
}
