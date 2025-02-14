import request from '@/utils/request'

// 查询工厂销售收入台账列表
export function listFactory_sales_ledger(query) {
  return request({
    url: '/business/factory_sales_ledger/list',
    method: 'get',
    params: query
  })
}

// 查询工厂销售收入台账详细
export function getFactory_sales_ledger(id) {
  return request({
    url: '/business/factory_sales_ledger/' + id,
    method: 'get'
  })
}

// 新增工厂销售收入台账
export function addFactory_sales_ledger(data) {
  return request({
    url: '/business/factory_sales_ledger',
    method: 'post',
    data: data
  })
}

// 批量新增工厂销售收入台账
export function addFactory_sales_ledgerBatch(data) {
  return request({
    url: '/business/factory_sales_ledger/batch',
    method: 'post',
    data: data
  })
}

// 修改工厂销售收入台账
export function updateFactory_sales_ledger(data) {
  return request({
    url: '/business/factory_sales_ledger',
    method: 'put',
    data: data
  })
}

// 批量修改工厂销售收入台账
export function updateFactory_sales_ledgerBatch(data) {
  return request({
    url: '/business/factory_sales_ledger/batch',
    method: 'put',
    data: data
  })
}

// 删除工厂销售收入台账
export function delFactory_sales_ledger(id) {
  return request({
    url: '/business/factory_sales_ledger/' + id,
    method: 'delete'
  })
}
