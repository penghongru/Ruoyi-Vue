import request from '@/utils/request'

// 查询磅单列表
export function listPound(query) {
  return request({
    url: '/business/pound/list',
    method: 'get',
    params: query
  })
}

// 查询磅单详细
export function getPound(poundId) {
  return request({
    url: '/business/pound/' + poundId,
    method: 'get'
  })
}

// 新增磅单
export function addPound(data) {
  return request({
    url: '/business/pound',
    method: 'post',
    data: data
  })
}

// 批量新增磅单
export function addPoundBatch(data) {
  return request({
    url: '/business/pound/batch',
    method: 'post',
    data: data
  })
}

// 修改磅单
export function updatePound(data) {
  return request({
    url: '/business/pound',
    method: 'put',
    data: data
  })
}

// 批量修改磅单
export function updatePoundBatch(data) {
  return request({
    url: '/business/pound/batch',
    method: 'put',
    data: data
  })
}

// 删除磅单
export function delPound(poundId) {
  return request({
    url: '/business/pound/' + poundId,
    method: 'delete'
  })
}

// 通过集装箱ID批量删除磅单
export function delPoundContainerIds(containerIds) {
  return request({
    url: '/business/pound/by/container/' + containerIds,
    method: 'delete'
  })
}


