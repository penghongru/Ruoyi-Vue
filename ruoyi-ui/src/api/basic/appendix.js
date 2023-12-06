import request from '@/utils/request'

// 查询附件列表
export function listAppendix(query) {
  return request({
    url: '/basic/appendix/list',
    method: 'get',
    params: query
  })
}

// 查询附件详细
export function getAppendix(id) {
  return request({
    url: '/basic/appendix/' + id,
    method: 'get'
  })
}

// 新增附件
export function addAppendix(data) {
  return request({
    url: '/basic/appendix',
    method: 'post',
    data: data
  })
}

// 修改附件
export function updateAppendix(data) {
  return request({
    url: '/basic/appendix',
    method: 'put',
    data: data
  })
}

// 删除附件
export function delAppendix(id) {
  return request({
    url: '/basic/appendix/' + id,
    method: 'delete'
  })
}
