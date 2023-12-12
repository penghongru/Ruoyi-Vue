import request from '@/utils/request'

// 查询港口过磅列表
export function listPort_pound(query) {
  return request({
    url: '/transport/port_pound/list',
    method: 'get',
    params: query
  })
}

// 查询港口过磅详细
export function getPort_pound(id) {
  return request({
    url: '/transport/port_pound/' + id,
    method: 'get'
  })
}

// 新增港口过磅
export function addPort_pound(data) {
  return request({
    url: '/transport/port_pound',
    method: 'post',
    data: data
  })
}

// 修改港口过磅
export function updatePort_pound(data) {
  return request({
    url: '/transport/port_pound',
    method: 'put',
    data: data
  })
}

// 删除港口过磅
export function delPort_pound(id) {
  return request({
    url: '/transport/port_pound/' + id,
    method: 'delete'
  })
}
