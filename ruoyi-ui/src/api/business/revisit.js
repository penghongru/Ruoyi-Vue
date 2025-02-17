import request from '@/utils/request'

// 查询回访巡检保养列表
export function listRevisit(query) {
  return request({
    url: '/business/revisit/list',
    method: 'get',
    params: query
  })
}

// 查询回访巡检保养详细
export function getRevisit(id) {
  return request({
    url: '/business/revisit/' + id,
    method: 'get'
  })
}

// 新增回访巡检保养
export function addRevisit(data) {
  return request({
    url: '/business/revisit',
    method: 'post',
    data: data
  })
}

// 批量新增回访巡检保养
export function addRevisitBatch(data) {
  return request({
    url: '/business/revisit/batch',
    method: 'post',
    data: data
  })
}

// 修改回访巡检保养
export function updateRevisit(data) {
  return request({
    url: '/business/revisit',
    method: 'put',
    data: data
  })
}

// 批量修改回访巡检保养
export function updateRevisitBatch(data) {
  return request({
    url: '/business/revisit/batch',
    method: 'put',
    data: data
  })
}

// 删除回访巡检保养
export function delRevisit(id) {
  return request({
    url: '/business/revisit/' + id,
    method: 'delete'
  })
}
