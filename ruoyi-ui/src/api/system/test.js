import request from '@/utils/request'

// 查询测试列表
export function listTest(query) {
  return request({
    url: '/system/test/list',
    method: 'get',
    params: query
  })
}

// 查询测试详细
export function getTest(testId) {
  return request({
    url: '/system/test/' + testId,
    method: 'get'
  })
}

// 新增测试
export function addTest(data) {
  return request({
    url: '/system/test',
    method: 'post',
    data: data
  })
}

// 批量新增测试
export function addTestBatch(data) {
  return request({
    url: '/system/test/batch',
    method: 'post',
    data: data
  })
}

// 修改测试
export function updateTest(data) {
  return request({
    url: '/system/test',
    method: 'put',
    data: data
  })
}

// 批量修改测试
export function updateTestBatch(data) {
  return request({
    url: '/system/test/batch',
    method: 'put',
    data: data
  })
}

// 删除测试
export function delTest(testId) {
  return request({
    url: '/system/test/' + testId,
    method: 'delete'
  })
}
