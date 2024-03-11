import request from '@/utils/request'

// 查询质量列表
export function listQuality(query) {
  return request({
    url: '/business/quality/list',
    method: 'get',
    params: query
  })
}

// 查询质量详细
export function getQuality(qualityId) {
  return request({
    url: '/business/quality/' + qualityId,
    method: 'get'
  })
}

// 新增质量
export function addQuality(data) {
  return request({
    url: '/business/quality',
    method: 'post',
    data: data
  })
}

// 批量新增质量
export function addQualityBatch(data) {
  return request({
    url: '/business/quality/batch',
    method: 'post',
    data: data
  })
}

// 修改质量
export function updateQuality(data) {
  return request({
    url: '/business/quality',
    method: 'put',
    data: data
  })
}

// 批量修改质量
export function updateQualityBatch(data) {
  return request({
    url: '/business/quality/batch',
    method: 'put',
    data: data
  })
}

// 删除质量
export function delQuality(qualityId) {
  return request({
    url: '/business/quality/' + qualityId,
    method: 'delete'
  })
}
