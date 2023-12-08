import request from '@/utils/request'

// 查询出库详情列表
export function listOutbound_detail(query) {
  return request({
    url: '/store/outbound_detail/list',
    method: 'get',
    params: query
  })
}

// 查询出库详情详细
export function getOutbound_detail(id) {
  return request({
    url: '/store/outbound_detail/' + id,
    method: 'get'
  })
}

// 新增出库详情
export function addOutbound_detail(data) {
  return request({
    url: '/store/outbound_detail',
    method: 'post',
    data: data
  })
}

// 修改出库详情
export function updateOutbound_detail(data) {
  return request({
    url: '/store/outbound_detail',
    method: 'put',
    data: data
  })
}

// 删除出库详情
export function delOutbound_detail(id) {
  return request({
    url: '/store/outbound_detail/' + id,
    method: 'delete'
  })
}
