import request from '@/utils/request'

// 查询称重上报列表
export function listWeight_report(query) {
  return request({
    url: '/weight/weight_report/list',
    method: 'get',
    params: query
  })
}

// 查询称重上报详细
export function getWeight_report(id) {
  return request({
    url: '/weight/weight_report/' + id,
    method: 'get'
  })
}

// 新增称重上报
export function addWeight_report(data) {
  return request({
    url: '/weight/weight_report',
    method: 'post',
    data: data
  })
}

// 批量新增称重上报
export function addWeight_reportBatch(data) {
  return request({
    url: '/weight/weight_report/batch',
    method: 'post',
    data: data
  })
}

// 修改称重上报
export function updateWeight_report(data) {
  return request({
    url: '/weight/weight_report',
    method: 'put',
    data: data
  })
}

// 批量修改称重上报
export function updateWeight_reportBatch(data) {
  return request({
    url: '/weight/weight_report/batch',
    method: 'put',
    data: data
  })
}

// 删除称重上报
export function delWeight_report(id) {
  return request({
    url: '/weight/weight_report/' + id,
    method: 'delete'
  })
}
