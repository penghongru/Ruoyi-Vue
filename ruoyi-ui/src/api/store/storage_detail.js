import request from '@/utils/request'

// 查询入库详情列表
export function listStorage_detail(query) {
  return request({
    url: '/store/storage_detail/list',
    method: 'get',
    params: query
  })
}

// 查询入库详情详细
export function getStorage_detail(id) {
  return request({
    url: '/store/storage_detail/' + id,
    method: 'get'
  })
}

// 新增入库详情
export function addStorage_detail(data) {
  return request({
    url: '/store/storage_detail',
    method: 'post',
    data: data
  })
}

// 修改入库详情
export function updateStorage_detail(data) {
  return request({
    url: '/store/storage_detail',
    method: 'put',
    data: data
  })
}

// 删除入库详情
export function delStorage_detail(id) {
  return request({
    url: '/store/storage_detail/' + id,
    method: 'delete'
  })
}
