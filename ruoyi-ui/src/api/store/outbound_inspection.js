import request from '@/utils/request'

// 查询出库质检列表
export function listOutbound_inspection(query) {
  return request({
    url: '/store/outbound_inspection/list',
    method: 'get',
    params: query
  })
}

// 查询出库质检详细
export function getOutbound_inspection(id) {
  return request({
    url: '/store/outbound_inspection/' + id,
    method: 'get'
  })
}

// 新增出库质检
export function addOutbound_inspection(data) {
  return request({
    url: '/store/outbound_inspection',
    method: 'post',
    data: data
  })
}

// 修改出库质检
export function updateOutbound_inspection(data) {
  return request({
    url: '/store/outbound_inspection',
    method: 'put',
    data: data
  })
}

// 删除出库质检
export function delOutbound_inspection(id) {
  return request({
    url: '/store/outbound_inspection/' + id,
    method: 'delete'
  })
}
