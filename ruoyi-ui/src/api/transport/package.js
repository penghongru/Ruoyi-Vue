import request from '@/utils/request'

// 查询集装箱列表
export function listPackage(query) {
  return request({
    url: '/transport/package/list',
    method: 'get',
    params: query
  })
}

// 查询集装箱详细
export function getPackage(id) {
  return request({
    url: '/transport/package/' + id,
    method: 'get'
  })
}

// 导入
export function importInfo(data) {
  return request({
    url: '/transport/package/import',
    method: 'post',
    data: data
  })
}
// 新增集装箱
export function addPackage(data) {
  return request({
    url: '/transport/package',
    method: 'post',
    data: data
  })
}

// 修改集装箱
export function updatePackage(data) {
  return request({
    url: '/transport/package',
    method: 'put',
    data: data
  })
}

// 删除集装箱
export function delPackage(id) {
  return request({
    url: '/transport/package/' + id,
    method: 'delete'
  })
}
