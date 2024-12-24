import request from '@/utils/request'

// 打印数字化标签-江西,湖南,安徽平台
export function labelPrint (recordId) {
  return request({
    url: '/platform/action/label/print/' + recordId,
    method: 'post'
  })
}

export function userAll (recordId) {
  return request({
    url: '/platform/action/user/all',
    method: 'get'
  })
}
