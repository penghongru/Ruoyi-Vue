import request from '@/utils/request'

// 查询知识库列表
export function listKnowledge(query) {
  return request({
    url: '/business/knowledge/list',
    method: 'get',
    params: query
  })
}

// 查询知识库详细
export function getKnowledge(id) {
  return request({
    url: '/business/knowledge/' + id,
    method: 'get'
  })
}

// 新增知识库
export function addKnowledge(data) {
  return request({
    url: '/business/knowledge',
    method: 'post',
    data: data
  })
}

// 批量新增知识库
export function addKnowledgeBatch(data) {
  return request({
    url: '/business/knowledge/batch',
    method: 'post',
    data: data
  })
}

// 修改知识库
export function updateKnowledge(data) {
  return request({
    url: '/business/knowledge',
    method: 'put',
    data: data
  })
}

// 批量修改知识库
export function updateKnowledgeBatch(data) {
  return request({
    url: '/business/knowledge/batch',
    method: 'put',
    data: data
  })
}

// 删除知识库
export function delKnowledge(id) {
  return request({
    url: '/business/knowledge/' + id,
    method: 'delete'
  })
}
