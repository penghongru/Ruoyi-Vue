import request from '@/utils/request'


// 设置对齐方式
export function justification(num) {
 return request({
   url: '/native/device/print/justification/' + num,
   method: 'post'
 })
}

// 执行切刀动作，发一次切一次
export function paperCut(time) {
  return request({
    url: '/native/device/print/paper/cut/' + time,
    method: 'post'
  })
}
