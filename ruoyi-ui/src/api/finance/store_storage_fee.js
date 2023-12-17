import request from '@/utils/request'

// 查询入库费用列表
export function listStore_storage_fee(query) {
  return request({
    url: '/finance/store_storage_fee/list',
    method: 'get',
    params: query
  })
}

// 查询入库费用详细
export function getStore_storage_fee(id) {
  return request({
    url: '/finance/store_storage_fee/' + id,
    method: 'get'
  })
}

// 新增入库费用
export function addStore_storage_fee(data) {
  return request({
    url: '/finance/store_storage_fee',
    method: 'post',
    data: data
  })
}

// 修改入库费用
export function updateStore_storage_fee(data) {
  return request({
    url: '/finance/store_storage_fee',
    method: 'put',
    data: data
  })
}

// 删除入库费用
export function delStore_storage_fee(id) {
  return request({
    url: '/finance/store_storage_fee/' + id,
    method: 'delete'
  })
}
