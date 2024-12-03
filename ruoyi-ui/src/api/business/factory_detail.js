import request from '@/utils/request'

// 查询工厂明细列表
export function listFactory_detail(query) {
  return request({
    url: '/business/factory_detail/list',
    method: 'get',
    params: query
  })
}

// 查询工厂明细详细
export function getFactory_detail(storageId) {
  return request({
    url: '/business/factory_detail/' + storageId,
    method: 'get'
  })
}

// 新增工厂明细
export function addFactory_detail(data) {
  return request({
    url: '/business/factory_detail',
    method: 'post',
    data: data
  })
}

// 批量新增工厂明细
export function addFactory_detailBatch(data) {
  return request({
    url: '/business/factory_detail/batch',
    method: 'post',
    data: data
  })
}

// 修改工厂明细
export function updateFactory_detail(data) {
  return request({
    url: '/business/factory_detail',
    method: 'put',
    data: data
  })
}

// 批量修改工厂明细
export function updateFactory_detailBatch(data) {
  return request({
    url: '/business/factory_detail/batch',
    method: 'put',
    data: data
  })
}

// 删除工厂明细
export function delFactory_detail(storageId) {
  return request({
    url: '/business/factory_detail/' + storageId,
    method: 'delete'
  })
}
