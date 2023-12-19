import request from '@/utils/request'

// 获取推荐入库单
export function findStorage(type,data) {
  return request({
    url: '/store/outbound/storage/' + type,
    method: 'post',
    data: data
  })
}
// 查询出库列表
export function listOutbound(query) {
  return request({
    url: '/store/outbound/list',
    method: 'get',
    params: query
  })
}

// 查询出库详细
export function getOutbound(id) {
  return request({
    url: '/store/outbound/' + id,
    method: 'get'
  })
}

// 新增出库
export function addOutbound(data) {
  return request({
    url: '/store/outbound',
    method: 'post',
    data: data
  })
}

// 修改出库
export function updateOutbound(data) {
  return request({
    url: '/store/outbound',
    method: 'put',
    data: data
  })
}

// 删除出库
export function delOutbound(id) {
  return request({
    url: '/store/outbound/' + id,
    method: 'delete'
  })
}
