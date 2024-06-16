import request from '@/utils/request'

// 查询投票列表
export function listNote(query) {
  return request({
    url: '/business/note/list',
    method: 'get',
    params: query
  })
}

// 查询投票详细
export function getNote(noteId) {
  return request({
    url: '/business/note/' + noteId,
    method: 'get'
  })
}

// 新增投票
export function addNote(data) {
  return request({
    url: '/business/note',
    method: 'post',
    data: data
  })
}

// 修改投票
export function updateNote(data) {
  return request({
    url: '/business/note',
    method: 'put',
    data: data
  })
}

// 删除投票
export function delNote(noteId) {
  return request({
    url: '/business/note/' + noteId,
    method: 'delete'
  })
}
