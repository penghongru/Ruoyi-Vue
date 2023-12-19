import request from '@/utils/request'

// 查询出入关系库列表
export function listRel_outbound_storage(query) {
  return request({
    url: '/store/rel_outbound_storage/list',
    method: 'get',
    params: query
  })
}

// 查询出入关系库详细
export function getRel_outbound_storage(storageId) {
  return request({
    url: '/store/rel_outbound_storage/' + storageId,
    method: 'get'
  })
}

// 新增出入关系库
export function addRel_outbound_storage(data) {
  return request({
    url: '/store/rel_outbound_storage',
    method: 'post',
    data: data
  })
}

// 修改出入关系库
export function updateRel_outbound_storage(data) {
  return request({
    url: '/store/rel_outbound_storage',
    method: 'put',
    data: data
  })
}

// 删除出入关系库
export function delRel_outbound_storage(storageId) {
  return request({
    url: '/store/rel_outbound_storage/' + storageId,
    method: 'delete'
  })
}
