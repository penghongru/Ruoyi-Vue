import request from '@/utils/request'

// 当前纸张模式切换指令 0，连续纸；1，标签纸每张切 ；2.标签纸末尾切；3，黑标纸；该纸张模式切换，断电保存。
export function justification(mode) {
  return request({
    url: '/native/device/print/paper/mode/' + mode,
    method: 'post'
  })
}

// 执行切刀动作，发一次切一次
export function imagePrint(mode, path) {
  return request({
    url: '/native/device/print/image/print',
    data: {
      mode: mode,
      path: path
    },
    method: 'post'
  })
}

// 执行切刀动作，发一次切一次
export function cut() {
  return request({
    url: '/native/device/print/paper/cut/1',
    method: 'post'
  })
}
