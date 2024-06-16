import request from '@/utils/request'

// 查询选手列表
export function listBusiness(query) {
  return request({
    url: '/business/business/list',
    method: 'get',
    params: query
  })
}

// 查询选手详细
export function getBusiness(playerId) {
  return request({
    url: '/business/business/' + playerId,
    method: 'get'
  })
}

// 新增选手
export function addBusiness(data) {
  return request({
    url: '/business/business',
    method: 'post',
    data: data
  })
}

// 修改选手
export function updateBusiness(data) {
  return request({
    url: '/business/business',
    method: 'put',
    data: data
  })
}

// 删除选手
export function delBusiness(playerId) {
  return request({
    url: '/business/business/' + playerId,
    method: 'delete'
  })
}
