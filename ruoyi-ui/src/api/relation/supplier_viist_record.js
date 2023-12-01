import request from '@/utils/request'

// 查询供应商拜访记录列表
export function listSupplier_viist_record(query) {
  return request({
    url: '/relation/supplier_viist_record/list',
    method: 'get',
    params: query
  })
}

// 查询供应商拜访记录详细
export function getSupplier_viist_record(id) {
  return request({
    url: '/relation/supplier_viist_record/' + id,
    method: 'get'
  })
}

// 新增供应商拜访记录
export function addSupplier_viist_record(data) {
  return request({
    url: '/relation/supplier_viist_record',
    method: 'post',
    data: data
  })
}

// 修改供应商拜访记录
export function updateSupplier_viist_record(data) {
  return request({
    url: '/relation/supplier_viist_record',
    method: 'put',
    data: data
  })
}

// 删除供应商拜访记录
export function delSupplier_viist_record(id) {
  return request({
    url: '/relation/supplier_viist_record/' + id,
    method: 'delete'
  })
}
