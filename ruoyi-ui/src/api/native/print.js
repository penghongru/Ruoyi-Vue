import request from '@/utils/request'

// 读取称重数据
export function getWeight() {
 return request({
   url: '/weight/data',
   method: 'get'
 })
}

// 获取当前端口列表
export function weightList() {
 return request({
   url: '/weight/port/list',
   method: 'get'
 })
}

// 打开端口
export function portOpen(portName, baudRate) {
 return request({
   url: '/weight/port/open/' + portName + '/' + baudRate,
   method: 'post'
 })
}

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
