import request from '@/utils/request'

// 查询收支明细列表
export function listIo_detail(query) {
  return request({
    url: '/business/io_detail/list',
    method: 'get',
    params: query
  })
}

// 查询收支明细详细
export function getIo_detail(ioDetailId) {
  return request({
    url: '/business/io_detail/' + ioDetailId,
    method: 'get'
  })
}

// 新增收支明细
export function addIo_detail(data) {
  return request({
    url: '/business/io_detail',
    method: 'post',
    data: data
  })
}

// 批量新增收支明细
export function addIo_detailBatch(data) {
  return request({
    url: '/business/io_detail/batch',
    method: 'post',
    data: data
  })
}

// 修改收支明细
export function updateIo_detail(data) {
  return request({
    url: '/business/io_detail',
    method: 'put',
    data: data
  })
}

// 批量修改收支明细
export function updateIo_detailBatch(data) {
  return request({
    url: '/business/io_detail/batch',
    method: 'put',
    data: data
  })
}

// 删除收支明细
export function delIo_detail(ioDetailId) {
  return request({
    url: '/business/io_detail/' + ioDetailId,
    method: 'delete'
  })
}
