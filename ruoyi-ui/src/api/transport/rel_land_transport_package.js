import request from '@/utils/request'

// 查询关系-陆路运输-集装箱列表
export function listRel_land_transport_package(query) {
  return request({
    url: '/transport/rel_land_transport_package/list',
    method: 'get',
    params: query
  })
}

// 查询关系-陆路运输-集装箱详细
export function getRel_land_transport_package(shipPackageId) {
  return request({
    url: '/transport/rel_land_transport_package/' + shipPackageId,
    method: 'get'
  })
}

// 新增关系-陆路运输-集装箱
export function addRel_land_transport_package(data) {
  return request({
    url: '/transport/rel_land_transport_package',
    method: 'post',
    data: data
  })
}

// 修改关系-陆路运输-集装箱
export function updateRel_land_transport_package(data) {
  return request({
    url: '/transport/rel_land_transport_package',
    method: 'put',
    data: data
  })
}

// 删除关系-陆路运输-集装箱
export function delRel_land_transport_package(shipPackageId) {
  return request({
    url: '/transport/rel_land_transport_package/' + shipPackageId,
    method: 'delete'
  })
}
