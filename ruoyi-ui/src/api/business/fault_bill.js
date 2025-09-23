import request from '@/utils/request'

// 查询故障管理列表
export function listFault_bill(query) {
  return request({
    url: '/business/fault_bill/list',
    method: 'get',
    params: query
  })
}

// 查询故障管理详细
export function getFault_bill(id) {
  return request({
    url: '/business/fault_bill/' + id,
    method: 'get'
  })
}

// 新增故障管理
export function addFault_bill(data) {
  return request({
    url: '/business/fault_bill',
    method: 'post',
    data: data
  })
}

// 批量新增故障管理
export function addFault_billBatch(data) {
  return request({
    url: '/business/fault_bill/batch',
    method: 'post',
    data: data
  })
}

// 修改故障管理
export function updateFault_bill(data) {
  return request({
    url: '/business/fault_bill',
    method: 'put',
    data: data
  })
}

// 批量修改故障管理
export function updateFault_billBatch(data) {
  return request({
    url: '/business/fault_bill/batch',
    method: 'put',
    data: data
  })
}

// 删除故障管理
export function delFault_bill(id) {
  return request({
    url: '/business/fault_bill/' + id,
    method: 'delete'
  })
}

// 故障单报修 - 创建维修单
export function createRepairBillFromFault(faultBillId) {
  return request({
    url: '/business/fault_bill/' + faultBillId + '/create-repair',
    method: 'post'
  })
}


export function cancelFaultBill(faultBillId) {
  return request({
    url: '/business/fault_bill/' + faultBillId + '/cancel',
    method: 'post'
  })
}

// export function createRepairBillFromFault(faultBillId, data) {
//   return request({
//     url: '/business/fault_bill/' + faultBillId + '/create-repair',
//     method: 'post',
//     data: data
//   })
// }
