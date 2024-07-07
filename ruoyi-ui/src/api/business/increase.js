import request from '@/utils/request'

// 查询会员增长列表
export function listIncrease(query) {
  return request({
    url: '/business/increase/list',
    method: 'get',
    params: query
  })
}

// 查询会员增长详细
export function getIncrease(customerIncreaseId) {
  return request({
    url: '/business/increase/' + customerIncreaseId,
    method: 'get'
  })
}

// 新增会员增长
export function addIncrease(data) {
  return request({
    url: '/business/increase',
    method: 'post',
    data: data
  })
}

// 批量新增会员增长
export function addIncreaseBatch(data) {
  return request({
    url: '/business/increase/batch',
    method: 'post',
    data: data
  })
}

// 修改会员增长
export function updateIncrease(data) {
  return request({
    url: '/business/increase',
    method: 'put',
    data: data
  })
}

// 批量修改会员增长
export function updateIncreaseBatch(data) {
  return request({
    url: '/business/increase/batch',
    method: 'put',
    data: data
  })
}

// 删除会员增长
export function delIncrease(customerIncreaseId) {
  return request({
    url: '/business/increase/' + customerIncreaseId,
    method: 'delete'
  })
}
