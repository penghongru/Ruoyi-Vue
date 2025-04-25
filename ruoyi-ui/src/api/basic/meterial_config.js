import request from '@/utils/request'

// 查询物料配置列表
export function listMeterial_config(query) {
  return request({
    url: '/basic/meterial_config/list',
    method: 'get',
    params: query
  })
}

// 查询物料配置详细
export function getMeterial_config(id) {
  return request({
    url: '/basic/meterial_config/' + id,
    method: 'get'
  })
}

// 新增物料配置
export function addMeterial_config(data) {
  return request({
    url: '/basic/meterial_config',
    method: 'post',
    data: data
  })
}

// 批量新增物料配置
export function addMeterial_configBatch(data) {
  return request({
    url: '/basic/meterial_config/batch',
    method: 'post',
    data: data
  })
}

// 修改物料配置
export function updateMeterial_config(data) {
  return request({
    url: '/basic/meterial_config',
    method: 'put',
    data: data
  })
}

// 批量修改物料配置
export function updateMeterial_configBatch(data) {
  return request({
    url: '/basic/meterial_config/batch',
    method: 'put',
    data: data
  })
}

// 删除物料配置
export function delMeterial_config(id) {
  return request({
    url: '/basic/meterial_config/' + id,
    method: 'delete'
  })
}
