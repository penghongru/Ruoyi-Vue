import request from '@/utils/request'

// 查询产品报警列表
export function listProduct_alarm(query) {
  return request({
    url: '/business/product_alarm/list',
    method: 'get',
    params: query
  })
}

// 查询产品报警详细
export function getProduct_alarm(id) {
  return request({
    url: '/business/product_alarm/' + id,
    method: 'get'
  })
}

// 新增产品报警
export function addProduct_alarm(data) {
  return request({
    url: '/business/product_alarm',
    method: 'post',
    data: data
  })
}

// 批量新增产品报警
export function addProduct_alarmBatch(data) {
  return request({
    url: '/business/product_alarm/batch',
    method: 'post',
    data: data
  })
}

// 修改产品报警
export function updateProduct_alarm(data) {
  return request({
    url: '/business/product_alarm',
    method: 'put',
    data: data
  })
}

// 批量修改产品报警
export function updateProduct_alarmBatch(data) {
  return request({
    url: '/business/product_alarm/batch',
    method: 'put',
    data: data
  })
}

// 删除产品报警
export function delProduct_alarm(id) {
  return request({
    url: '/business/product_alarm/' + id,
    method: 'delete'
  })
}
