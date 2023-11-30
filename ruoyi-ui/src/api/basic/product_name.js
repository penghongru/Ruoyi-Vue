import request from '@/utils/request'

// 查询品名列表
export function listProduct_name(query) {
  return request({
    url: '/basic/product_name/list',
    method: 'get',
    params: query
  })
}

// 查询品名详细
export function getProduct_name(id) {
  return request({
    url: '/basic/product_name/' + id,
    method: 'get'
  })
}

// 新增品名
export function addProduct_name(data) {
  return request({
    url: '/basic/product_name',
    method: 'post',
    data: data
  })
}

// 修改品名
export function updateProduct_name(data) {
  return request({
    url: '/basic/product_name',
    method: 'put',
    data: data
  })
}

// 删除品名
export function delProduct_name(id) {
  return request({
    url: '/basic/product_name/' + id,
    method: 'delete'
  })
}
