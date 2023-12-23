import request from '@/utils/request'

export function consoleInfo() {
  return request({
    url: '/basic/console/info',
    method: 'get',
  })
}
