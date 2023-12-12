import request from '@/utils/request'

// 查询关系-集装箱-港口过磅列表
export function listRel_package_port_pound(query) {
  return request({
    url: '/transport/rel_package_port_pound/list',
    method: 'get',
    params: query
  })
}

// 查询关系-集装箱-港口过磅详细
export function getRel_package_port_pound(packageId) {
  return request({
    url: '/transport/rel_package_port_pound/' + packageId,
    method: 'get'
  })
}

// 新增关系-集装箱-港口过磅
export function addRel_package_port_pound(data) {
  return request({
    url: '/transport/rel_package_port_pound',
    method: 'post',
    data: data
  })
}

// 修改关系-集装箱-港口过磅
export function updateRel_package_port_pound(data) {
  return request({
    url: '/transport/rel_package_port_pound',
    method: 'put',
    data: data
  })
}

// 删除关系-集装箱-港口过磅
export function delRel_package_port_pound(packageId) {
  return request({
    url: '/transport/rel_package_port_pound/' + packageId,
    method: 'delete'
  })
}
