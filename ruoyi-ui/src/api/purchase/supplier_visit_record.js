import request from '@/utils/request'

// 查询供应商拜访记录列表
export function listSupplier_visit_record(query) {
  return request({
    url: '/purchase/supplier_visit_record/list',
    method: 'get',
    params: query
  })
}

// 查询供应商拜访记录详细
export function getSupplier_visit_record(id) {
  return request({
    url: '/purchase/supplier_visit_record/' + id,
    method: 'get'
  })
}

// 新增供应商拜访记录
export function addSupplier_visit_record(data) {
  return request({
    url: '/purchase/supplier_visit_record',
    method: 'post',
    data: data
  })
}

// 修改供应商拜访记录
export function updateSupplier_visit_record(data) {
  return request({
    url: '/purchase/supplier_visit_record',
    method: 'put',
    data: data
  })
}

// 删除供应商拜访记录
export function delSupplier_visit_record(id) {
  return request({
    url: '/purchase/supplier_visit_record/' + id,
    method: 'delete'
  })
}
