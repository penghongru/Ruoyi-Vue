import request from '@/utils/request'

// 上报称重信息
export function uploadPlatformWeight(recordId) {
  return request({
    url: '/platform/action/weight/upload/' + recordId,
    method: 'post'
  })
}

export function uploadPlatformWarehousing(recordId) {
  return request({
    url: '/platform/action/weight/storage/' + recordId,
    method: 'post'
  })
}