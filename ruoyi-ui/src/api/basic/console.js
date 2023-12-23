import request from '@/utils/request'

export function consoleInfo() {
  return request({
    url: '/basic/console/info',
    method: 'get',
  })
}
export function consoleProfit(year) {
  return request({
    url: '/basic/console/profit/' + year,
    method: 'get',
  })
}
