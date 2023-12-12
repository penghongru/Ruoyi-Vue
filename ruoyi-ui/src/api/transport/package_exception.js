import request from '@/utils/request'

// 查询集装箱异常列表
export function listPackage_exception(query) {
  return request({
    url: '/transport/package_exception/list',
    method: 'get',
    params: query
  })
}

// 查询集装箱异常详细
export function getPackage_exception(id) {
  return request({
    url: '/transport/package_exception/' + id,
    method: 'get'
  })
}

// 新增集装箱异常
export function addPackage_exception(data) {
  return request({
    url: '/transport/package_exception',
    method: 'post',
    data: data
  })
}

// 修改集装箱异常
export function updatePackage_exception(data) {
  return request({
    url: '/transport/package_exception',
    method: 'put',
    data: data
  })
}

// 删除集装箱异常
export function delPackage_exception(id) {
  return request({
    url: '/transport/package_exception/' + id,
    method: 'delete'
  })
}
