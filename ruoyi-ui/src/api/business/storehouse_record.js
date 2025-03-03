import request from '@/utils/request'

// 查询出入库明细列表
export function listStorehouse_record(query) {
  return request({
    url: '/business/storehouse_record/list',
    method: 'get',
    params: query
  })
}

// 查询出入库明细详细
export function getStorehouse_record(id) {
  return request({
    url: '/business/storehouse_record/' + id,
    method: 'get'
  })
}

// 新增出入库明细
export function addStorehouse_record(data) {
  return request({
    url: '/business/storehouse_record',
    method: 'post',
    data: data
  })
}

// 批量新增出入库明细
export function addStorehouse_recordBatch(data) {
  return request({
    url: '/business/storehouse_record/batch',
    method: 'post',
    data: data
  })
}

// 修改出入库明细
export function updateStorehouse_record(data) {
  return request({
    url: '/business/storehouse_record',
    method: 'put',
    data: data
  })
}

// 批量修改出入库明细
export function updateStorehouse_recordBatch(data) {
  return request({
    url: '/business/storehouse_record/batch',
    method: 'put',
    data: data
  })
}

// 删除出入库明细
export function delStorehouse_record(id) {
  return request({
    url: '/business/storehouse_record/' + id,
    method: 'delete'
  })
}
