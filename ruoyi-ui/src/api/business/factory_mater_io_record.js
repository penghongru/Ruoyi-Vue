import request from '@/utils/request'

// 查询工厂生产物料出入库记录列表
export function listFactory_mater_io_record(query) {
  return request({
    url: '/business/factory_mater_io_record/list',
    method: 'get',
    params: query
  })
}

// 查询工厂生产物料出入库记录详细
export function getFactory_mater_io_record(id) {
  return request({
    url: '/business/factory_mater_io_record/' + id,
    method: 'get'
  })
}

// 新增工厂生产物料出入库记录
export function addFactory_mater_io_record(data) {
  return request({
    url: '/business/factory_mater_io_record',
    method: 'post',
    data: data
  })
}

// 批量新增工厂生产物料出入库记录
export function addFactory_mater_io_recordBatch(data) {
  return request({
    url: '/business/factory_mater_io_record/batch',
    method: 'post',
    data: data
  })
}

// 修改工厂生产物料出入库记录
export function updateFactory_mater_io_record(data) {
  return request({
    url: '/business/factory_mater_io_record',
    method: 'put',
    data: data
  })
}

// 批量修改工厂生产物料出入库记录
export function updateFactory_mater_io_recordBatch(data) {
  return request({
    url: '/business/factory_mater_io_record/batch',
    method: 'put',
    data: data
  })
}

// 删除工厂生产物料出入库记录
export function delFactory_mater_io_record(id) {
  return request({
    url: '/business/factory_mater_io_record/' + id,
    method: 'delete'
  })
}
