import request from '@/utils/request'

// 查询平台配置列表
export function listConfig(query) {
  return request({
    url: '/basic/config/list',
    method: 'get',
    params: query
  })
}

// 查询平台配置详细
export function getConfig(id) {
  return request({
    url: '/basic/config/' + id,
    method: 'get'
  })
}

// 新增平台配置
export function addConfig(data) {
  return request({
    url: '/basic/config',
    method: 'post',
    data: data
  })
}

// 批量新增平台配置
export function addConfigBatch(data) {
  return request({
    url: '/basic/config/batch',
    method: 'post',
    data: data
  })
}

// 修改平台配置
export function updateConfig(data) {
  return request({
    url: '/basic/config',
    method: 'put',
    data: data
  })
}

// 批量修改平台配置
export function updateConfigBatch(data) {
  return request({
    url: '/basic/config/batch',
    method: 'put',
    data: data
  })
}

// 删除平台配置
export function delConfig(id) {
  return request({
    url: '/basic/config/' + id,
    method: 'delete'
  })
}

// 设置选中平台为默认平台
export function defaultConfig(id) {
  return request({
    url: '/basic/config/default/' + id,
    method: 'get'
  })
}


export function currentConfig() {
  return request({
    url: 'basic/config/current',
    method: 'get'
  })
}
