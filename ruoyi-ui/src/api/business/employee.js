import request from '@/utils/request'

// 查询员工列表
export function listEmployee(query) {
  return request({
    url: '/business/employee/list',
    method: 'get',
    params: query
  })
}

// 查询员工详细
export function getEmployee(id) {
  return request({
    url: '/business/employee/' + id,
    method: 'get'
  })
}

// 新增员工
export function addEmployee(data) {
  return request({
    url: '/business/employee',
    method: 'post',
    data: data
  })
}

// 批量新增员工
export function addEmployeeBatch(data) {
  return request({
    url: '/business/employee/batch',
    method: 'post',
    data: data
  })
}

// 修改员工
export function updateEmployee(data) {
  return request({
    url: '/business/employee',
    method: 'put',
    data: data
  })
}

// 批量修改员工
export function updateEmployeeBatch(data) {
  return request({
    url: '/business/employee/batch',
    method: 'put',
    data: data
  })
}

// 删除员工
export function delEmployee(id) {
  return request({
    url: '/business/employee/' + id,
    method: 'delete'
  })
}
