import request from '@/utils/request'

// 查询运输面板列表
export function listPanel(query) {
  return request({
    url: '/transport/panel/list',
    method: 'get',
    params: query
  })
}

// 查询运输面板详细
export function getPanel(id) {
  return request({
    url: '/transport/panel/' + id,
    method: 'get'
  })
}

// 新增运输面板
export function addPanel(data) {
  return request({
    url: '/transport/panel',
    method: 'post',
    data: data
  })
}

// 修改运输面板
export function updatePanel(data) {
  return request({
    url: '/transport/panel',
    method: 'put',
    data: data
  })
}

// 删除运输面板
export function delPanel(id) {
  return request({
    url: '/transport/panel/' + id,
    method: 'delete'
  })
}
