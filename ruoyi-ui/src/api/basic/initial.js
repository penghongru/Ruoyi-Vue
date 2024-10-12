import request from '@/utils/request'

export function initialWaste(query) {
  return request({
    url: '/initial/waste',
    method: 'get',
    params: query
  })
}

export function initialWasteSource(query) {
  return request({
    url: '/initial/waste/source',
    method: 'get',
    params: query
  })
}

export function initialWasteStorage(query) {
  return request({
    url: '/initial/waste/storage',
    method: 'get',
    params: query
  })
}
