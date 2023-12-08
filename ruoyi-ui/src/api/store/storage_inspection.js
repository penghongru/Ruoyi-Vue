import request from '@/utils/request'

// 查询入库质检列表
export function listStorage_inspection(query) {
  return request({
    url: '/store/storage_inspection/list',
    method: 'get',
    params: query
  })
}

// 查询入库质检详细
export function getStorage_inspection(id) {
  return request({
    url: '/store/storage_inspection/' + id,
    method: 'get'
  })
}

// 新增入库质检
export function addStorage_inspection(data) {
  return request({
    url: '/store/storage_inspection',
    method: 'post',
    data: data
  })
}

// 修改入库质检
export function updateStorage_inspection(data) {
  return request({
    url: '/store/storage_inspection',
    method: 'put',
    data: data
  })
}

// 删除入库质检
export function delStorage_inspection(id) {
  return request({
    url: '/store/storage_inspection/' + id,
    method: 'delete'
  })
}
