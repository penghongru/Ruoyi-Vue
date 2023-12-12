import request from '@/utils/request'

// 查询陆路运输列表
export function listLand_transport(query) {
  return request({
    url: '/transport/land_transport/list',
    method: 'get',
    params: query
  })
}

// 查询陆路运输详细
export function getLand_transport(id) {
  return request({
    url: '/transport/land_transport/' + id,
    method: 'get'
  })
}

// 新增陆路运输
export function addLand_transport(data) {
  return request({
    url: '/transport/land_transport',
    method: 'post',
    data: data
  })
}

// 修改陆路运输
export function updateLand_transport(data) {
  return request({
    url: '/transport/land_transport',
    method: 'put',
    data: data
  })
}

// 删除陆路运输
export function delLand_transport(id) {
  return request({
    url: '/transport/land_transport/' + id,
    method: 'delete'
  })
}
