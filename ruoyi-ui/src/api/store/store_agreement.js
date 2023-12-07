import request from '@/utils/request'

// 查询仓储协议列表
export function listStore_agreement(query) {
  return request({
    url: '/store/store_agreement/list',
    method: 'get',
    params: query
  })
}

// 查询仓储协议详细
export function getStore_agreement(id) {
  return request({
    url: '/store/store_agreement/' + id,
    method: 'get'
  })
}

// 新增仓储协议
export function addStore_agreement(data) {
  return request({
    url: '/store/store_agreement',
    method: 'post',
    data: data
  })
}

// 修改仓储协议
export function updateStore_agreement(data) {
  return request({
    url: '/store/store_agreement',
    method: 'put',
    data: data
  })
}

// 删除仓储协议
export function delStore_agreement(id) {
  return request({
    url: '/store/store_agreement/' + id,
    method: 'delete'
  })
}
