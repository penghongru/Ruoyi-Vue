import request from '@/utils/request'

// 查询首页组态配置列表
export function listIndex_configuration(query) {
  return request({
    url: '/basic/index_configuration/list',
    method: 'get',
    params: query
  })
}

// 查询首页组态配置详细
export function getIndex_configuration(id) {
  return request({
    url: '/basic/index_configuration/' + id,
    method: 'get'
  })
}

// 新增首页组态配置
export function addIndex_configuration(data) {
  return request({
    url: '/basic/index_configuration',
    method: 'post',
    data: data
  })
}

// 批量新增首页组态配置
export function addIndex_configurationBatch(data) {
  return request({
    url: '/basic/index_configuration/batch',
    method: 'post',
    data: data
  })
}

// 修改首页组态配置
export function updateIndex_configuration(data) {
  return request({
    url: '/basic/index_configuration',
    method: 'put',
    data: data
  })
}

// 批量修改首页组态配置
export function updateIndex_configurationBatch(data) {
  return request({
    url: '/basic/index_configuration/batch',
    method: 'put',
    data: data
  })
}

// 删除首页组态配置
export function delIndex_configuration(id) {
  return request({
    url: '/basic/index_configuration/' + id,
    method: 'delete'
  })
}
