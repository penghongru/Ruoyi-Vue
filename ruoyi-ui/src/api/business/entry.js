import request from '@/utils/request'

// 查询入境信息列表
export function listEntry(query) {
  return request({
    url: '/business/entry/list',
    method: 'get',
    params: query
  })
}

// 查询入境信息详细
export function getEntry(entryId) {
  return request({
    url: '/business/entry/' + entryId,
    method: 'get'
  })
}

// 新增入境信息
export function addEntry(data) {
  return request({
    url: '/business/entry',
    method: 'post',
    data: data
  })
}

// 修改入境信息
export function updateEntry(data) {
  return request({
    url: '/business/entry',
    method: 'put',
    data: data
  })
}

// 删除入境信息
export function delEntry(entryId) {
  return request({
    url: '/business/entry/' + entryId,
    method: 'delete'
  })
}
