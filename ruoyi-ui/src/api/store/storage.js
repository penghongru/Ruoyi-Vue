import request from '@/utils/request'

// 查询入库列表
export function listStorage(query) {
  return request({
    url: '/store/storage/list',
    method: 'get',
    params: query
  })
}

// 查询入库详细
export function getStorage(id) {
  return request({
    url: '/store/storage/' + id,
    method: 'get'
  })
}

// 导入
export function importInfo(data) {
  return request({
    url: '/store/storage/import',
    method: 'post',
    data: data
  })
}
// 新增入库
export function addStorage(data) {
  return request({
    url: '/store/storage',
    method: 'post',
    data: data
  })
}

// 修改入库
export function updateStorage(data) {
  return request({
    url: '/store/storage',
    method: 'put',
    data: data
  })
}

// 删除入库
export function delStorage(id) {
  return request({
    url: '/store/storage/' + id,
    method: 'delete'
  })
}
