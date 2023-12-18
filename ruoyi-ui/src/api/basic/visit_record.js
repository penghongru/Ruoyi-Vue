import request from '@/utils/request'

// 查询拜访记录列表
export function listVisit_record(query) {
  return request({
    url: '/basic/visit_record/list',
    method: 'get',
    params: query
  })
}

// 查询拜访记录详细
export function getVisit_record(id) {
  return request({
    url: '/basic/visit_record/' + id,
    method: 'get'
  })
}

// 新增拜访记录
export function addVisit_record(data) {
  return request({
    url: '/basic/visit_record',
    method: 'post',
    data: data
  })
}

// 修改拜访记录
export function updateVisit_record(data) {
  return request({
    url: '/basic/visit_record',
    method: 'put',
    data: data
  })
}

// 删除拜访记录
export function delVisit_record(id) {
  return request({
    url: '/basic/visit_record/' + id,
    method: 'delete'
  })
}
